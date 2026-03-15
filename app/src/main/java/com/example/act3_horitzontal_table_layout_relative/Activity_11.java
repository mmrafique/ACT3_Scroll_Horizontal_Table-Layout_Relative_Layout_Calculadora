package com.example.act3_horitzontal_table_layout_relative;

import android.os.Bundle;
import android.widget.HorizontalScrollView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_11 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_11);

        HorizontalScrollView horizontalScroll = findViewById(R.id.horizontalScroll);
        ToggleButton toggleScrollbar = findViewById(R.id.toggleScrollbar);

        toggleScrollbar.setOnCheckedChangeListener((buttonView, isChecked) -> {
            horizontalScroll.setHorizontalScrollBarEnabled(isChecked);
        });
    }
}
