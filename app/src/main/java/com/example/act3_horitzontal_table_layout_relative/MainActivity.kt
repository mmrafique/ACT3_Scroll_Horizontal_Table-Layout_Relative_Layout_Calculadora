package com.example.act3_horitzontal_table_layout_relative

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnActivity11 = findViewById<Button>(R.id.btnActivity11)
        val btnActivity12 = findViewById<Button>(R.id.btnActivity12)

        btnActivity11.setOnClickListener {
            val intent = Intent(this, Activity_11::class.java)
            startActivity(intent)
        }

        btnActivity12.setOnClickListener {
            val intent = Intent(this, Activity_12::class.java)
            startActivity(intent)
        }

        val btnActivity13 = findViewById<Button>(R.id.btnActivity13)
        btnActivity13.setOnClickListener {
            val intent = Intent(this, Activity_13::class.java)
            startActivity(intent)
        }

        val btnActivity14 = findViewById<Button>(R.id.btnActivity14)
        btnActivity14.setOnClickListener {
            val intent = Intent(this, Activity_14::class.java)
            startActivity(intent)
        }
    }
}