package com.example.blueshare // <-- Check this line first!

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views dhoondh rahe hain
        val tvFileName = findViewById<TextView>(R.id.tvFileName)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnSelect = findViewById<Button>(R.id.btnSelect)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        var isFileReady = false

        // 1. Select Button
        btnSelect.setOnClickListener {
            tvFileName.text = "Project_Report.pdf"
            tvStatus.text = "File Ready to Send"
            isFileReady = true
            Toast.makeText(this, "File Selected", Toast.LENGTH_SHORT).show()
        }

        // 2. Send Button (Fake Animation)
        btnSend.setOnClickListener {
            if (isFileReady) {
                // UI Update
                progressBar.visibility = View.VISIBLE
                progressBar.progress = 0
                btnSend.isEnabled = false
                btnSelect.isEnabled = false

                val handler = Handler(Looper.getMainLooper())

                // 0 seconds: Start
                tvStatus.text = "Searching for devices..."

                // 1.5 seconds: Connected
                handler.postDelayed({
                    tvStatus.text = "Connected to: Redmi Note 10"
                    progressBar.progress = 30
                }, 1500)

                // 3 seconds: Sending
                handler.postDelayed({
                    tvStatus.text = "Sending Data... 60%"
                    progressBar.progress = 60
                }, 3000)

                // 5 seconds: Finish
                handler.postDelayed({
                    tvStatus.text = "Success! File Sent."
                    progressBar.progress = 100
                    btnSend.isEnabled = true
                    btnSelect.isEnabled = true
                    Toast.makeText(this, "Transfer Complete", Toast.LENGTH_LONG).show()
                }, 5000)

            } else {
                Toast.makeText(this, "Please Select a File First", Toast.LENGTH_SHORT).show()
            }
        }
    }
}