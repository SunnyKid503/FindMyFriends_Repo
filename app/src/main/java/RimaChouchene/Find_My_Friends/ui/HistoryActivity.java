package RimaChouchene.Find_My_Friends.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import RimaChouchene.Find_My_Friends.MapsActivity;
import RimaChouchene.Find_My_Friends.R;
import RimaChouchene.Find_My_Friends.model.NotifInfo;
import RimaChouchene.Find_My_Friends.services.implementations.NotifInfoImpl;
import RimaChouchene.Find_My_Friends.services.interfaces.OnNotifFetchedListener;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NotifHistoryAdapter adapter;
    private NotifInfoImpl notifInfoImpl;
    private List<NotifInfo> notifList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        getSupportActionBar().hide();

        recyclerView = findViewById(R.id.recycler_view_history);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        notifInfoImpl = new NotifInfoImpl(this);


        // ✅ Fetch all notifications first
        notifInfoImpl.getAll(new OnNotifFetchedListener() {
            @Override
            public void onFetched(List<NotifInfo> notifications) {
                notifList = notifications;
                adapter = new NotifHistoryAdapter(notifications);
                recyclerView.setAdapter(adapter);
            }
        });
        Button viewMapButton = findViewById(R.id.view_map);

        // ✅ When clicking the "View All Locations" button
        viewMapButton.setOnClickListener(v -> {
            if (notifList == null || notifList.isEmpty()) return;

            // Extract coordinates and phone numbers
            ArrayList<Double> latitudes = new ArrayList<>();
            ArrayList<Double> longitudes = new ArrayList<>();
            ArrayList<String> phones = new ArrayList<>();

            for (NotifInfo notif : notifList) {
                latitudes.add(notif.getLatitude());
                longitudes.add(notif.getLongitude());
                phones.add(notif.getUserPhoneNumber());
            }

            // Send data to MapsActivity
            Intent intent = new Intent(HistoryActivity.this, MapsActivity.class);
            intent.putExtra("latitudes", latitudes);
            intent.putExtra("longitudes", longitudes);
            intent.putExtra("phones", phones);
            intent.putExtra("isMultiple", true);
            startActivity(intent);

        // ✅ Call getAll with a callback (listener)
        notifInfoImpl.getAll(new OnNotifFetchedListener() {
            @Override
            public void onFetched(List<NotifInfo> notifications) {
                adapter = new NotifHistoryAdapter(notifications, notif -> {
                    // When user clicks an item
                    Intent intent = new Intent(HistoryActivity.this, MapsActivity.class);
                    intent.putExtra("latitude", notif.getLatitude());
                    intent.putExtra("longitude", notif.getLongitude());
                    intent.putExtra("phone", notif.getUserPhoneNumber());
                    startActivity(intent);
                });
                recyclerView.setAdapter(adapter);
            }
        });
    });
}
}
