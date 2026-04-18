package com.example.appophilia

import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.appophilia.databinding.CardCellBinding

class ViewHolder(
    public val binding: CardCellBinding
) : RecyclerView.ViewHolder(binding.root)
{
    fun bindCharacter(characters: CharactersItem, onClick: (CharactersItem) -> Unit)
    {
        binding.name.text = characters.name ?: "Unknown"

        val imageUrl = characters.image

        if(!imageUrl.isNullOrEmpty()) {
            binding.cover.visibility = View.VISIBLE
            Glide.with(binding.root.context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_launcher_background)
                .into(binding.cover)
        } else {
            binding.cover.setImageResource(R.drawable.broom)
        }

        binding.root.setOnClickListener {
            onClick(characters)
        }
    }
}