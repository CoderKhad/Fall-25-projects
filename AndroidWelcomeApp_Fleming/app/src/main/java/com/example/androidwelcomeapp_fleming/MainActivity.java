package com.example.androidwelcomeapp_fleming;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private LinearLayout mainLayout;
    private TextView welcomeText;
    private Button colorButton;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize
        mainLayout = findViewById(R.id.mainLayout);
        welcomeText = findViewById(R.id.welcomeText);
        colorButton = findViewById(R.id.colorChangeButton);
        random = new Random();

        // Button listener
        colorButton.setOnClickListener(v -> {
            int randomColor = Color.rgb(
                    random.nextInt(256),
                    random.nextInt(256),
                    random.nextInt(256)
            );
            mainLayout.setBackgroundColor(randomColor);
        });
    }
}