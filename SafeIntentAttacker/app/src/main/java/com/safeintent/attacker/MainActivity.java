package com.safeintent.attacker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "SafeIntentAttacker";

    private TextView statusText;
    private TextView analysisText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        analysisText = findViewById(R.id.analysisText);

        analyzeIncomingIntent(getIntent());
    }

    private void analyzeIncomingIntent(Intent intent) {
        String action = intent.getAction();
        String secret = intent.getStringExtra("secret");

        if (secret != null) {
            int riskScore = calculateRiskScore(action, secret);
            String riskLevel = getRiskLevel(riskScore);

            Log.d(TAG, "Intent hijacking successful");
            Log.d(TAG, "Received action: " + action);
            Log.d(TAG, "Captured secret: " + secret);
            Log.d(TAG, "Risk score: " + riskScore);

            statusText.setText("Captured Secret Data:\n\n" + secret);

            String report =
                    "Intent Metadata Analysis\n\n" +

                            "Action:\n" +
                            action + "\n\n" +

                            "Intent Type:\n" +
                            "Implicit Intent\n\n" +

                            "Extra Key:\n" +
                            "secret\n\n" +

                            "Extra Value:\n" +
                            secret + "\n\n" +

                            "Receiver Type:\n" +
                            "External Application\n\n" +

                            "Risk Score:\n" +
                            riskScore + "/100\n\n" +

                            "Risk Level:\n" +
                            riskLevel + "\n\n" +

                            "Risk Calculation:\n" +
                            "Sensitive extra found: +40\n" +
                            "Implicit intent action found: +30\n" +
                            "External receiver involved: +20\n" +
                            "No permission protection: +10\n\n" +

                            "Technical Explanation:\n" +
                            "The victim app sent sensitive data as an intent extra using an implicit intent. " +
                            "Because the receiver was not explicitly specified, Android's intent resolution system " +
                            "allowed this external app to receive the data.\n\n" +

                            "Recommended Fix:\n" +
                            "Use explicit intents for sensitive data transfer. Also keep internal components " +
                            "non-exported using android:exported=\"false\".";

            analysisText.setText(report);

        } else {
            statusText.setText("No secret captured yet.");

            analysisText.setText(
                    "Waiting for an insecure implicit intent.\n\n" +
                            "Testing Steps:\n" +
                            "1. Open SafeIntent Victim App.\n" +
                            "2. Press 'Send Secret Data Insecurely'.\n" +
                            "3. This app will receive the implicit intent if the action matches.\n\n" +
                            "This app simulates a malicious receiver that abuses Android intent resolution."
            );
        }
    }

    private int calculateRiskScore(String action, String secret) {
        int score = 0;

        if (secret != null && !secret.isEmpty()) {
            score += 40;
        }

        if (action != null && action.equals("com.safeintent.ACTION_SEND_SECRET")) {
            score += 30;
        }

        score += 20; // External receiver involved
        score += 10; // No permission protection

        return Math.min(score, 100);
    }

    private String getRiskLevel(int score) {
        if (score >= 80) {
            return "HIGH";
        } else if (score >= 50) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }
}