package com.example.intents

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        var textField = findViewById<TextView>(R.id.textView)

        var textFromFirst = intent.getStringExtra("Text")
        textField.text = textFromFirst
    }
}