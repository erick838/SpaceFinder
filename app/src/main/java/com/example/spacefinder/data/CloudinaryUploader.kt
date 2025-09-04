package com.example.spacefinder.data



import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

object CloudinaryUploader {

    private const val CLOUD_NAME = "your_cloud_name"
    private const val UPLOAD_PRESET = "your_upload_preset"

    suspend fun uploadImage(fileUri: Uri, cacheDir: File): String? {
        return withContext(Dispatchers.IO) {
            try {
                val file = File(fileUri.path ?: return@withContext null)

                val requestBody = MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("file", file.name, file.asRequestBody("image/*".toMediaTypeOrNull()))
                    .addFormDataPart("upload_preset", UPLOAD_PRESET)
                    .build()

                val request = Request.Builder()
                    .url("https://api.cloudinary.com/v1_1/$CLOUD_NAME/image/upload")
                    .post(requestBody)
                    .build()

                val client = OkHttpClient()
                val response = client.newCall(request).execute()

                if (response.isSuccessful) {
                    val body = response.body?.string()
                    val urlRegex = """"secure_url"\s*:\s*"([^"]+)"""".toRegex()
                    return@withContext urlRegex.find(body ?: "")?.groupValues?.get(1)
                } else null
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }
}
