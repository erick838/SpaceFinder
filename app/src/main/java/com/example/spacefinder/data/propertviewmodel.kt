package com.example.spacefinder.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.example.spacefinder.models.Property
import com.example.spacefinder.navigation.ROUTE_LISTPROPERTY
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class PropertyViewModel(
    private val navController: NavHostController,
    private val context: Context
) {
    private val databaseReference =
        FirebaseDatabase.getInstance().getReference("Properties")

    private val cloudinaryUrl =
        "https://api.cloudinary.com/v1_1/dgxswulwh/image/upload" // ✅ change to your Cloudinary cloud name
    private val uploadPreset = "qwertyspace" // ✅ ensure preset exists in Cloudinary

    private val _properties = mutableStateListOf<Property>()
    val properties: List<Property> = _properties

    // -------- Add Property --------
    fun uploadProperty(
        imageUri: Uri?,
        title: String,
        description: String,
        price: String,
        category: String,
        location: String
    ) {
        val ref = databaseReference.push()
        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) } ?: ""

                val propertyData = mapOf(
                    "id" to ref.key,
                    "title" to title,
                    "description" to description,
                    "price" to price,
                    "category" to category,
                    "location" to location,
                    "userId" to userId,
                    "imageUrl" to imageUrl
                )

                ref.setValue(propertyData).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Property saved successfully", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_LISTPROPERTY)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Upload failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // -------- Fetch Properties --------
    fun allProperties(
        property: MutableState<Property>,
        properties: SnapshotStateList<Property>
    ): SnapshotStateList<Property> {
        databaseReference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                properties.clear()
                for (snap in snapshot.children) {
                    val retrievedProperty = snap.getValue(Property::class.java)
                    if (retrievedProperty != null) {
                        property.value = retrievedProperty
                        properties.add(retrievedProperty)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Database error", Toast.LENGTH_SHORT).show()
            }
        })
        return properties
    }

    // -------- Delete Property --------
    fun deleteProperty(propertyId: String) {
        databaseReference.child(propertyId).removeValue()
            .addOnSuccessListener {
                Toast.makeText(context, "Property deleted", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to delete", Toast.LENGTH_SHORT).show()
            }
    }

    // -------- Update Property --------
    fun updateProperty(
        propertyId: String,
        title: String,
        description: String,
        price: String,
        category: String,
        location: String,
        imageUri: Uri?
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val newImageUrl = imageUri?.let { uploadToCloudinary(context, it) }
                val currentUser = FirebaseAuth.getInstance().currentUser
                val userId = currentUser?.uid ?: ""

                val updates = mutableMapOf<String, Any>(
                    "id" to propertyId,
                    "title" to title,
                    "description" to description,
                    "price" to price,
                    "category" to category,
                    "location" to location,
                    "userId" to userId
                )

                if (!newImageUrl.isNullOrEmpty()) {
                    updates["imageUrl"] = newImageUrl
                }

                databaseReference.child(propertyId).updateChildren(updates).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Property updated successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_LISTPROPERTY)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    // -------- Upload to Cloudinary --------
    private fun uploadToCloudinary(context: Context, uri: Uri): String {
        val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
        val fileBytes = inputStream?.readBytes() ?: throw Exception("Image read failed")

        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart(
                "file",
                "image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(), fileBytes)
            )
            .addFormDataPart("upload_preset", uploadPreset)
            .build()

        val request = Request.Builder().url(cloudinaryUrl).post(requestBody).build()
        val response = OkHttpClient().newCall(request).execute()

        if (!response.isSuccessful) throw Exception("Upload failed")

        val responseBody = response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?: "")?.groupValues?.get(1)

        return secureUrl ?: throw Exception("Failed to get image URL")
    }

    // Future expansion
    fun addProperty(newProperty: Property) {
        // not used yet
    }
}
