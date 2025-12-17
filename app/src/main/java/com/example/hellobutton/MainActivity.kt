package com.example.hellobutton

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Find the button by it's ID
        val clickButton: Button = findViewById(R.id.buttonClick)

        clickButton.setOnClickListener {
            Toast.makeText(this, "Hi! I'm Justine :)", Toast.LENGTH_SHORT).show()
        }
    }
}