package com.example.tp12

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<MaterialButton>(R.id.btnModifier).setOnClickListener {
            Toast.makeText(this, R.string.message_modification, Toast.LENGTH_SHORT).show()
        }
    }
}
