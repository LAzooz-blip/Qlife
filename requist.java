package com.example.myapplication;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Query extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect Java to XML
        setContentView(R.layout.query);

        // Connect to the database
        dbHelper db = new dbHelper(this);

        // Connect SearchBox and search button
        EditText SearchBox = findViewById(R.id.SearchBox);
        Button searchButton = findViewById(R.id.SearchButton);

        // Connect results TextView
        TextView resultsText = findViewById(R.id.ResultView);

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
        findViewById(R.id.QueryButton1).setOnClickListener(v ->
                resultsText.setText("Who had it? (tablet02):\n" + db.query1())
        );

        // Query 2
        findViewById(R.id.QueryButton2).setOnClickListener(v ->
                resultsText.setText("What was out? (Currently out):\n" + db.query2())
        );

        // Query 3
        findViewById(R.id.QueryButton3).setOnClickListener(v ->
                resultsText.setText("What is due this month? (April 2026):\n" + db.query3())
        );
    }
}

