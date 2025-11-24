package RimaChouchene.Find_My_Friends.location;

import android.telephony.SmsManager;

public class LocationCallBackImpl implements LocationCallback{

    @Override
    public void onLocationRequested(double latitude, double longitude,String sender) {
        String locationMessage = "Latitude = " + latitude + "longitude = " + longitude;
        // Send SMS back to the sender
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(sender, null, locationMessage, null, null);

    }

    @Override
    public void onLocationUnavailable() {
        // fallback or notify user
    }
}
