package com.safeintent.victim;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecureReceiverActivity extends AppCompatActivity {

    private TextView receivedSecretText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secure_receiver);

        receivedSecretText = findViewById(R.id.receivedSecretText);

        String secret = getIntent().getStringExtra("secret");

        if (secret != null) {
            receivedSecretText.setText("Received safely inside Victim App:\n" + secret);
        } else {
            receivedSecretText.setText("No secret data received.");
        }
    }
}