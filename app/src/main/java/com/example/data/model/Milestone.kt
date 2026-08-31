package com.example.data.model

data class Milestone(
    val id: String,
    val targetDays: Int,
    val titleHi: String,
    val titleEn: String,
    val descHi: String,
    val descEn: String,
    val benefitHi: String,
    val benefitEn: String,
    val iconName: String,
    val colorHex: Long
)

object MilestoneData {
    val allMilestones = listOf(
        Milestone(
            id = "m_1",
            targetDays = 1,
            titleHi = "पहला कदम (First Step)",
            titleEn = "Day 1 - Foundation",
            descHi = "आपने संकल्प की शुरुआत की। 24 घंटे का नियंत्रण।",
            descEn = "You started your journey. 24 hours of pure self-control.",
            benefitHi = "मस्तिष्क में डोपामाइन रिसेप्टर्स का रीसेट शुरू।",
            benefitEn = "Dopamine receptors begin their initial reset.",
            iconName = "flag",
            colorHex = 0xFF4CAF50
        ),
        Milestone(
            id = "m_3",
            targetDays = 3,
            titleHi = "संकल्प उदय (Awakening)",
            titleEn = "Day 3 - Awakening",
            descHi = "शुरुआती सबसे कठिन 3 दिन पार किए।",
            descEn = "Overcame the hardest initial withdrawal peak.",
            benefitHi = "इच्छाशक्ति में वृद्धि और मानसिक स्पष्टता की शुरुआत।",
            benefitEn = "Increased willpower and initial boost in mental energy.",
            iconName = "shield",
            colorHex = 0xFF00BCD4
        ),
        Milestone(
            id = "m_7",
            targetDays = 7,
            titleHi = "लौह संकल्प (Iron Will)",
            titleEn = "Day 7 - 1 Week Clean",
            descHi = "पूरा एक सप्ताह विजय! टेस्टोस्टेरोन और ऊर्जा का चरम।",
            descEn = "Full 1 week clean! Natural testosterone & vitality peak.",
            benefitHi = "आत्मविश्वास में भारी वृद्धि, आलस में कमी।",
            benefitEn = "Substantial confidence boost, sharper focus, less brain fog.",
            iconName = "bolt",
            colorHex = 0xFFFF9800
        ),
        Milestone(
            id = "m_14",
            targetDays = 14,
            titleHi = "चैतन्य मन (Clarity)",
            titleEn = "Day 14 - 2 Weeks Clean",
            descHi = "दो सप्ताह का संयम। मन शांत और एकाग्र।",
            descEn = "Two weeks of discipline. Calm, focused, and steady mind.",
            benefitHi = "चेहरे पर चमक, बेहतर नींद और मजबूत याददाश्त।",
            benefitEn = "Better sleep quality, improved memory, glowing skin.",
            iconName = "spa",
            colorHex = 0xFFE91E63
        ),
        Milestone(
            id = "m_21",
            targetDays = 21,
            titleHi = "आदत परिवर्तन (Habit Shift)",
            titleEn = "Day 21 - Habit Rewired",
            descHi = "21 दिन में मस्तिष्क की पुरानी न्यूरल पाथवे कमजोर होने लगती है।",
            descEn = "21 days: Old neural pathways weaken, new discipline solidifies.",
            benefitHi = "ट्रिगर्स पर नियंत्रण बहुत आसान हो जाता है।",
            benefitEn = "Urges become much weaker and easier to deflect.",
            iconName = "psychology",
            colorHex = 0xFF9C27B0
        ),
        Milestone(
            id = "m_30",
            targetDays = 30,
            titleHi = "विजई (1 Month Hero)",
            titleEn = "Day 30 - 1 Month Victory",
            descHi = "पूरा 1 महीना संयम! एक नया जीवन स्तर।",
            descEn = "1 Full Month of discipline! A whole new standard of living.",
            benefitHi = "उच्च ऊर्जा स्तर, सामाजिक आत्मविश्वास और आंतरिक शांति।",
            benefitEn = "High vitality, social confidence, emotional stability.",
            iconName = "military_tech",
            colorHex = 0xFFFFD700
        ),
        Milestone(
            id = "m_60",
            targetDays = 60,
            titleHi = "तपस्वी (2 Months Mastery)",
            titleEn = "Day 60 - 2 Months Master",
            descHi = "60 दिन की तपस्या। वासना पर पूर्ण विजय।",
            descEn = "60 days of mastery. Freedom from compulsive triggers.",
            benefitHi = "आंखों में तेज, गहरी एकाग्रता और सकारात्मक आभा।",
            benefitEn = "Laser focus, deep inner calm, magnetic aura.",
            iconName = "diamond",
            colorHex = 0xFF00E5FF
        ),
        Milestone(
            id = "m_90",
            targetDays = 90,
            titleHi = "जितेंद्रिय (90 Days Reboot)",
            titleEn = "Day 90 - Total Transformation",
            descHi = "पूर्ण 90 दिन का न्यूरोलॉजिकल रीबूट! जीवन बदल गया।",
            descEn = "Full 90-day brain reboot! Complete lifestyle transformation.",
            benefitHi = "मस्तिष्क पूरी तरह से रीवायर हो चुका है। असीम ऊर्जा।",
            benefitEn = "Dopamine system fully restored. Peak mental and physical power.",
            iconName = "workspace_premium",
            colorHex = 0xFFFF5722
        )
    )
}
