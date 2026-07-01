package com.example.calcy;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

import androidx.appcompat.app.AppCompatDelegate;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private TextView tvExpression;
    private TextView tvResult;
    Calculator calculator = new Calculator();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        MaterialButton btn0 = findViewById(R.id.btn0);
        MaterialButton btn1 = findViewById(R.id.btn1);
        MaterialButton btn2 = findViewById(R.id.btn2);
        MaterialButton btn3 = findViewById(R.id.btn3);
        MaterialButton btn4 = findViewById(R.id.btn4);
        MaterialButton btn5 = findViewById(R.id.btn5);
        MaterialButton btn6 = findViewById(R.id.btn6);
        MaterialButton btn7 = findViewById(R.id.btn7);
        MaterialButton btn8 = findViewById(R.id.btn8);
        MaterialButton btn9 = findViewById(R.id.btn9);

        MaterialButton btnPlus = findViewById(R.id.btnAdd);
        MaterialButton btnMinus = findViewById(R.id.btnSubtract);
        MaterialButton btnMultiply = findViewById(R.id.btnMultiply);
        MaterialButton btnDivide = findViewById(R.id.btnDivide);
        MaterialButton btnDot = findViewById(R.id.btnDot);

        MaterialButton btnEqual = findViewById(R.id.btnEquals);
        MaterialButton btnClear = findViewById(R.id.btnClear);
        MaterialButton btnDelete = findViewById(R.id.btnDelete);

        btn0.setOnClickListener(v -> append("0"));
        btn1.setOnClickListener(v -> append("1"));
        btn2.setOnClickListener(v -> append("2"));
        btn3.setOnClickListener(v -> append("3"));
        btn4.setOnClickListener(v -> append("4"));
        btn5.setOnClickListener(v -> append("5"));
        btn6.setOnClickListener(v -> append("6"));
        btn7.setOnClickListener(v -> append("7"));
        btn8.setOnClickListener(v -> append("8"));
        btn9.setOnClickListener(v -> append("9"));

        btnPlus.setOnClickListener(v -> append("+"));
        btnMinus.setOnClickListener(v -> append("-"));
        btnMultiply.setOnClickListener(v -> append("*"));
        btnDivide.setOnClickListener(v -> append("/"));
        btnDot.setOnClickListener(v -> append("."));

        btnDelete.setOnClickListener(v -> {
            calculator.deleteLast();
            tvExpression.setText(calculator.getExpression());
        });

        btnClear.setOnClickListener(v -> {
            calculator.clear();
            tvExpression.setText("");
            tvResult.setText("");
        });


        btnEqual.setOnClickListener(v -> {
            String result = calculator.evaluate();

            tvResult.setText(result);

            if (!result.equals("Error")) {
                tvExpression.setText(calculator.getExpression());
            }
        });
    }
    private void append(String value) {
        calculator.append(value);
        tvExpression.setText(calculator.getExpression());
    }
}

class Calculator {

    private final StringBuilder expression = new StringBuilder();

    public void append(String value) {
        expression.append(value);
    }

    public void clear() {
        expression.setLength(0);
    }

    public void deleteLast() {
        if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
        }
    }

    public String getExpression() {
        return expression.toString();
    }

    public String evaluate() {
        try {
            Expression exp = new ExpressionBuilder(expression.toString()).build();
            double result = exp.evaluate();

            String value;

            if (result == (long) result) {
                value = String.valueOf((long) result);
            } else {
                value = String.valueOf(result);
            }

            // Allow chaining calculations
            expression.setLength(0);
            expression.append(value);

            return value;

        } catch (Exception e) {
            return "Error";
        }
    }
}