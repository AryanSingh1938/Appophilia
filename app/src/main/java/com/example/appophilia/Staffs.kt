package com.example.appophilia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.appophilia.databinding.ActivityStaffsBinding
import kotlinx.coroutines.launch

class Staffs : AppCompatActivity() {
    private lateinit var binding: ActivityStaffsBinding
    private lateinit var adapter: CharacterAdapter
    private val staffs = mutableListOf<CharactersItem>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStaffsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        fetchStaff()
    }

    private fun setupRecyclerView() {
        adapter = CharacterAdapter(staffs) { character ->

            Toast.makeText(this, "Opening ${character.name}", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, StaffDetail::class.java)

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

    private fun fetchStaff() {
    lifecycleScope.launch {
        try {
            binding.progressBar.visibility = View.VISIBLE

            val response = RetrofitInstance.apiService.getStaff()
            staffs.clear()
            staffs.addAll(response)
            adapter.notifyDataSetChanged()

            binding.progressBar.visibility = View.GONE


        } catch (e: Exception){
            binding.progressBar.visibility = View.GONE
            Toast.makeText(this@Staffs, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
    }
}