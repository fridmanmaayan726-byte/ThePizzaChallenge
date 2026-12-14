package com.example.thepizzachallenge;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultsActivity extends AppCompatActivity {

    private TextView tvFinalScore;
    private TextView tvResultMessage;
    private Button btnPlayAgain;
    private Button btnMainMenu;
    private ImageView imgResultPizza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_results);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Connect UI views using their XML IDs
        tvFinalScore = findViewById(R.id.tvFinalScore);
        tvResultMessage = findViewById(R.id.tvResultMessage);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnMainMenu = findViewById(R.id.btnMainMenu);
        imgResultPizza = findViewById(R.id.imgResultPizza);

        // Get score passed from GameActivity
        int score = getIntent().getIntExtra("SCORE", 0);

        // Display final score formatted as "85/100"
        tvFinalScore.setText(score + "/100");

        // Set result message according to final score range
        if (score >= 90) {
            tvResultMessage.setText("Amazing! Perfect Pizza Chef!");
        } else if (score >= 70) {
            tvResultMessage.setText("Great job!");
        } else if (score >= 40) {
            tvResultMessage.setText("Good effort! Keep practicing!");
        } else {
            tvResultMessage.setText("Don't give up! Try again!");
        }

        // Set click listeners for navigation
        btnPlayAgain.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, GameActivity.class);
            startActivity(intent);
            finish();
        });

        btnMainMenu.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, MenuActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
