package com.example.layoutmanager; // change package if your project uses different package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    EditText edtNum1, edtNum2;
    Button btnAdd, btnSub, btnClear, btnExit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // link views
        edtNum1 = findViewById(R.id.edtNum1);
        edtNum2 = findViewById(R.id.edtNum2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnClear = findViewById(R.id.btnClear);
        btnExit = findViewById(R.id.btnExit);
        tvResult = findViewById(R.id.tvResult);

        // event listeners
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { performOperation('+'); }
        });

        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { performOperation('-'); }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtNum1.setText("");
                edtNum2.setText("");
                tvResult.setText("Result: ");
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        });

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)  {
                Toast.makeText(MainActivity.this, "Exiting app", Toast.LENGTH_SHORT).show();
                finish(); // close activity
            }
        });
    }

    private void performOperation(char op) {
        String s1 = edtNum1.getText().toString().trim();
        String s2 = edtNum2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);
            double res;
            if (op == '+') res = n1 + n2;
            else res = n1 - n2;

            // show in result TextView and toast
            tvResult.setText("Result: " + res);
            Toast.makeText(MainActivity.this, "Result = " + res, Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "Invalid number format", Toast.LENGTH_SHORT).show();
        }
    }
}
