package com.example.githubpushhelper

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.Button

class MainActivity : AppCompatActivity() {
    private lateinit var buttonPush: Button
    private lateinit var buttonViewCommits: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buttonPush = findViewById(R.id.button_push)
        buttonViewCommits = findViewById(R.id.button_view_commits)

        buttonPush.setOnClickListener { 
            val intent = Intent(this, PushActivity::class.java)
            startActivity(intent)
        }

        buttonViewCommits.setOnClickListener { 
            // Logic to view commit history goes here (to be implemented)
        }
    }
}
