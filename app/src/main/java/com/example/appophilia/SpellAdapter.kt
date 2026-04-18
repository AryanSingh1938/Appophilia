package com.example.appophilia

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appophilia.databinding.Card1CellBinding
import com.example.appophilia.databinding.CardCellBinding

class SpellAdapter(
    private val list: List<SpellsDataItem>,
    private val onClick: (SpellsDataItem) -> Unit
) : RecyclerView.Adapter<SpellViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SpellViewHolder {
        val binding = Card1CellBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SpellViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SpellViewHolder, position: Int) {
        holder.bindSpells(list[position], onClick)
    }

    override fun getItemCount(): Int = list.size
}