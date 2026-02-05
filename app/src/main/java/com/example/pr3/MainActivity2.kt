package com.example.pr3

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var button : Button = findViewById(R.id.button6)
        var button2 : Button = findViewById(R.id.button7)
        var button3 : Button = findViewById(R.id.button8)
        var button4 : Button = findViewById(R.id.button9)
        button.setOnClickListener {
            wrongAnswer(button, button2, button4)
        }
        button2.setOnClickListener {
            wrongAnswer(button2, button, button4)
        }
        button3.setOnClickListener {
            navigateToThirdActivity()
        }
        button4.setOnClickListener {
            wrongAnswer(button4, button, button2)
        }
    }
    fun wrongAnswer (button: Button, buttonClear: Button, buttonClear2: Button)
    {
        button.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FF1010"))
        buttonClear.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E3E3E3"))
        buttonClear2.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E3E3E3"))
        var wrongAnswerText : TextView = findViewById(R.id.textView3)
        wrongAnswerText.visibility = View.VISIBLE
    }

    private fun navigateToThirdActivity() {
        val intent = Intent(this, MainActivity3::class.java)
        startActivity(intent)
    }
}