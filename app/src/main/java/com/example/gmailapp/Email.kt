package com.example.gmailapp

data class Email(
    val id: String,
    val senderName: String,
    val subject: String,
    val preview: String,
    val time: String,
    val avatarColor: Int,
    var isStarred: Boolean = false,
    val hasBookmark: Boolean = false
)
