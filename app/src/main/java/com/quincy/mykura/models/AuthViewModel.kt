package com.quincy.mykura.models

import android.R.attr.name
import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
//import com.google.firebase.firestore.auth.User
import com.quincy.mykura.data.User
import com.quincy.mykura.navigation.ROUTE_GET_STARTED
import com.quincy.mykura.navigation.ROUTE_LOGIN

class AuthViewModel(var navController: NavHostController, var context: Context) {

    val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    fun signup(name: String, email: String, password: String) {
        if (name.isBlank() ||  email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
                if (it.isSuccessful) {
                    val userdata =
                        User(name, email, password, mAuth.currentUser!!.uid)
                    val regRef = FirebaseDatabase.getInstance().getReference()
                        .child("Users/" + mAuth.currentUser!!.uid)
                    regRef.setValue(userdata).addOnCompleteListener {
                        if (it.isSuccessful) {
                            Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
                            navController.navigate(ROUTE_LOGIN)
                        } else {
                            Toast.makeText(
                                context,
                                "Registration Failed" + it.exception!!.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_GET_STARTED)
                } else {
                    Toast.makeText(context, "Login Failed: " + it.exception!!.message, Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}

@Preview
@Composable
private fun Signupprev() {
//    signup()
    AuthViewModel(NavHostController(LocalContext.current), LocalContext.current)
}


