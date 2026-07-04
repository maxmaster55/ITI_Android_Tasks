package com.example.salarysystem;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Spinner sp_countries = findViewById(R.id.sp_country);

        ArrayAdapter<CharSequence> country_adapter = ArrayAdapter.createFromResource(
                this,
                R.array.countries,
                android.R.layout.simple_spinner_item
        );
        country_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_countries.setAdapter(country_adapter);


        Spinner sp_jobs = findViewById(R.id.sp_job);
        ArrayAdapter<CharSequence> job_adapter = ArrayAdapter.createFromResource(
                this,
                R.array.jobs,
                android.R.layout.simple_spinner_item
        );
        job_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_jobs.setAdapter(job_adapter);
    }
}