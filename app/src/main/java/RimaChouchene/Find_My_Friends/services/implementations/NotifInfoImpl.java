package RimaChouchene.Find_My_Friends.services.implementations;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import androidx.annotation.Nullable;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import RimaChouchene.Find_My_Friends.data.NotifTableInfo;
import RimaChouchene.Find_My_Friends.data.SQLiteService;
import RimaChouchene.Find_My_Friends.model.NotifInfo;
import RimaChouchene.Find_My_Friends.network.ApiClient;
import RimaChouchene.Find_My_Friends.network.ApiService;
import RimaChouchene.Find_My_Friends.services.interfaces.NotifInfoInterface;
import RimaChouchene.Find_My_Friends.services.interfaces.OnNotifFetchedListener;
import RimaChouchene.Find_My_Friends.ui.NotifHistoryAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotifInfoImpl extends SQLiteService implements NotifInfoInterface {
    static String LOG_TAG = "POSITION_ACCESS";
    private final ApiService apiService;
    private final List<NotifInfo> notifList = new ArrayList<>();
    public NotifInfoImpl(@Nullable Context context) {
        super(context);
        apiService = ApiClient.getClient().create(ApiService.class);
    }

    public List<NotifInfo> getAll(OnNotifFetchedListener listener) {
        apiService.getAllNotifInfo().enqueue(new Callback<List<NotifInfo>>() {
            @Override
            public void onResponse(Call<List<NotifInfo>> call, Response<List<NotifInfo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listener.onFetched(response.body());
                } else {
                    listener.onFetched(new ArrayList<>());
                }
            }

            @Override
            public void onFailure(Call<List<NotifInfo>> call, Throwable t) {
                listener.onFetched(new ArrayList<>());
                Log.e("NotifInfoImpl", "Error: " + t.getMessage());
            }
        });
        // Return current list (may be empty until the callback finishes)
        return notifList;
    }

    @Override
    public List<NotifInfo> getForPhoneNumber(String phoneNumber) {
        try {
            List<NotifInfo> notifList = new ArrayList<>();
            String selectQuery = "SELECT * FROM " + NotifTableInfo.TABLE_NAME +
                    " WHERE " + NotifTableInfo.PHONE_ATTRIBUTE_NAME + " =?";

            SQLiteDatabase  db = this.getReadableDatabase();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{phoneNumber});

            if (cursor.moveToFirst()) {
                do {
                    NotifInfo notifInfo = new NotifInfo();
                    notifInfo.setId(cursor.getInt(0));
                    notifInfo.setLatitude(cursor.getDouble(1));
                    notifInfo.setLongitude(cursor.getDouble(2));
                    notifInfo.setUserPhoneNumber(cursor.getString(3));

                    DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                    LocalDateTime retrievedDateTime = LocalDateTime.parse(cursor.getString(4), formatter);
                    notifInfo.setReceptionDate(retrievedDateTime);

                    notifList.add(notifInfo);
                } while (cursor.moveToNext());
            }

            cursor.close();
            db.close();
            return notifList;

        } catch (Exception ex) {
            Log.e(LOG_TAG, ex.getMessage());
            return Collections.emptyList();
        }
    }


}

