package com.zenstar.astro_app_zenstar.utils

object PersonalityTraitsCalculator {
    
    data class PersonalityTrait(
        val title: String,
        val description: String,
        val percentage: Int
    )
    
    fun getPersonalityTraits(zodiacSign: String): List<PersonalityTrait> {
        return when (zodiacSign) {
            "Aries" -> listOf(
                PersonalityTrait("Leadership", "Natural born leaders with strong determination", 90),
                PersonalityTrait("Courage", "Brave and fearless in facing challenges", 85),
                PersonalityTrait("Enthusiasm", "Full of energy and passion", 88),
                PersonalityTrait("Confidence", "Self-assured and bold", 82),
                PersonalityTrait("Impulsiveness", "Quick to act, sometimes without thinking", 75)
            )
            "Taurus" -> listOf(
                PersonalityTrait("Reliability", "Dependable and trustworthy", 92),
                PersonalityTrait("Patience", "Calm and composed in difficult situations", 88),
                PersonalityTrait("Practicality", "Grounded and realistic approach", 85),
                PersonalityTrait("Determination", "Persistent and hardworking", 90),
                PersonalityTrait("Stubbornness", "Strong-willed, sometimes inflexible", 78)
            )
            "Gemini" -> listOf(
                PersonalityTrait("Adaptability", "Flexible and versatile", 90),
                PersonalityTrait("Communication", "Excellent at expressing ideas", 95),
                PersonalityTrait("Curiosity", "Always eager to learn new things", 88),
                PersonalityTrait("Wit", "Quick-minded and clever", 85),
                PersonalityTrait("Restlessness", "Easily bored, needs variety", 72)
            )
            "Cancer" -> listOf(
                PersonalityTrait("Empathy", "Deeply understanding and caring", 95),
                PersonalityTrait("Intuition", "Strong gut feelings and instincts", 90),
                PersonalityTrait("Loyalty", "Devoted to loved ones", 92),
                PersonalityTrait("Creativity", "Imaginative and artistic", 85),
                PersonalityTrait("Sensitivity", "Emotionally responsive", 88)
            )
            "Leo" -> listOf(
                PersonalityTrait("Confidence", "Self-assured and charismatic", 95),
                PersonalityTrait("Generosity", "Warm-hearted and giving", 88),
                PersonalityTrait("Creativity", "Artistic and expressive", 90),
                PersonalityTrait("Leadership", "Natural ability to inspire others", 92),
                PersonalityTrait("Pride", "Strong sense of self-worth", 80)
            )
            "Virgo" -> listOf(
                PersonalityTrait("Analytical", "Detail-oriented and logical", 95),
                PersonalityTrait("Practicality", "Sensible and efficient", 90),
                PersonalityTrait("Reliability", "Dependable and responsible", 92),
                PersonalityTrait("Perfectionism", "High standards and precision", 88),
                PersonalityTrait("Modesty", "Humble and down-to-earth", 85)
            )
            "Libra" -> listOf(
                PersonalityTrait("Diplomacy", "Skilled at finding balance", 95),
                PersonalityTrait("Fairness", "Strong sense of justice", 90),
                PersonalityTrait("Social", "Charming and sociable", 92),
                PersonalityTrait("Aesthetic", "Appreciation for beauty", 88),
                PersonalityTrait("Indecisiveness", "Difficulty making choices", 70)
            )
            "Scorpio" -> listOf(
                PersonalityTrait("Intensity", "Deep and passionate nature", 95),
                PersonalityTrait("Determination", "Unwavering focus", 92),
                PersonalityTrait("Intuition", "Strong psychic abilities", 90),
                PersonalityTrait("Loyalty", "Fiercely devoted", 88),
                PersonalityTrait("Mystery", "Enigmatic and private", 85)
            )
            "Sagittarius" -> listOf(
                PersonalityTrait("Optimism", "Positive and enthusiastic", 95),
                PersonalityTrait("Adventure", "Love for exploration", 92),
                PersonalityTrait("Honesty", "Direct and truthful", 88),
                PersonalityTrait("Independence", "Freedom-loving spirit", 90),
                PersonalityTrait("Philosophy", "Deep thinker", 85)
            )
            "Capricorn" -> listOf(
                PersonalityTrait("Ambition", "Goal-oriented and driven", 95),
                PersonalityTrait("Discipline", "Self-controlled and organized", 92),
                PersonalityTrait("Responsibility", "Reliable and mature", 90),
                PersonalityTrait("Patience", "Long-term perspective", 88),
                PersonalityTrait("Practicality", "Realistic approach", 85)
            )
            "Aquarius" -> listOf(
                PersonalityTrait("Innovation", "Original and inventive", 95),
                PersonalityTrait("Independence", "Free-spirited", 90),
                PersonalityTrait("Humanitarian", "Caring for humanity", 92),
                PersonalityTrait("Intelligence", "Analytical and logical", 88),
                PersonalityTrait("Uniqueness", "One-of-a-kind personality", 85)
            )
            "Pisces" -> listOf(
                PersonalityTrait("Compassion", "Deeply empathetic", 95),
                PersonalityTrait("Intuition", "Strong psychic sensitivity", 92),
                PersonalityTrait("Creativity", "Artistic and imaginative", 90),
                PersonalityTrait("Adaptability", "Go with the flow", 85),
                PersonalityTrait("Spirituality", "Connected to higher realms", 88)
            )
            else -> listOf(
                PersonalityTrait("Unique", "Your personality is special", 80),
                PersonalityTrait("Balanced", "Well-rounded character", 75),
                PersonalityTrait("Adaptable", "Flexible nature", 70)
            )
        }
    }
}
