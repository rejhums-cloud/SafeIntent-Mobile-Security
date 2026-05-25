package com.safeintent.victim;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "SafeIntentVictim";

    private static final String SECRET_DATA = "SESSION_TOKEN_12345";
    private static final String ACTION_SEND_SECRET = "com.safeintent.ACTION_SEND_SECRET";
    private static final String EXTRA_SECRET_KEY = "secret";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button insecureButton = findViewById(R.id.insecureButton);
        Button secureButton = findViewById(R.id.secureButton);
        Button infoButton = findViewById(R.id.infoButton);

        insecureButton.setOnClickListener(v -> sendSecretInsecurely());
        secureButton.setOnClickListener(v -> sendSecretSecurely());
        infoButton.setOnClickListener(v -> openSecurityReport());

        Log.d(TAG, "Victim App started");
    }

    private void sendSecretInsecurely() {
        /*
         * Vulnerable implementation:
         * This method sends sensitive data using an implicit intent.
         *
         * Security problem:
         * The receiver is not explicitly specified.
         * Any external app with a matching intent-filter can receive this data.
         */
        Intent intent = new Intent(ACTION_SEND_SECRET);
        intent.putExtra(EXTRA_SECRET_KEY, SECRET_DATA);

        Log.d(TAG, "Sending secret using insecure implicit intent");
        Log.d(TAG, "Intent action: " + ACTION_SEND_SECRET);
        Log.d(TAG, "Extra key: " + EXTRA_SECRET_KEY);
        Log.d(TAG, "Extra value: " + SECRET_DATA);

        Toast.makeText(
                this,
                "Sending secret using insecure implicit intent",
                Toast.LENGTH_SHORT
        ).show();

        startActivity(intent);
    }

    private void sendSecretSecurely() {
        /*
         * Secure implementation:
         * This method sends sensitive data using an explicit intent.
         *
         * Security benefit:
         * The receiver is explicitly set to SecureReceiverActivity inside this app.
         * External apps cannot hijack this communication flow.
         */
        Intent intent = new Intent(MainActivity.this, SecureReceiverActivity.class);
        intent.putExtra(EXTRA_SECRET_KEY, SECRET_DATA);

        Log.d(TAG, "Sending secret using secure explicit intent");
        Log.d(TAG, "Target component: SecureReceiverActivity");
        Log.d(TAG, "Extra key: " + EXTRA_SECRET_KEY);
        Log.d(TAG, "Extra value: " + SECRET_DATA);

        Toast.makeText(
                this,
                "Sending secret using secure explicit intent",
                Toast.LENGTH_SHORT
        ).show();

        startActivity(intent);
    }

    private void openSecurityReport() {
        /*
         * Opens the educational security report screen.
         * This screen explains the vulnerability, impact, and mitigation.
         */
        Log.d(TAG, "Opening Security Report screen");

        Intent intent = new Intent(MainActivity.this, InfoActivity.class);
        startActivity(intent);
    }
}