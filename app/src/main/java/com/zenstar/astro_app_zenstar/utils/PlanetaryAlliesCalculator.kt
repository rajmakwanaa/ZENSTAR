package com.zenstar.astro_app_zenstar.utils

object PlanetaryAlliesCalculator {
    
    data class Planet(
        val name: String,
        val influence: String,
        val strength: String,
        val advice: String
    )
    
    fun getPlanetaryAllies(zodiacSign: String): List<Planet> {
        return when (zodiacSign) {
            "Aries" -> listOf(
                Planet("Mars", "Ruling Planet - Energy & Action", "Very Strong", "Channel your energy into productive activities"),
                Planet("Sun", "Friendly - Vitality & Leadership", "Strong", "Embrace leadership opportunities"),
                Planet("Jupiter", "Beneficial - Growth & Wisdom", "Moderate", "Seek knowledge and expand horizons")
            )
            "Taurus" -> listOf(
                Planet("Venus", "Ruling Planet - Love & Beauty", "Very Strong", "Appreciate beauty and cultivate relationships"),
                Planet("Moon", "Friendly - Emotions & Comfort", "Strong", "Trust your feelings and create stability"),
                Planet("Saturn", "Beneficial - Structure & Discipline", "Moderate", "Build solid foundations")
            )
            "Gemini" -> listOf(
                Planet("Mercury", "Ruling Planet - Communication", "Very Strong", "Express yourself clearly and learn constantly"),
                Planet("Venus", "Friendly - Harmony & Connection", "Strong", "Build meaningful relationships"),
                Planet("Saturn", "Beneficial - Focus & Discipline", "Moderate", "Stay focused on your goals")
            )
            "Cancer" -> listOf(
                Planet("Moon", "Ruling Planet - Emotions & Intuition", "Very Strong", "Trust your intuition and nurture others"),
                Planet("Jupiter", "Friendly - Growth & Protection", "Strong", "Expand your emotional wisdom"),
                Planet("Mars", "Beneficial - Courage & Action", "Moderate", "Take bold steps when needed")
            )
            "Leo" -> listOf(
                Planet("Sun", "Ruling Planet - Self & Vitality", "Very Strong", "Shine your light and lead with confidence"),
                Planet("Mars", "Friendly - Energy & Courage", "Strong", "Take bold actions"),
                Planet("Jupiter", "Beneficial - Expansion & Joy", "Moderate", "Embrace opportunities for growth")
            )
            "Virgo" -> listOf(
                Planet("Mercury", "Ruling Planet - Analysis & Detail", "Very Strong", "Use your analytical skills wisely"),
                Planet("Venus", "Friendly - Refinement & Service", "Strong", "Serve others with grace"),
                Planet("Saturn", "Beneficial - Discipline & Order", "Moderate", "Maintain structure and organization")
            )
            "Libra" -> listOf(
                Planet("Venus", "Ruling Planet - Love & Balance", "Very Strong", "Seek harmony in all relationships"),
                Planet("Mercury", "Friendly - Communication & Diplomacy", "Strong", "Use words to create peace"),
                Planet("Saturn", "Beneficial - Justice & Fairness", "Moderate", "Stand for what is right")
            )
            "Scorpio" -> listOf(
                Planet("Mars", "Co-Ruling Planet - Power & Passion", "Very Strong", "Channel intensity productively"),
                Planet("Pluto", "Ruling Planet - Transformation", "Very Strong", "Embrace deep changes"),
                Planet("Moon", "Friendly - Emotional Depth", "Strong", "Explore your emotional depths")
            )
            "Sagittarius" -> listOf(
                Planet("Jupiter", "Ruling Planet - Expansion & Wisdom", "Very Strong", "Seek truth and expand your horizons"),
                Planet("Sun", "Friendly - Optimism & Vision", "Strong", "Follow your vision"),
                Planet("Mars", "Beneficial - Adventure & Action", "Moderate", "Take adventurous steps")
            )
            "Capricorn" -> listOf(
                Planet("Saturn", "Ruling Planet - Discipline & Structure", "Very Strong", "Build lasting achievements"),
                Planet("Mars", "Friendly - Ambition & Drive", "Strong", "Pursue your goals relentlessly"),
                Planet("Jupiter", "Beneficial - Success & Growth", "Moderate", "Expand your influence")
            )
            "Aquarius" -> listOf(
                Planet("Saturn", "Co-Ruling Planet - Structure & Innovation", "Very Strong", "Balance tradition with innovation"),
                Planet("Uranus", "Ruling Planet - Revolution & Change", "Very Strong", "Embrace unique ideas"),
                Planet("Mercury", "Friendly - Intelligence & Ideas", "Strong", "Share your innovative thoughts")
            )
            "Pisces" -> listOf(
                Planet("Jupiter", "Co-Ruling Planet - Spirituality", "Very Strong", "Expand your spiritual awareness"),
                Planet("Neptune", "Ruling Planet - Dreams & Intuition", "Very Strong", "Trust your dreams and intuition"),
                Planet("Venus", "Friendly - Compassion & Love", "Strong", "Express unconditional love")
            )
            else -> listOf(
                Planet("Sun", "Universal Energy", "Moderate", "Connect with your inner light"),
                Planet("Moon", "Emotional Balance", "Moderate", "Trust your feelings")
            )
        }
    }
}
