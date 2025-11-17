package com.example.instaclone

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.instaclone.adapters.PostAdapter
import com.example.instaclone.adapters.StoryAdapter
import com.example.instaclone.databinding.ActivityMainBinding
import com.example.instaclone.models.Post
import com.example.instaclone.models.Story

class MainActivity : AppCompatActivity(), PostAdapter.PostActionListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter

    private val posts = mutableListOf<Post>()
    private val stories = mutableListOf<Story>()

    private var idCounter = 1L

    companion object {
        const val REQ_ADD = 1001
        const val EXTRA_POST = "extra_post"
        const val REQ_EDIT = 1002
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStories()
        setupPosts()
        binding.fabAdd.setOnClickListener {
            // open add activity
            val i = Intent(this, AddEditPostActivity::class.java)
            startActivityForResult(i, REQ_ADD)
        }
    }

    private fun setupStories() {
        stories.add(Story(1, "intan_dwi", R.drawable.img1))
        stories.add(Story(2, "minda_04", R.drawable.img1))
        stories.add(Story(3, "rubi_community", R.drawable.img1))
        storyAdapter = StoryAdapter(stories)
        binding.rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter
    }

    private fun setupPosts() {
        // initial posts (image names)
        posts.add(Post(idCounter++, "intan_dwi", "img2", "Liburan ke pantai 🌊"))
        posts.add(Post(idCounter++, "minda_04", "img3", "Hari yang menyenangkan! ☀️"))
        postAdapter = PostAdapter(this, posts, this)
        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = postAdapter
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != Activity.RESULT_OK || data == null) return

        when (requestCode) {
            REQ_ADD -> {
                val uriStr = data.getStringExtra("imageUri") ?: return
                val caption = data.getStringExtra("caption") ?: ""
                val username = data.getStringExtra("username") ?: "user"
                posts.add(0, Post(idCounter++, username, uriStr, caption))
                postAdapter.notifyItemInserted(0)
                binding.rvPosts.scrollToPosition(0)
            }
            REQ_EDIT -> {
                val pos = data.getIntExtra("pos", -1)
                if (pos >= 0) {
                    val uriStr = data.getStringExtra("imageUri") ?: posts[pos].imageUri
                    val caption = data.getStringExtra("caption") ?: posts[pos].caption
                    val username = data.getStringExtra("username") ?: posts[pos].username
                    posts[pos].imageUri = uriStr
                    posts[pos].caption = caption
                    posts[pos].username = username
                    postAdapter.notifyItemChanged(pos)
                }
            }
        }
    }

    // PostActionListener
    override fun onEdit(post: Post, position: Int) {
        val i = Intent(this, AddEditPostActivity::class.java)
        i.putExtra("pos", position)
        i.putExtra("imageUri", post.imageUri)
        i.putExtra("caption", post.caption)
        i.putExtra("username", post.username)
        startActivityForResult(i, REQ_EDIT)
    }

    override fun onDelete(post: Post, position: Int) {
        posts.removeAt(position)
        postAdapter.notifyItemRemoved(position)
    }
}