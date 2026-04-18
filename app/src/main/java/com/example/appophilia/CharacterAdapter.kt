package com.example.appophilia

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appophilia.databinding.CardCellBinding

class CharacterAdapter(
    private val list: List<CharactersItem>,
    private val onClick: (CharactersItem) -> Unit
) : RecyclerView.Adapter<ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = CardCellBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.bindCharacter(list[position], onClick)
        holder.binding.cardRoot.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount(): Int = list.size

}