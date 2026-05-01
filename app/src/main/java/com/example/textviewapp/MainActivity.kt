package com.example.textviewapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.textviewapp.R.id.ageTextViewId

class MainActivity : AppCompatActivity() {

    private lateinit var nameTextView: TextView
    private lateinit var  ageTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        nameTextView = findViewById<TextView>(R.id.nameTextViewId)
        ageTextView = findViewById<TextView>(ageTextViewId)
        nameTextView.setText("suporna Akter")
        ageTextView.setText("25 years old")


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}