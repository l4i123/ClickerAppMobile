package com.example.clickclick;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textCounter = findViewById(R.id.textCounter);
        Button buttonClick = findViewById(R.id.buttonClick);

        buttonClick.setOnClickListener(v -> {
            counter++;
            textCounter.setText(String.valueOf(counter));
        });
    }
}
