package com.example.gymtrackerapp; // Keep your package name!

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DietActivity extends AppCompatActivity {

    // This tag tells Android Studio to stop complaining about the hardcoded "Diet Plan" text
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet);

        TextView tvTitle = findViewById(R.id.tvDietTitle);
        TextView tvDetails = findViewById(R.id.tvDietDetails);

        String category = getIntent().getStringExtra("CATEGORY");

        if (category == null) {
            category = "Unknown";
        }

        // Set the title
        tvTitle.setText(category + " Diet Plan");


        String dietPlan = getDietPlanForCategory(category);

        tvDetails.setText(dietPlan);
    }

    private String getDietPlanForCategory(String category) {
        switch (category) {
            case "Underweight":
                return "• Caloric Surplus (+500 calories)\n\n• Breakfast: 4 eggs, oatmeal with peanut butter...";
            case "Normal weight":
                return "• Maintenance Calories\n\n• Focus on a 40/30/30 split (Carbs/Protein/Fat)...";
            case "Overweight":
                return "• Caloric Deficit (-500 calories)\n\n• Breakfast: Black coffee, 2 boiled eggs...";
            case "Obese":
                return "• Strict Caloric Deficit\n\n• Focus entirely on whole, single-ingredient foods...";
            default:
                return "Calculate your BMI first to see a tailored plan!";
        }
    }
}