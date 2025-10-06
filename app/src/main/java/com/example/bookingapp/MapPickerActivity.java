package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

public class MapPickerActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap gmap;
    private LatLng selectedLatLng;
    private Marker marker;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_picker);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.mapPicker);
        mapFragment.getMapAsync(this);

        Button btnConfirm = findViewById(R.id.btnConfirmLocation);
        btnConfirm.setOnClickListener(v -> {
            if (selectedLatLng == null) {
                Toast.makeText(this, "Tap on map to select location", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent result = new Intent();
            result.putExtra("lat", selectedLatLng.latitude);
            result.putExtra("lng", selectedLatLng.longitude);
            setResult(RESULT_OK, result);
            finish();
        });
    }

    @Override public void onMapReady(GoogleMap googleMap) {
        gmap = googleMap;
        gmap.setOnMapClickListener(latLng -> {
            selectedLatLng = latLng;
            if (marker != null) marker.remove();
            marker = gmap.addMarker(new MarkerOptions().position(latLng).title("Selected Location"));
            gmap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16f));
        });
    }
}
