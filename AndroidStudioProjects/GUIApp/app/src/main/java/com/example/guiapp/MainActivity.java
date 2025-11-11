package com.example.guiapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    float fontSize = 24;
    int colorIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextView textView = findViewById(R.id.textView1);
        Button btnFont = findViewById(R.id.button1);
        Button btnColor = findViewById(R.id.button2);

        btnFont.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fontSize += 4;
                if (fontSize > 40)
                    fontSize = 20;
                textView.setTextSize(fontSize);
            }
        });

        btnColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.MAGENTA, Color.CYAN};
                textView.setTextColor(colors[colorIndex]);
                colorIndex = (colorIndex + 1) % colors.length;
            }
        });
    }
}
