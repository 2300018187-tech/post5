package com.example.instaclone.models

import android.net.Uri

data class Post(
    var id: Long,
    var username: String,
    var imageUri: String, // for simplicity store uri string or drawable name
    var caption: String
)