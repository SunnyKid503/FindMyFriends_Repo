package RimaChouchene.Find_My_Friends;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

import RimaChouchene.Find_My_Friends.databinding.ActivityMapsBinding;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private double latitude;
    private double longitude;
    ArrayList<Double> lats;
    ArrayList<Double> longs;
    private MapView mapView;
    private GoogleMap googleMap;
    boolean isMultiple;
    private MaterialButton btnBack, btnToggleTraffic;
    private boolean isTrafficEnabled = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_maps);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        isMultiple = getIntent().getBooleanExtra("isMultiple", false);
        if(isMultiple) {
            lats =  (ArrayList<Double>) getIntent().getSerializableExtra("latitudes");
            longs =  (ArrayList<Double>) getIntent().getSerializableExtra("longitudes");
        }

        latitude = getIntent().getDoubleExtra("latitude", 0);
        longitude = getIntent().getDoubleExtra("longitude", 0);

        // Initialize buttons
        btnBack = findViewById(R.id.btn_back);
        btnToggleTraffic = findViewById(R.id.btn_toggle_traffic);

        // Set up button click listeners
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Go back to previous activity (History)
            }
        });

        btnToggleTraffic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleTraffic();
            }
        });

        mapView = findViewById(R.id.mapView);
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        googleMap = map;

        if(isMultiple) {
            for(int i = 0; i < longs.size(); i++){
                LatLng location = new LatLng(lats.get(i), longs.get(i));
                googleMap.addMarker(new MarkerOptions()
                        .position(location)
                        .title("Friend's Location " + (i + 1)));

                // Move camera to the first location
                if (i == 0) {
                    googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 12f));
                }
            }
        } else {
            LatLng location = new LatLng(latitude, longitude);
            googleMap.addMarker(new MarkerOptions()
                    .position(location)
                    .title("Friend's Location"));
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 15f));
        }

        // Enable additional map features
        googleMap.getUiSettings().setZoomControlsEnabled(true);
        googleMap.getUiSettings().setCompassEnabled(true);
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
    }

    private void toggleTraffic() {
        if (googleMap != null) {
            isTrafficEnabled = !isTrafficEnabled;
            googleMap.setTrafficEnabled(isTrafficEnabled);

            if (isTrafficEnabled) {
                btnToggleTraffic.setText("Hide Traffic");
                Toast.makeText(this, "Traffic data enabled", Toast.LENGTH_SHORT).show();
            } else {
                btnToggleTraffic.setText("Show Traffic");
                Toast.makeText(this, "Traffic data disabled", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        mapView.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        mapView.onStop();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mapView.onDestroy();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        mapView.onLowMemory();
    }
}