package com.example.counter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int count = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button addButton = findViewById(R.id.addbutton);
        Button resetButton = findViewById(R.id.resetbutton);
        TextView counterTextView = findViewById(R.id.tv_counter);
        CalendarView cal = findViewById(R.id.calendarView);

        ProgressBar pb = findViewById(R.id.progressBar);

        counterTextView.setText("0");
        resetButton.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               count = 0;
               counterTextView.setText(String.valueOf(count));
               pb.setVisibility(View.GONE);           }
        });

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count += 2;
                counterTextView.setText(String.valueOf(count));
                pb.setVisibility(View.VISIBLE);

            }
        });

        cal.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                Toast.makeText(MainActivity.this, "year: "  + year + " month: " + month + " day: " + dayOfMonth, Toast.LENGTH_SHORT).show();
            }
        });

    }
}