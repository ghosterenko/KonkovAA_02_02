package com.example.konkovaa_02_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val setting = getSharedPreferences("PREF", MODE_PRIVATE)
        val inputKey = "INPUT"
        val outputKey = "OUTPUT"

        var arr = arrayListOf<String>("Байт", "Килобайт")

        val btn = findViewById<Button>(R.id.btnS)

        val sp1 = findViewById<Spinner>(R.id.sp1)
        val sp2 = findViewById<Spinner>(R.id.sp2)

        btn.setOnClickListener {
            setting.edit().putString(inputKey, "1").apply()
            setting.edit().putString(outputKey, "2").apply()
            val intent = Intent(this, FierdActivity::class.java)
            startActivity(intent)
        }



    }
}