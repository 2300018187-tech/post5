package com.example.instaclone

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.instaclone.databinding.ActivityAddEditPostBinding

class AddEditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditPostBinding
    private var selectedUri: String? = null
    private var pos = -1

    companion object {
        const val PICK_IMG = 2001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // if editing, prefill
        pos = intent.getIntExtra("pos", -1)
        intent.getStringExtra("imageUri")?.let {
            selectedUri = it
            // try load
            try { binding.ivPreview.setImageURI(Uri.parse(it)) } catch (_: Exception) {
                val resId = resources.getIdentifier(it, "drawable", packageName)
                if (resId != 0) binding.ivPreview.setImageResource(resId)
            }
        }
        binding.etCaption.setText(intent.getStringExtra("caption") ?: "")
        binding.etUsername.setText(intent.getStringExtra("username") ?: "")

        binding.btnPick.setOnClickListener {
            val i = Intent(Intent.ACTION_PICK)
            i.type = "image/*"
            startActivityForResult(i, PICK_IMG)
        }

        binding.btnSave.setOnClickListener {
            val result = Intent()
            result.putExtra("imageUri", selectedUri ?: "img1")
            result.putExtra("caption", binding.etCaption.text.toString())
            result.putExtra("username", binding.etUsername.text.toString().ifEmpty { "user" })
            if (pos >= 0) result.putExtra("pos", pos)
            setResult(Activity.RESULT_OK, result)
            finish()
        }

        binding.btnCancel.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != Activity.RESULT_OK || data == null) return
        if (requestCode == PICK_IMG) {
            val uri = data.data
            if (uri != null) {
                selectedUri = uri.toString()
                binding.ivPreview.setImageURI(uri)
            }
        }
    }
}