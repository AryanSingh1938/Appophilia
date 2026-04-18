package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appophilia.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.gryffindorBtn.setOnClickListener {
            navigateToQuiz()
        }
        binding.slytherinBtn.setOnClickListener {
            navigateToQuiz()
        }
        binding.ravenclawBtn.setOnClickListener {
            navigateToQuiz()
        }
        binding.hufflepuffBtn.setOnClickListener {
            navigateToQuiz()
        }
    }

    private fun navigateToQuiz() {
        val intent = Intent(this, Quiz::class.java)
        startActivity(intent)
    }
}
