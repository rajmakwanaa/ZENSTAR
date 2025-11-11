package com.zenstar.astro_app_zenstar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.zenstar.astro_app_zenstar.databinding.ActivityPersonalityTraitsBinding
import com.zenstar.astro_app_zenstar.models.User
import com.zenstar.astro_app_zenstar.utils.PersonalityTraitsCalculator

class PersonalityTraitsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPersonalityTraitsBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPersonalityTraitsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        loadUserDataAndTraits()
    }
    
    private fun loadUserDataAndTraits() {
        val uid = auth.currentUser?.uid ?: return
        
        firestore.collection("users").document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val user = document.toObject(User::class.java)
                    user?.let {
                        displayTraits(it.zodiacSign)
                    }
                }
            }
    }
    
    private fun displayTraits(zodiacSign: String) {
        binding.tvZodiacSign.text = zodiacSign
        val traits = PersonalityTraitsCalculator.getPersonalityTraits(zodiacSign)
        
        if (traits.isNotEmpty()) {
            binding.tvTrait1Title.text = traits[0].title
            binding.tvTrait1Desc.text = traits[0].description
            binding.progressTrait1.progress = traits[0].percentage
            binding.tvTrait1Percentage.text = "${traits[0].percentage}%"
        }
        
        if (traits.size > 1) {
            binding.tvTrait2Title.text = traits[1].title
            binding.tvTrait2Desc.text = traits[1].description
            binding.progressTrait2.progress = traits[1].percentage
            binding.tvTrait2Percentage.text = "${traits[1].percentage}%"
        }
        
        if (traits.size > 2) {
            binding.tvTrait3Title.text = traits[2].title
            binding.tvTrait3Desc.text = traits[2].description
            binding.progressTrait3.progress = traits[2].percentage
            binding.tvTrait3Percentage.text = "${traits[2].percentage}%"
        }
        
        if (traits.size > 3) {
            binding.tvTrait4Title.text = traits[3].title
            binding.tvTrait4Desc.text = traits[3].description
            binding.progressTrait4.progress = traits[3].percentage
            binding.tvTrait4Percentage.text = "${traits[3].percentage}%"
        }
        
        if (traits.size > 4) {
            binding.tvTrait5Title.text = traits[4].title
            binding.tvTrait5Desc.text = traits[4].description
            binding.progressTrait5.progress = traits[4].percentage
            binding.tvTrait5Percentage.text = "${traits[4].percentage}%"
        }
    }
}
