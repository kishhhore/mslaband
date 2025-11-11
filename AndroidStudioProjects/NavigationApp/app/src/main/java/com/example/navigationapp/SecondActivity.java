package com.example.navigationapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;

public class SecondActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Simple text view layout directly from code (alternative to XML)
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(android.view.Gravity.CENTER);

        TextView textView = new TextView(this);
        textView.setText("Welcome to Second Activity!");
        textView.setTextSize(22);
        textView.setPadding(16, 16, 16, 16);

        layout.addView(textView);
        setContentView(layout);
    }
}
