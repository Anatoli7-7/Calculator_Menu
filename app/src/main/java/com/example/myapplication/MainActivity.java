package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView tvSymbol, tvResult;
    EditText et1, et2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.editT1);
        et2 = findViewById(R.id.editT2);
        tvSymbol = findViewById(R.id.textSymbol);
        tvResult = findViewById(R.id.textResult);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("+");
        menu.add("-");
        menu.add("*");
        menu.add("/");
        menu.add("C");
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String st = item.getTitle().toString();
        if (st.equals("C")) {
            // Clear everything
            et1.setText("");
            et2.setText("");
            tvSymbol.setText("?");
            tvResult.setText("Result");
        }
        else {
            // Change the symbol and perform the math
            tvSymbol.setText(st);
            doMath(st);
        }
        return super.onOptionsItemSelected(item);
    }

    private void doMath(String operator) {
        // Get the strings from the inputs
        String n1 = et1.getText().toString();
        String n2 = et2.getText().toString();

        // Check if the user actually typed something to avoid a crash
        if (n1.isEmpty() || n2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convert strings to numbers
        double num1 = Double.parseDouble(n1);
        double num2 = Double.parseDouble(n2);
        double res = 0;

        // Check the symbol and do the calculation
        switch (operator) {
            case "+":
                res = num1 + num2;
                break;

            case "-":
                res = num1 - num2;
                break;

            case "*":
                res = num1 * num2;
                break;

            case "/":
                if (num2 != 0) {
                    res = num1 / num2;
                }
                else {
                    tvResult.setText("Error"); // Division by zero
                    return;
                }
                break;
        }

        // Show the result in the TextView
        tvResult.setText(String.valueOf(res));
    }
}