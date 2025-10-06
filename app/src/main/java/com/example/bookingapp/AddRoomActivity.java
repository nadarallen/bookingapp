package com.example.bookingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddRoomActivity extends AppCompatActivity {

    private static final int REQ_PICK_LOCATION = 100;
    private double latitude = 0, longitude = 0;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_room);

        EditText etName = findViewById(R.id.etRoomName);
        EditText etCapacity = findViewById(R.id.etCapacity);
        EditText etDesc = findViewById(R.id.etDescription);
        Button btnPick = findViewById(R.id.btnPickLocation);
        Button btnSave = findViewById(R.id.btnSaveRoom);

        btnPick.setOnClickListener(v -> {
            Intent i = new Intent(AddRoomActivity.this, MapPickerActivity.class);
            startActivityForResult(i, REQ_PICK_LOCATION);
        });

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String cap = etCapacity.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();

            if (name.isEmpty() || cap.isEmpty() || desc.isEmpty() || latitude == 0) {
                Toast.makeText(this, "Please fill all fields and select location", Toast.LENGTH_SHORT).show();
                return;
            }

            FirebaseFirestore db = FirebaseFirestore.getInstance();
            FirebaseAuth auth = FirebaseAuth.getInstance();

            Map<String, Object> room = new HashMap<>();
            room.put("name", name);
            room.put("capacity", Integer.parseInt(cap));
            room.put("description", desc);
            room.put("latitude", latitude);
            room.put("longitude", longitude);
            room.put("createdBy", auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "guest");

            db.collection("rooms").add(room)
                    .addOnSuccessListener(doc -> {
                        Toast.makeText(this, "Room added!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_PICK_LOCATION && resultCode == RESULT_OK && data != null) {
            latitude = data.getDoubleExtra("lat", 0);
            longitude = data.getDoubleExtra("lng", 0);
            Toast.makeText(this, "Location selected!", Toast.LENGTH_SHORT).show();
        }
    }
}
