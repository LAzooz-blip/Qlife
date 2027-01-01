package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect MainActivity.java to activity_main.xml
        setContentView(R.layout.activity_main);

        // Scan button: open scanner, then open Details
        findViewById(R.id.scanButton).setOnClickListener(v ->
                GmsBarcodeScanning.getClient(MainActivity.this).startScan()
                        .addOnSuccessListener(barcode -> {
                            Intent intent = new Intent(MainActivity.this, Details.class);
                            // Send the scanned QR code to Details activity
                            intent.putExtra("code", barcode.getRawValue());
                            startActivity(intent);
                        })
                        .addOnFailureListener(e ->
                                Toast.makeText(MainActivity.this, "Scan failed: " + e.getMessage(),
                                        Toast.LENGTH_LONG).show()));

        // Queries button: open Qury activity
        findViewById(R.id.queryButten).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Qury.class)));
    }
}
