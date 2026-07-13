package com.batista.post

import android.content.Intent
import android.widget.Button
import android.util.Log
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        Log.d("CICLO", "onCreate")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnFeed = findViewById<Button>(R.id.btnFeed)

        btnFeed.setOnClickListener {

            val intent = Intent(this, FeedActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("CICLO", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("CICLO", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CICLO", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("CICLO", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CICLO", "onDestroy")
    }
}