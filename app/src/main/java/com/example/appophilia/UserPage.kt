package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appophilia.databinding.ActivityQuizBinding
import com.example.appophilia.databinding.ActivityUserPageBinding

class UserPage : AppCompatActivity() {
    private lateinit var binding: ActivityUserPageBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anim = AnimationUtils.loadAnimation(this,R.anim.floating)
        binding.title.startAnimation(anim)

        binding.magimg.startAnimation(anim)

        binding.personality.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }

            val name = binding.wizard.text.toString().trim()
            val age = binding.age.text.toString().trim()

            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "Fill the login info", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, Quiz::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}