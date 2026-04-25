package com.example.konkovaa_02_02

import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val setting = getSharedPreferences("PREF", MODE_PRIVATE)
        val keyLogin = "LOGIN"
        val keyPassword = "PASS"


        val btn = findViewById<Button>(R.id.btn)
        val login = findViewById<EditText>(R.id.et_login)
        val password = findViewById<EditText>(R.id.et_password)

        btn.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            val editor = setting.edit()

            val loginSp = setting.getString(keyLogin, "");
            val PasswordSp = setting.getString(keyPassword, "");

            if(loginSp.toString().isEmpty()) {
                editor.putString(keyLogin, login.toString())
                editor.putString(keyPassword, password.toString())
                editor.apply()

                startActivity(intent)
            }
            else {
                if(loginSp.toString() == login.toString()
                    && PasswordSp.toString() == password.toString()) {
                    startActivity(intent)
                }
            }
        }
    }
}