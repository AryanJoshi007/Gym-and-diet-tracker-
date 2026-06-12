package com.example.gymtrackerapp; // Make sure this matches your package name!

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etHeight;
    private Button btnCalculate, btnViewWorkout, btnViewDiet;
    private TextView tvBmiResult;


    private String currentCategory = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvBmiResult = findViewById(R.id.tvBmiResult);
        btnViewWorkout = findViewById(R.id.btnViewWorkout);
        btnViewDiet = findViewById(R.id.btnViewDiet);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAndShowBMI();
            }
        });

        btnViewWorkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, WorkoutActivity.class);
                // NEW: Send the category to WorkoutActivity
                intent.putExtra("CATEGORY", currentCategory);
                startActivity(intent);
            }
        });

        btnViewDiet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DietActivity.class);
                // NEW: Send the category to DietActivity
                intent.putExtra("CATEGORY", currentCategory);
                startActivity(intent);
            }
        });
    }

    private void calculateAndShowBMI() {
        String weightStr = etWeight.getText().toString();
        String heightStr = etHeight.getText().toString();

        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(this, "Please enter both weight and height", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            float weight = Float.parseFloat(weightStr);
            float heightCm = Float.parseFloat(heightStr);
            float heightM = heightCm / 100;
            float bmi = weight / (heightM * heightM);


            if (bmi < 18.5) {
                currentCategory = "Underweight";
            } else if (bmi >= 18.5 && bmi < 24.9) {
                currentCategory = "Normal weight"; // Lowercase 'w'
            } else if (bmi >= 25 && bmi < 29.9) {
                currentCategory = "Overweight";
            } else {
                currentCategory = "Obese";
            }

            String resultText = String.format("Your BMI: %.1f\nCategory: %s", bmi, currentCategory);
            tvBmiResult.setText(resultText);

            btnViewWorkout.setVisibility(View.VISIBLE);
            btnViewDiet.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}