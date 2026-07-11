package com.example.mycalc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;

    String current = "";
    double firstNumber = 0;
    String operation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.tvDisplay);

        int[] numberButtons = {
                R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,
                R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9
        };

        for (int id : numberButtons) {
            Button b = findViewById(id);
            b.setOnClickListener(v -> {
                current += b.getText().toString();
                display.setText(current);
            });
        }

        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperation("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperation("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperation("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperation("/"));

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            current = "";
            firstNumber = 0;
            operation = "";
            display.setText("0");
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
    }

    private void setOperation(String op) {
        if (!current.isEmpty()) {
            firstNumber = Double.parseDouble(current);
            operation = op;
            current = "";
        }
    }

    private void calculate() {

        if (current.isEmpty()) return;

        double secondNumber = Double.parseDouble(current);
        double result = 0;

        switch (operation) {
            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber != 0)
                    result = firstNumber / secondNumber;
                break;
        }

        display.setText(String.valueOf(result));
        current = String.valueOf(result);
    }
}