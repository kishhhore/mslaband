package com.example.graphicalshapes;  // change to your package

import android.app.Activity;
import android.os.Bundle;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Create and set custom view
        MyView myView = new MyView(this);
        setContentView(myView);
    }
}
