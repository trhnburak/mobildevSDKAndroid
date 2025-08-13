package com.example.mobildesdk

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mobildevsdk.MobildevSDKClient

class AppActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_app)

        val button = findViewById<Button>(R.id.exampleButton)
        button.setOnClickListener {
            MobildevSDKClient.trackClick("exampleButton")
        }
    }
}