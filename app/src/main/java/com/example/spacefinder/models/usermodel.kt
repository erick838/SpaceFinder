package com.example.spacefinder.models


data class UserModel(
    val uid: String = "",            // Firebase user ID
    val name: String = "",           // Full name
    val email: String = "",          // Email
    val phone: String = "",          // Phone number
    val profileImageUrl: String = "",// Profile picture
    val role: String = "tenant"      // Could be "tenant" or "owner"
)
