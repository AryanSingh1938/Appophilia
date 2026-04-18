package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.appophilia.databinding.ActivityHouseBinding
import kotlinx.coroutines.launch

class House : AppCompatActivity() {
    private lateinit var binding: ActivityHouseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHouseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val house = intent.getStringExtra("HOUSE") ?: "Gryffindor"
        binding.houseName.text = house.uppercase()
        binding.classmate.setOnClickListener {
            val intent = Intent(this, Classmate::class.java)
            intent.putExtra("HOUSE", house)
            startActivity(intent)
        }
        binding.staff.setOnClickListener {
            val intent = Intent(this, Staffs::class.java)
            startActivity(intent)
        }
        binding.spells.setOnClickListener {
            val intent = Intent(this, SpellLayout::class.java)
            startActivity(intent)
        }
    }


}