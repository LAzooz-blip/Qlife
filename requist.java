package com.example.myapplication;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Qury extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect Java to XML
        setContentView(R.layout.query_activty);

        // Connect to the database
        dbHelper db = new dbHelper(this);

        // Connect XML input fields
        EditText equipBox = findViewById(R.id.equipBox);
        EditText dateBox = findViewById(R.id.dateBox);
        EditText monthBox = findViewById(R.id.monthBox);

        // Connect SearchBox and search button
        EditText SearchBox = findViewById(R.id.SerchBox);
        Button searchButton = findViewById(R.id.searchButton);

        // Connect results TextView
        TextView resultsText = findViewById(R.id.resultsText);

        // Search function
        searchButton.setOnClickListener(v -> {
            String searchText = SearchBox.getText().toString().trim();

            if (searchText.isEmpty()) {
                SearchBox.setError("Please enter something to search");
            } else {
                resultsText.setText(db.search(searchText));
            }
        });

        // Query 1
        findViewById(R.id.q1Button).setOnClickListener(v ->
                resultsText.setText(
                        db.query1(
                                equipBox.getText().toString().trim(),
                                dateBox.getText().toString().trim()
                        )
                )
        );

        // Query 2
        findViewById(R.id.q2Button).setOnClickListener(v ->
                resultsText.setText(
                        db.query2(
                                dateBox.getText().toString().trim()
                        )
                )
        );

        // Query 3
        findViewById(R.id.q3Button).setOnClickListener(v ->
                resultsText.setText(
                        db.query3(
                                monthBox.getText().toString().trim()
                        )
                )
        );
    }
}
