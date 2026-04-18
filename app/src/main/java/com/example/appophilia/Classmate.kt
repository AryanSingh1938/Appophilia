package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.appophilia.databinding.ActivityClassmateBinding
import kotlinx.coroutines.launch

class Classmate : AppCompatActivity() {

    private lateinit var binding: ActivityClassmateBinding
    private lateinit var adapter: CharacterAdapter
    private val characters = mutableListOf<CharactersItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClassmateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val house = intent.getStringExtra("HOUSE") ?: "gryffindor"

        setupRecyclerView()
        fetchCharactersByHouse(house.lowercase())
    }

    private fun setupRecyclerView() {

        adapter = CharacterAdapter(characters) { character ->

            Toast.makeText(this, "Opening ${character.name}", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, CharacterDetail::class.java)

            intent.putExtra("name", character.name)
            intent.putExtra("image", character.image)
            intent.putExtra("actor", character.actor)
            intent.putExtra("house", character.house)
            intent.putExtra("species", character.species)
            intent.putExtra("gender", character.gender)
            intent.putExtra("dob", character.dateOfBirth)
            intent.putExtra("ancestry", character.ancestry)
            intent.putExtra("eye", character.eyeColour)
            intent.putExtra("hair", character.hairColour)
            intent.putExtra("patronus", character.patronus)

            intent.putExtra("wandWood", character.wand?.wood)
            intent.putExtra("wandCore", character.wand?.core)
            intent.putExtra("wandLength", character.wand?.length?.toString())

            startActivity(intent)
        }

        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerView.adapter = adapter
    }

    private fun fetchCharactersByHouse(house: String) {
        lifecycleScope.launch {
            try {
                binding.progressBar.visibility = View.VISIBLE

                val result = RetrofitInstance.apiService.getCharacters(house)

                characters.clear()
                characters.addAll(result)

                adapter.notifyDataSetChanged()

                binding.progressBar.visibility = View.GONE

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@Classmate, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}