package com.example.appophilia

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.appophilia.databinding.ActivityCharacterDetailBinding

class CharacterDetail : AppCompatActivity() {
    private lateinit var binding: ActivityCharacterDetailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCharacterDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name")
        val image = intent.getStringExtra("image")
        val actor = intent.getStringExtra("actor")
        val house = intent.getStringExtra("house")
        val species = intent.getStringExtra("species")
        val gender = intent.getStringExtra("gender")
        val dob = intent.getStringExtra("dob")
        val ancestry = intent.getStringExtra("ancestry")
        val eye = intent.getStringExtra("eye")
        val hair = intent.getStringExtra("hair")
        val patronus = intent.getStringExtra("patronus")

        val wandWood = intent.getStringExtra("wandWood")
        val wandCore = intent.getStringExtra("wandCore")
        val wandLength = intent.getStringExtra("wandLength")

        binding.name.text = name ?: "Unknown"

        if (!image.isNullOrBlank()) {
            Glide.with(this)
                .load(image)
                .placeholder(R.drawable.broom)
                .error(R.drawable.broom)
                .into(binding.cover)
        } else {
            binding.cover.setImageResource(R.drawable.broom)
        }
        fun setText(view: View, label: String, value: String?) {
            val textView = view as TextView
            val safeValue = if (value.isNullOrBlank()) "Unknown" else value
            textView.text = "$label: $safeValue"
        }

        setText(binding.house, "House", house)
        setText(binding.species, "Species", species)
        setText(binding.gender, "Gender", gender)
        setText(binding.dob, "DOB", dob)
        setText(binding.ancestry, "Ancestry", ancestry)
        setText(binding.eye, "Eye Colour", eye)
        setText(binding.hair, "Hair Colour", hair)
        setText(binding.patronus, "Patronus", patronus)
        setText(binding.actor, "Actor", actor)
        setText(binding.wandWood, "Wood", wandWood)
        setText(binding.wandCore, "Core", wandCore)
        setText(binding.wandLength, "Length", wandLength)

    }
}