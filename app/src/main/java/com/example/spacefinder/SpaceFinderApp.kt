package com.example.spacefinder


import android.app.Application
import com.cloudinary.android.MediaManager

class SpaceFinderApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val config: HashMap<String, String> = HashMap()
        config["cloud_name"] = "your_cloud_name"
        config["api_key"] = "your_api_key"
        config["api_secret"] = "your_api_secret"
        MediaManager.init(this, config)
    }
}
