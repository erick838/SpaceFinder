package com.example.spacefinder.models



data class Property(
    val id: String = "",              // unique ID (can be UUID or from backend)
    val title: String = "",           // property title (e.g. "2 Bedroom Apartment")
    val description: String = "",     // extra details
    val price: String = "",          // property price
    val category: String = "",        // studio, bedsitter, airbnb, etc.
    val location: String = "",        // e.g. "Nairobi, Kenya"
    val imageUrl: String = "",        // Cloudinary image URL
    val createdAt: Long = System.currentTimeMillis() // timestamp for sorting
)
