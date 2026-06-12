package com.example.gymtrackerapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class WorkoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        TextView tvTitle = findViewById(R.id.tvWorkoutTitle);
        ListView listView = findViewById(R.id.listViewWorkouts);

        String category = getIntent().getStringExtra("CATEGORY");
        tvTitle.setText(category + " Workout Plan");

        ArrayList<String> workoutList = new ArrayList<>();

        if ("Underweight".equals(category)) {
            workoutList.add("Day 1: Heavy Squats & Leg Press (4 sets of 8)");
            workoutList.add("Day 2: Bench Press & Dumbbell Flys (4 sets of 8)");
            workoutList.add("Day 3: Rest & Recovery");
            workoutList.add("Day 4: Deadlifts & Pull-ups (4 sets of 8)");
        } else if ("Normal Weight".equals(category)) {
            workoutList.add("Day 1: Full Body Strength Training");
            workoutList.add("Day 2: 45 mins active sports (e.g., Cricket net practice)");
            workoutList.add("Day 3: Upper Body Hypertrophy");
            workoutList.add("Day 4: Rest");
        } else if ("Overweight".equals(category)) {
            workoutList.add("Day 1: 30 mins HIIT Cardio + Light weights");
            workoutList.add("Day 2: Pitch running sprints or 5km jog");
            workoutList.add("Day 3: Push/Pull/Legs split");
            workoutList.add("Day 4: Swimming or Cycling (Low impact)");
        } else {
            workoutList.add("Day 1: 30 mins Brisk Walking");
            workoutList.add("Day 2: Water Aerobics or Swimming");
            workoutList.add("Day 3: Rest");
            workoutList.add("Day 4: Light Dumbbell exercises (Seated)");
        }


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, workoutList);
        listView.setAdapter(adapter);
    }
}