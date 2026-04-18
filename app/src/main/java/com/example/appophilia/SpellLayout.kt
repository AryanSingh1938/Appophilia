package com.example.appophilia

import android.content.Intent
import android.os.Binder
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appophilia.databinding.ActivitySpellLayoutBinding
import kotlinx.coroutines.launch

class SpellLayout : AppCompatActivity() {
    private lateinit var binding: ActivitySpellLayoutBinding
    private lateinit var adapter: SpellAdapter
    private val spells = mutableListOf<SpellsDataItem>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpellLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter = SpellAdapter(spells) { spell ->
            Toast.makeText(this, spell.name, Toast.LENGTH_SHORT).show()
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        fetchSpells()
    }


    private fun fetchSpells() {
        lifecycleScope.launch {
            try {
                binding.progressBar.visibility = View.VISIBLE

                val result = RetrofitInstance.apiService.getSpells()

                spells.clear()
                spells.addAll(result)

                adapter.notifyDataSetChanged()

                binding.progressBar.visibility = View.GONE

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@SpellLayout, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}