package com.zenstar.astro_app_zenstar

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.firestore.FirebaseFirestore
import com.zenstar.astro_app_zenstar.databinding.ActivitySignUpBinding
import com.zenstar.astro_app_zenstar.models.User
import com.zenstar.astro_app_zenstar.utils.ZodiacCalculator
import java.util.*

class SignUpActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySignUpBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private var selectedDate = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        binding.etBirthDate.setOnClickListener {
            showDatePicker()
        }
        
        binding.btnSignUp.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()
            
            if (validateInput(name, email, password, confirmPassword)) {
                createAccount(name, email, password)
            }
        }
        
        binding.tvLogin.setOnClickListener {
            finish()
        }
    }
    
    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        
        DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            selectedDate = String.format("%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear)
            binding.etBirthDate.setText(selectedDate)
        }, year, month, day).show()
    }
    
    private fun validateInput(name: String, email: String, password: String, confirmPassword: String): Boolean {
        if (name.isEmpty()) {
            binding.etName.error = "Name is required"
            return false
        }
        if (email.isEmpty()) {
            binding.etEmail.error = "Email is required"
            return false
        }
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select your birth date", Toast.LENGTH_SHORT).show()
            return false
        }
        if (password.isEmpty()) {
            binding.etPassword.error = "Password is required"
            return false
        }
        if (password.length < 6) {
            binding.etPassword.error = "Password must be at least 6 characters"
            return false
        }
        if (password != confirmPassword) {
            binding.etConfirmPassword.error = "Passwords do not match"
            return false
        }
        return true
    }
    
    private fun createAccount(name: String, email: String, password: String) {
        // Check network connectivity
        if (!isNetworkAvailable()) {
            Toast.makeText(this, "No internet connection. Please check your network settings.", Toast.LENGTH_LONG).show()
            return
        }
        
        binding.btnSignUp.isEnabled = false
        
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid ?: return@addOnSuccessListener
                val zodiacSign = ZodiacCalculator.getZodiacSign(selectedDate)
                
                val user = User(
                    uid = uid,
                    name = name,
                    email = email,
                    birthDate = selectedDate,
                    zodiacSign = zodiacSign
                )
                
                saveUserToFirestore(user)
            }
            .addOnFailureListener { exception ->
                binding.btnSignUp.isEnabled = true
                
                val errorMessage = when (exception) {
                    is FirebaseAuthException -> {
                        when (exception.errorCode) {
                            "ERROR_INVALID_EMAIL" -> "Invalid email address"
                            "ERROR_EMAIL_ALREADY_IN_USE" -> "This email is already registered"
                            "ERROR_WEAK_PASSWORD" -> "Password is too weak. Use at least 6 characters"
                            "ERROR_NETWORK_REQUEST_FAILED" -> "Network error. Please check your internet connection"
                            else -> exception.message ?: "Registration failed"
                        }
                    }
                    else -> exception.message ?: "An error occurred"
                }
                
                Log.e("SignUpActivity", "Sign up failed: ${exception.message}", exception)
                Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
            }
    }
    
    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
    
    private fun saveUserToFirestore(user: User) {
        firestore.collection("users").document(user.uid)
            .set(user)
            .addOnSuccessListener {
                Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show()
                navigateToHome()
            }
            .addOnFailureListener {
                binding.btnSignUp.isEnabled = true
                Toast.makeText(this, "Error saving user data: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
    
    private fun navigateToHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
