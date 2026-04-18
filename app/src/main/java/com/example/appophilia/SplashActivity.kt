package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appophilia.databinding.ActivitySplashBinding
import com.example.appophilia.databinding.ActivityUserPageBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val intent = Intent(this, UserPage::class.java)
        binding.journey.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }
            startActivity(intent)
        }
    }
}