package com.example.act3_horitzontal_table_layout_relative;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_12 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_12_menu);

        Button btnTableLayout = findViewById(R.id.btnTableLayout);
        Button btnGridLayout = findViewById(R.id.btnGridLayout);
        Button btnLinearLayout = findViewById(R.id.btnLinearLayout);

        btnTableLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity_12_Table.class);
            startActivity(intent);
        });

        btnGridLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity_12_Grid.class);
            startActivity(intent);
        });

        btnLinearLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity_12_Linear.class);
            startActivity(intent);
        });
    }
}
