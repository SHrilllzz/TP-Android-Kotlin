package com.example.tp13

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var progressView: ProgressView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressView = findViewById(R.id.progressView)

        // Après une rotation, on retrouve la progression
        progressView.progression = savedInstanceState?.getInt("progression", 0) ?: 0

        // La limite de 100 est gérée dans ProgressView
        findViewById<Button>(R.id.btnAugmenter).setOnClickListener {
            progressView.progression += 10
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("progression", progressView.progression)
    }
}
