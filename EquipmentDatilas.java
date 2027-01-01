package com.example.myapplication;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Details extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detailsequi_activity);

        dbHelper db = new dbHelper(this);
        String rawCode = getIntent().getStringExtra("code");
        final String equipmentCode = (rawCode != null) ? rawCode : "UNKNOWN";

        String status = db.getStatus(equipmentCode);

        // Format today's date safely for all API levels (minSdk 24+)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String today = sdf.format(new Date());

        // Populate the three TextViews defined in detailsequi_activity.xml
        TextView detailsText = findViewById(R.id.detailsText);
        TextView detailsText2 = findViewById(R.id.detailsText2);
        TextView detailsText3 = findViewById(R.id.detailsText3);

        detailsText.setText("Equipment: " + equipmentCode);
        detailsText2.setText("Current Status: " + status);
        detailsText3.setText("Date: " + today);

        EditText nameBox = findViewById(R.id.nameBox);

        findViewById(R.id.signOutButton).setOnClickListener(v -> {
            String name = nameBox.getText().toString().trim();

            if (name.isEmpty()) {
                nameBox.setError("Please enter your name");
                return;
            }

            if ("out".equalsIgnoreCase(status) || "out".equals(db.getStatus(equipmentCode))) {
                nameBox.setError("This equipment is already signed out");
                return;
            }

            // Calculate due date: today + 2 months
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.MONTH, 2);
            String dueDate = sdf.format(calendar.getTime());

            db.signOut(name, equipmentCode, today, dueDate);

            new AlertDialog.Builder(Details.this)
                    .setTitle("Signed out")
                    .setMessage(equipmentCode + " signed out to " + name + ".\nDue back: " + dueDate)
                    .setPositiveButton("OK", (dialog, which) -> finish())
                    .show();
        });
    }
}

