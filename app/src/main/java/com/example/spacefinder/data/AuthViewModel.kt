package com.example.spacefinder.data

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import com.example.spacefinder.navigation.ROUTE_HOME
import com.example.spacefinder.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.getValue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// 🔹 Authentication state
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val userId: String) : AuthState()
    data class Error(val message: String) : AuthState()
    object LoggedOut : AuthState()
}

class AuthViewModel(
    private val navController: NavHostController,
    private val context: Context
) : ViewModel() {

    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().reference

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    // 🔹 Store user details
    private val _userName = MutableStateFlow("")
    val userName: StateFlow<String> = _userName

    private val _userEmail = MutableStateFlow("")
    val userEmail: StateFlow<String> = _userEmail

    // 🔹 Register user
    fun signUp(fullName: String, email: String, password: String, confirmPass: String) {
        if (email.isBlank() || password.isBlank() || confirmPass.isBlank()) {
            _authState.value = AuthState.Error("Email and password cannot be blank")
            return
        }
        if (password != confirmPass) {
            _authState.value = AuthState.Error("Passwords do not match")
            return
        }

        _authState.value = AuthState.Loading

        mAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = mAuth.currentUser!!.uid
                    val userData = mapOf(
                        "fullName" to fullName,
                        "email" to email,
                        "uid" to uid
                    )

                    database.child("Users").child(uid).setValue(userData)
                        .addOnCompleteListener { dbTask ->
                            if (dbTask.isSuccessful) {
                                // ✅ Save user info
                                _userName.value = fullName
                                _userEmail.value = email

                                _authState.value = AuthState.Success(uid)

                                Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT).show()
                                navController.navigate(ROUTE_HOME) {
                                    popUpTo(0)
                                }
                            } else {
                                _authState.value = AuthState.Error(
                                    dbTask.exception?.message ?: "Database error"
                                )
                            }
                        }
                } else {
                    _authState.value = AuthState.Error(task.exception?.message ?: "Sign up failed")
                }
            }
    }

    // 🔹 Login user
    fun login(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            _authState.value = AuthState.Error("Email and password cannot be blank")
            return
        }

        _authState.value = AuthState.Loading

        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener {
            if (it.isSuccessful) {
                val uid = mAuth.currentUser!!.uid
                _authState.value = AuthState.Success(uid)

                // ✅ Fetch user details from DB
                database.child("Users").child(uid).get().addOnSuccessListener { snapshot ->
                    val fullName = snapshot.child("fullName").getValue<String>() ?: ""
                    val emailDb = snapshot.child("email").getValue<String>() ?: email

                    _userName.value = fullName
                    _userEmail.value = emailDb
                }

                Toast.makeText(context, "Successfully logged in!", Toast.LENGTH_SHORT).show()
                navController.navigate(ROUTE_HOME) {
                    popUpTo(0)
                }
            } else {
                _authState.value = AuthState.Error(it.exception?.message ?: "Error logging in")
                Toast.makeText(context, "Error logging in", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 🔹 Logout user
    fun logout() {
        mAuth.signOut()
        _authState.value = AuthState.LoggedOut
        _userName.value = ""
        _userEmail.value = ""

        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0)
        }
    }

    // 🔹 Check if already logged in
    fun checkIfLoggedIn() {
        val user = mAuth.currentUser
        if (user != null) {
            val uid = user.uid
            _authState.value = AuthState.Success(uid)

            // ✅ Load user data
            database.child("Users").child(uid).get().addOnSuccessListener { snapshot ->
                val fullName = snapshot.child("fullName").getValue<String>() ?: ""
                val emailDb = snapshot.child("email").getValue<String>() ?: user.email ?: ""

                _userName.value = fullName
                _userEmail.value = emailDb
            }

            navController.navigate(ROUTE_HOME) {
                popUpTo(0)
            }
        } else {
            _authState.value = AuthState.LoggedOut
        }
    }

    // 🔹 Reset state
    fun resetState() {
        _authState.value = AuthState.Idle
    }
}
