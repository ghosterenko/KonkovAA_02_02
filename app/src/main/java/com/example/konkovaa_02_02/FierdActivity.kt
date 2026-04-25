package com.example.konkovaa_02_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class FierdActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fierd)

        val btn = findViewById<Button>(R.id.btnReg)

        val inputN = findViewById<TextView>(R.id.inputNumber)
        val outputN = findViewById<TextView>(R.id.outputNumber)

        val setting = getSharedPreferences("PREF", MODE_PRIVATE)
        inputN.text = setting.getString("INPUT", "").toString()
        outputN.text = setting.getString("OUTPUT", "").toString()

        btn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}