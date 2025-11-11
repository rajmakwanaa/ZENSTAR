package com.zenstar.astro_app_zenstar.utils

import java.text.SimpleDateFormat
import java.util.*

object ZodiacCalculator {
    
    fun getZodiacSign(birthDate: String): String {
        return try {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val date = sdf.parse(birthDate) ?: return "Unknown"
            val calendar = Calendar.getInstance()
            calendar.time = date
            
            val day = calendar.get(Calendar.DAY_OF_MONTH)
            val month = calendar.get(Calendar.MONTH) + 1
            
            when {
                (month == 3 && day >= 21) || (month == 4 && day <= 19) -> "Aries"
                (month == 4 && day >= 20) || (month == 5 && day <= 20) -> "Taurus"
                (month == 5 && day >= 21) || (month == 6 && day <= 20) -> "Gemini"
                (month == 6 && day >= 21) || (month == 7 && day <= 22) -> "Cancer"
                (month == 7 && day >= 23) || (month == 8 && day <= 22) -> "Leo"
                (month == 8 && day >= 23) || (month == 9 && day <= 22) -> "Virgo"
                (month == 9 && day >= 23) || (month == 10 && day <= 22) -> "Libra"
                (month == 10 && day >= 23) || (month == 11 && day <= 21) -> "Scorpio"
                (month == 11 && day >= 22) || (month == 12 && day <= 21) -> "Sagittarius"
                (month == 12 && day >= 22) || (month == 1 && day <= 19) -> "Capricorn"
                (month == 1 && day >= 20) || (month == 2 && day <= 18) -> "Aquarius"
                (month == 2 && day >= 19) || (month == 3 && day <= 20) -> "Pisces"
                else -> "Unknown"
            }
        } catch (e: Exception) {
            "Unknown"
        }
    }
    
    fun getTodayHoroscope(zodiacSign: String): String {
        val horoscopes = mapOf(
            "Aries" to "Today brings new opportunities. Stay focused and trust your instincts.",
            "Taurus" to "Financial matters look promising. A good day for important decisions.",
            "Gemini" to "Communication is key today. Express yourself clearly and listen carefully.",
            "Cancer" to "Family and home take priority. Nurture your relationships.",
            "Leo" to "Your creativity shines bright. Share your talents with the world.",
            "Virgo" to "Attention to detail pays off. Stay organized and methodical.",
            "Libra" to "Balance is essential. Find harmony in all aspects of your life.",
            "Scorpio" to "Deep insights emerge. Trust your intuition and inner wisdom.",
            "Sagittarius" to "Adventure calls. Embrace new experiences with enthusiasm.",
            "Capricorn" to "Hard work brings rewards. Stay committed to your goals.",
            "Aquarius" to "Innovation and originality set you apart. Think outside the box.",
            "Pisces" to "Your empathy and compassion make a difference. Help others today."
        )
        return horoscopes[zodiacSign] ?: "Stay positive and embrace the day ahead."
    }
}
