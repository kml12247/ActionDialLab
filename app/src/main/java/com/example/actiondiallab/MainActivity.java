package com.example.actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etPhone;
    Button btnDial;
    // Task 3: Declare new buttons
    Button btnPolice, btnAmbulance, btnFire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind Views
        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        // --- Original Dialer Logic ---
        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = etPhone.getText().toString().trim();

                if (phoneNumber.isEmpty()) {
                    phoneNumber = "999";
                    Toast.makeText(MainActivity.this, "Defaulting to 999", Toast.LENGTH_SHORT).show();
                } else if (phoneNumber.startsWith("0")) {
                    phoneNumber = "+60" + phoneNumber.substring(1);
                }

                dialNumber(phoneNumber);
            }
        });

        // --- Task 3: Emergency Logic ---

        // Police (999)
        btnPolice.setOnClickListener(v -> dialNumber("999"));

        // Ambulance (999)
        btnAmbulance.setOnClickListener(v -> dialNumber("999"));

        // Fire / Bomba (994 is the direct line, though 999 works too)
        btnFire.setOnClickListener(v -> dialNumber("994"));
    }

    // Helper method to keep code clean
    private void dialNumber(String number) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + number));
        startActivity(dialIntent);
    }
}