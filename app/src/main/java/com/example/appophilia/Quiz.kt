package com.example.appophilia

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appophilia.databinding.ActivityQuizBinding

class Quiz : AppCompatActivity() {
    private lateinit var binding: ActivityQuizBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.op1.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }
            assignHouse("Gryffindor")
        }
        binding.op2.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }
            assignHouse("Ravenclaw")
        }
        binding.op3.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }
            assignHouse("Slytherin")
        }
        binding.op4.setOnClickListener {
            it.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).duration = 100
            }
            assignHouse("Hufflepuff")
        }
    }

    private fun assignHouse(house: String) {
        val intent = Intent(this, House::class.java)
        intent.putExtra("HOUSE", house)
        startActivity(intent)
    }

}