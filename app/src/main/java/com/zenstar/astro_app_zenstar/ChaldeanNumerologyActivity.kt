package com.zenstar.astro_app_zenstar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.zenstar.astro_app_zenstar.databinding.ActivityChaldeanNumerologyBinding
import com.zenstar.astro_app_zenstar.models.User
import com.zenstar.astro_app_zenstar.utils.ChaldeanNumerologyCalculator

class ChaldeanNumerologyActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityChaldeanNumerologyBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChaldeanNumerologyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        loadUserDataAndNumerology()
    }
    
    private fun loadUserDataAndNumerology() {
        val uid = auth.currentUser?.uid ?: return
        
        firestore.collection("users").document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val user = document.toObject(User::class.java)
                    user?.let {
                        calculateAndDisplay(it.name)
                    }
                }
            }
    }
    
    private fun calculateAndDisplay(name: String) {
        binding.tvUserName.text = name
        
        val number = ChaldeanNumerologyCalculator.calculateNameNumber(name)
        val result = ChaldeanNumerologyCalculator.getNumerologyMeaning(number)
        
        binding.tvLifePathNumber.text = result.number.toString()
        binding.tvNumberMeaning.text = result.meaning
        binding.tvStrengths.text = result.strengths
        binding.tvChallenges.text = result.challenges
        binding.tvAdvice.text = result.lifePathAdvice
    }
}
