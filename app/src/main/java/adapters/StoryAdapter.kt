package com.example.instaclone.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.instaclone.R
import com.example.instaclone.databinding.ItemStoryBinding
import com.example.instaclone.models.Story

class StoryAdapter(private val stories: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.VH>() {

    inner class VH(val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(s: Story) {
            binding.ivStory.setImageResource(s.drawableName)
            binding.tvStoryName.text = s.name
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemStoryBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(stories[position])
    }

    override fun getItemCount(): Int = stories.size
}