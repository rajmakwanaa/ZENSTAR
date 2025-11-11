package com.zenstar.astro_app_zenstar

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.zenstar.astro_app_zenstar.databinding.ActivityHomeBinding
import com.zenstar.astro_app_zenstar.models.User
import com.zenstar.astro_app_zenstar.utils.ZodiacCalculator

class HomeActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHomeBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private var currentUser: User? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        
        if (auth.currentUser == null) {
            navigateToSignIn()
            return
        }
        
        loadUserData()
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        
        binding.cardPersonalityTraits.setOnClickListener {
            startActivity(Intent(this, PersonalityTraitsActivity::class.java))
        }
        
        binding.cardPlanetaryAllies.setOnClickListener {
            startActivity(Intent(this, PlanetaryAlliesActivity::class.java))
        }
        
        binding.cardChaldeanNumerology.setOnClickListener {
            startActivity(Intent(this, ChaldeanNumerologyActivity::class.java))
        }
    }
    
    private fun loadUserData() {
        val uid = auth.currentUser?.uid ?: return
        
        firestore.collection("users").document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    currentUser = document.toObject(User::class.java)
                    updateUI()
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error loading user data", Toast.LENGTH_SHORT).show()
            }
    }
    
    private fun updateUI() {
        currentUser?.let { user ->
            binding.tvWelcome.text = "Welcome, ${user.name}!"
            binding.tvZodiacSign.text = user.zodiacSign
            binding.tvHoroscope.text = ZodiacCalculator.getTodayHoroscope(user.zodiacSign)
        }
    }
    
    private fun navigateToSignIn() {
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }
}
