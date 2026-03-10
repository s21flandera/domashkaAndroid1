package com.example.intents

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val inputField = findViewById<EditText>(R.id.editText)
        val bttn1 = findViewById<Button>(R.id.button1)
        val bttn2 = findViewById<Button>(R.id.button2)
        val bttn3 = findViewById<Button>(R.id.button3)

        bttn1.setOnClickListener {
            val inputText = inputField.text.toString()
            if (inputText.isNotEmpty()) {
                val intent = Intent(this, MainActivity2::class.java)

                intent.putExtra("Text", inputText)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Print text pls", Toast.LENGTH_SHORT).show()
            }
        }

        bttn2.setOnClickListener {
            val number = inputField.text.toString()
            if (number.isNotEmpty() && number.matches(Regex("^(\\+7|8)\\d{10}"))) {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = "tel:$number".toUri()
                startActivity(intent)
            } else {
                Toast.makeText(this, "Wrong phone number", Toast.LENGTH_SHORT).show()
            }
        }

        bttn3.setOnClickListener {
            val shareText = inputField.text.toString()
            if (shareText.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_SEND)
                intent.putExtra(Intent.EXTRA_TEXT, shareText)
                intent.type = "text/plain"

                startActivity(Intent.createChooser(intent, "Share using:"))
            } else {
                Toast.makeText(this, "Print text pls", Toast.LENGTH_SHORT).show()
            }
        }
    }
}