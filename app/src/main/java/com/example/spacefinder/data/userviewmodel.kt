package com.example.spacefinder.data


import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacefinder.models.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val databaseRef: DatabaseReference =
        FirebaseDatabase.getInstance().getReference("Users")

    /**
     * Save user details to Firebase Database
     */
    fun saveUser(context: Context, user: UserModel) {
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch(Dispatchers.IO) {
            databaseRef.child(uid).setValue(user).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "User saved successfully", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    /**
     * Fetch user details by UID
     */
    fun fetchUser(uid: String, callback: (UserModel?) -> Unit) {
        databaseRef.child(uid).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val user = snapshot.getValue(UserModel::class.java)
                callback(user)
            }

            override fun onCancelled(error: DatabaseError) {
                callback(null)
            }
        })
    }

    /**
     * Update specific user fields
     */
    fun updateUser(context: Context, uid: String, updates: Map<String, Any>) {
        viewModelScope.launch(Dispatchers.IO) {
            databaseRef.child(uid).updateChildren(updates).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Profile updated", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Update failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
