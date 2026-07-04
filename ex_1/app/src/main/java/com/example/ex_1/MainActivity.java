package com.example.ex_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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

        EditText et_name = findViewById(R.id.et_name);
        EditText et_age = findViewById(R.id.et_age);
        EditText et_dep = findViewById(R.id.et_dep);
        Button btn = findViewById(R.id.button);
        TextView txt_name = findViewById(R.id.textView_name);
        TextView txt_age = findViewById(R.id.textView_age);
        TextView txt_dep = findViewById(R.id.textView_deb);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = et_name.getText().toString();
                String dep = et_dep.getText().toString();
                if (name.isEmpty()){
                    txt_name.setText("Enter a name");
                    txt_age.setText("Enter an Age");
                    txt_dep.setText("Enter an Department");
                }else {
                    txt_name.setText("Name: " + name.trim());
                    String age_str = et_age.getText().toString();
                    int age = 0;
                    if (!age_str.isEmpty()) {
                        age = Integer.parseInt(age_str);
                    }else {
                        txt_age.setText("Enter an Age");
                    }
                    if (age >= 100) {
                        txt_age.setText("How are u using a phone ?");
                        Toast.makeText(MainActivity.this, "Age can't be more than 100", Toast.LENGTH_LONG).show();
                    }else{
                        txt_age.setText("Age: " + age);
                    }
                    txt_dep.setText("Department: " + dep.trim());
                }

            }
        });


    }



}