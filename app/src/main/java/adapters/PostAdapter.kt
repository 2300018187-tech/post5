package com.example.instaclone.adapters

import android.app.Activity
import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.example.instaclone.databinding.ItemPostBinding
import com.example.instaclone.models.Post

class PostAdapter(
    private val context: Context,
    private val posts: MutableList<Post>,
    private val listener: PostActionListener
) : RecyclerView.Adapter<PostAdapter.VH>() {

    interface PostActionListener {
        fun onEdit(post: Post, position: Int)
        fun onDelete(post: Post, position: Int)
    }

    inner class VH(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(p: Post) {
            binding.tvUsername.text = p.username
            binding.tvCaption.text = p.caption
            // Try treat imageUri as resource name or content uri
            try {
                val uri = Uri.parse(p.imageUri)
                binding.ivPhoto.setImageURI(uri)
            } catch (e: Exception) {
                // fallback: if it's a resource name like "img1", try to load drawable by name
                val resId = context.resources.getIdentifier(p.imageUri, "drawable", context.packageName)
                if (resId != 0) binding.ivPhoto.setImageResource(resId)
            }

            binding.btnMore.setOnClickListener { v ->
                val popup = PopupMenu(context, v)
                popup.menu.add("Edit")
                popup.menu.add("Hapus")
                popup.setOnMenuItemClickListener { item: MenuItem ->
                    if (item.title == "Edit") {
                        listener.onEdit(p, adapterPosition)
                    } else {
                        listener.onDelete(p, adapterPosition)
                    }
                    true
                }
                popup.show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(posts[position])
    }

    override fun getItemCount(): Int = posts.size
}