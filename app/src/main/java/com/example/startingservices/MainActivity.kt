package com.example.startingservices

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTextNumber = findViewById<EditText>(R.id.editTextNumber)
        val startButton = findViewById<Button>(R.id.button)

        startButton.setOnClickListener {
            val startValue = inputTextNumber.text.toString().trim().toIntOrNull()

            if (startValue == null || startValue < 0) {
                Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val intent = Intent(this, CountdownService::class.java)
            intent.putExtra(CountdownService.START_VALUE, startValue)

            startService(intent)
        }
    }
}