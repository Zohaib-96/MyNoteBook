package com.example.mynotebook.Activities

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import android.widget.ProgressBar
import com.example.mynotebook.databinding.ActivitySplashScreenBinding

@SuppressLint("CustomSplashScreen")
class SplashScreen : AppCompatActivity() {

    private val binding by lazy {
        ActivitySplashScreenBinding.inflate(layoutInflater)
    }

    private lateinit var progressBar: ProgressBar
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        // For full screen, Hide the action Bar
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        startCounterAndProgressBar()

    }

    private fun startCounterAndProgressBar() {
        var progress = 0
        progressBar = binding.splashProgressBar
        val totalDuration = 3000
        val interval = 100
        val maxProgress = progressBar.max
        val progressIncrement = maxProgress / (totalDuration / interval)

        val runnable = object : Runnable {
            @SuppressLint("SetTextI18n")
            override fun run() {
                progress += progressIncrement
                if (progress > maxProgress) {
                    progress = maxProgress
                }
                progressBar.progress = progress
                binding.splashScreenCount.text = "$progress%"
                if (progress < maxProgress) {
                    handler.postDelayed(this, interval.toLong())
                } else {
                    startActivity(Intent(this@SplashScreen, MainActivity::class.java))
                    finish()
                }
            }
        }
        handler.post(runnable)
    }
}