package com.zenstar.astro_app_zenstar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.zenstar.astro_app_zenstar.databinding.ActivityPlanetaryAlliesBinding
import com.zenstar.astro_app_zenstar.models.User
import com.zenstar.astro_app_zenstar.utils.PlanetaryAlliesCalculator

class PlanetaryAlliesActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPlanetaryAlliesBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlanetaryAlliesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        loadUserDataAndPlanets()
    }
    
    private fun loadUserDataAndPlanets() {
        val uid = auth.currentUser?.uid ?: return
        
        firestore.collection("users").document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val user = document.toObject(User::class.java)
                    user?.let {
                        displayPlanets(it.zodiacSign)
                    }
                }
            }
    }
    
    private fun displayPlanets(zodiacSign: String) {
        binding.tvZodiacSign.text = zodiacSign
        val planets = PlanetaryAlliesCalculator.getPlanetaryAllies(zodiacSign)
        
        if (planets.isNotEmpty()) {
            binding.tvPlanet1Name.text = planets[0].name
            binding.tvPlanet1Influence.text = planets[0].influence
            binding.tvPlanet1Strength.text = "Strength: ${planets[0].strength}"
            binding.tvPlanet1Advice.text = planets[0].advice
        }
        
        if (planets.size > 1) {
            binding.tvPlanet2Name.text = planets[1].name
            binding.tvPlanet2Influence.text = planets[1].influence
            binding.tvPlanet2Strength.text = "Strength: ${planets[1].strength}"
            binding.tvPlanet2Advice.text = planets[1].advice
        }
        
        if (planets.size > 2) {
            binding.tvPlanet3Name.text = planets[2].name
            binding.tvPlanet3Influence.text = planets[2].influence
            binding.tvPlanet3Strength.text = "Strength: ${planets[2].strength}"
            binding.tvPlanet3Advice.text = planets[2].advice
        }
    }
}
