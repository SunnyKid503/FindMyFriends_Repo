package RimaChouchene.Find_My_Friends.receiver;


import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import java.time.LocalDateTime;

import RimaChouchene.Find_My_Friends.MapsActivity;
import RimaChouchene.Find_My_Friends.location.LocationCallBackImpl;
import RimaChouchene.Find_My_Friends.location.LocationHelper;
import RimaChouchene.Find_My_Friends.model.NotifInfo;
import RimaChouchene.Find_My_Friends.network.ApiClient;
import RimaChouchene.Find_My_Friends.network.ApiService;
import RimaChouchene.Find_My_Friends.services.implementations.NotifInfoImpl;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SMSReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION.equals(intent.getAction())) {
            for (SmsMessage smsMessage : Telephony.Sms.Intents.getMessagesFromIntent(intent)) {
                String sender = smsMessage.getDisplayOriginatingAddress();
                String messageBody = smsMessage.getMessageBody();

                if (messageBody != null && messageBody.toLowerCase().contains("send me your location")) {
                    Toast.makeText(context, "Message detected from " + sender, Toast.LENGTH_LONG).show();

                    LocationHelper locationHelper = new LocationHelper(context);
                    locationHelper.getLastLocation(context, new LocationCallBackImpl(), sender);


                }

                if (messageBody != null && messageBody.toLowerCase().contains("latitude")) {
                    try {
                        // Extract latitude and longitude from the message
                        String[] parts = messageBody.split(" ");
                        String latitude = parts[2];
                        String longitude = parts[5];

                        // --- SAVE NOTIFICATION IN DATABASE ---
                        NotifInfo notif = new NotifInfo();
                        notif.setLatitude(Double.parseDouble(latitude));
                        notif.setLongitude(Double.parseDouble(longitude));
                        notif.setUserPhoneNumber(sender);
                        notif.setReceptionDate(LocalDateTime.now());


                        ApiService apiService = ApiClient.getClient().create(ApiService.class);
                        Call<Void> call = apiService.sendNotifInfo(notif);
                        call.enqueue(new Callback<Void>() {
                            @Override
                            public void onResponse(Call<Void> call, Response<Void> response) {
                                if (response.isSuccessful()) {
                                    Log.d("API_Access", "Notification sent successfully!");
                                } else {
                                    Log.e("API_Access", "Failed: " + response.code());
                                }
                            }

                            @Override
                            public void onFailure(Call<Void> call, Throwable t) {
                                Log.e("API", "Error: " + t.getMessage());
                            }
                        });
                        // Intent to open your MapActivity
                        Intent mapIntent = new Intent(context, MapsActivity.class);
                        mapIntent.putExtra("latitude", Double.valueOf(latitude));
                        mapIntent.putExtra("longitude", Double.valueOf(longitude));

                        //mapIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                        // Wrap intent in PendingIntent for the notification
                        PendingIntent pendingIntent = PendingIntent.getActivity(
                                context,
                                0,
                                mapIntent,
                                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
                        );

                        // Create a notification channel (for Android 8+)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            CharSequence name = "Link Notifications";
                            String description = "Notifications that open MapActivity when clicked";
                            int importance = NotificationManager.IMPORTANCE_DEFAULT;
                            NotificationChannel channel = new NotificationChannel("location_channel", name, importance);
                            channel.setDescription(description);

                            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
                            notificationManager.createNotificationChannel(channel);
                        }

                        // Build notification
                        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "location_channel")
                                .setSmallIcon(android.R.drawable.ic_dialog_map)
                                .setContentTitle("Location Received")
                                .setContentText("Click to view location from " + sender)
                                .setPriority(NotificationCompat.PRIORITY_HIGH)
                                .setAutoCancel(true)
                                .setContentIntent(pendingIntent);

                        // Show notification
                        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
                        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                            return;
                        }
                        notificationManager.notify((int) System.currentTimeMillis(), builder.build());

                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }
            }
        }
    }
}

