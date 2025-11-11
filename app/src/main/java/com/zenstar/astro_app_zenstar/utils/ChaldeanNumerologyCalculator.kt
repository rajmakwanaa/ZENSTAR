package com.zenstar.astro_app_zenstar.utils

object ChaldeanNumerologyCalculator {
    
    data class NumerologyResult(
        val number: Int,
        val meaning: String,
        val strengths: String,
        val challenges: String,
        val lifePathAdvice: String
    )
    
    private val chaldeanValues = mapOf(
        'A' to 1, 'I' to 1, 'J' to 1, 'Q' to 1, 'Y' to 1,
        'B' to 2, 'K' to 2, 'R' to 2,
        'C' to 3, 'G' to 3, 'L' to 3, 'S' to 3,
        'D' to 4, 'M' to 4, 'T' to 4,
        'E' to 5, 'H' to 5, 'N' to 5, 'X' to 5,
        'U' to 6, 'V' to 6, 'W' to 6,
        'O' to 7, 'Z' to 7,
        'F' to 8, 'P' to 8
    )
    
    fun calculateNameNumber(name: String): Int {
        val cleanName = name.uppercase().replace(" ", "")
        var sum = 0
        
        for (char in cleanName) {
            sum += chaldeanValues[char] ?: 0
        }
        
        // Reduce to single digit (except master numbers 11, 22, 33)
        while (sum > 9 && sum != 11 && sum != 22 && sum != 33) {
            sum = sum.toString().map { it.toString().toInt() }.sum()
        }
        
        return sum
    }
    
    fun getNumerologyMeaning(number: Int): NumerologyResult {
        return when (number) {
            1 -> NumerologyResult(
                1,
                "The Leader - Independent & Ambitious",
                "Leadership, innovation, courage, independence, determination",
                "Can be domineering, impatient, or self-centered",
                "Embrace your leadership qualities while staying humble. Take initiative but listen to others."
            )
            2 -> NumerologyResult(
                2,
                "The Peacemaker - Diplomatic & Sensitive",
                "Cooperation, diplomacy, patience, intuition, harmony",
                "May be overly sensitive, indecisive, or dependent",
                "Use your diplomatic skills to create harmony. Trust your intuition and find balance."
            )
            3 -> NumerologyResult(
                3,
                "The Creative - Expressive & Joyful",
                "Creativity, communication, optimism, social skills, artistic talent",
                "Can be scattered, superficial, or overly talkative",
                "Express your creativity freely. Share your joy with others while staying focused."
            )
            4 -> NumerologyResult(
                4,
                "The Builder - Practical & Stable",
                "Organization, discipline, reliability, hard work, stability",
                "May be rigid, stubborn, or overly serious",
                "Build solid foundations through discipline. Balance work with flexibility."
            )
            5 -> NumerologyResult(
                5,
                "The Freedom Seeker - Adventurous & Dynamic",
                "Freedom, adaptability, adventure, versatility, curiosity",
                "Can be restless, impulsive, or irresponsible",
                "Embrace change and adventure while maintaining some stability. Learn from experiences."
            )
            6 -> NumerologyResult(
                6,
                "The Nurturer - Caring & Responsible",
                "Compassion, responsibility, service, harmony, family-oriented",
                "May be overly protective, anxious, or self-sacrificing",
                "Care for others while caring for yourself. Create harmony in relationships."
            )
            7 -> NumerologyResult(
                7,
                "The Seeker - Spiritual & Analytical",
                "Wisdom, spirituality, analysis, intuition, introspection",
                "Can be isolated, skeptical, or overly analytical",
                "Seek spiritual truth and inner wisdom. Balance solitude with connection."
            )
            8 -> NumerologyResult(
                8,
                "The Powerhouse - Ambitious & Successful",
                "Power, success, material abundance, authority, achievement",
                "May be materialistic, controlling, or workaholic",
                "Achieve success with integrity. Use power wisely and share abundance."
            )
            9 -> NumerologyResult(
                9,
                "The Humanitarian - Compassionate & Wise",
                "Compassion, wisdom, idealism, universal love, completion",
                "Can be emotionally distant, impractical, or martyred",
                "Serve humanity with compassion. Let go of the past and embrace transformation."
            )
            11 -> NumerologyResult(
                11,
                "Master Number - The Illuminator",
                "Intuition, inspiration, spiritual insight, idealism, enlightenment",
                "High sensitivity, nervous energy, impractical dreams",
                "Use your spiritual gifts to inspire others. Ground your visions in reality."
            )
            22 -> NumerologyResult(
                22,
                "Master Number - The Master Builder",
                "Manifestation, practical idealism, large-scale achievement, vision",
                "Overwhelming responsibility, high expectations, stress",
                "Build your grand visions into reality. Balance ambition with self-care."
            )
            33 -> NumerologyResult(
                33,
                "Master Number - The Master Teacher",
                "Unconditional love, healing, teaching, spiritual service, compassion",
                "Self-sacrifice, emotional burden, high standards",
                "Teach and heal with love. Remember to nurture yourself while serving others."
            )
            else -> NumerologyResult(
                number,
                "Unique Path",
                "Your path is unique and special",
                "Every number has its lessons",
                "Embrace your unique journey and learn from every experience."
            )
        }
    }
}
