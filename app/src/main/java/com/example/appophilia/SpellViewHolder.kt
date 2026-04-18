package com.example.appophilia

import androidx.recyclerview.widget.RecyclerView
import com.example.appophilia.databinding.Card1CellBinding
import com.example.appophilia.databinding.CardCellBinding

class SpellViewHolder(
    private val binding: Card1CellBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bindSpells(spell: SpellsDataItem, onClick: (SpellsDataItem) -> Unit)
    {
        binding.name.text = spell.name ?: "Unknown"
        binding.description.text = spell.description ?: "No description"

        binding.root.setOnClickListener {
            onClick(spell)
        }
    }

}