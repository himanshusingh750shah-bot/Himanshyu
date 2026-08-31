package com.example.data.model

enum class AppLanguage {
    HINGLISH,
    HINDI,
    ENGLISH
}

object TextContent {
    // Motivational Quotes for overcoming urges & building willpower
    val quotes = listOf(
        Quote(
            hi = "क्षण भर के सुख के लिए अपने जीवन भर के आत्मसम्मान और ऊर्जा का सौदा मत करो।",
            hinglish = "Kuch second ke pleasure ke liye apna self-respect aur energy waste mat karo.",
            en = "Don't sacrifice your self-respect and long-term vitality for 5 seconds of temporary pleasure.",
            author = "Swami Vivekananda"
        ),
        Quote(
            hi = "इच्छाएं समुद्र की लहरों जैसी हैं—वे उठती हैं, चरम पर पहुंचती हैं, और फिर शांत हो जाती हैं। बस 10 मिनट रुको।",
            hinglish = "Urge ek lehar ki tarah hai, ye aati hai aur 10-15 minute me khud shant ho jati hai. Bas ruko.",
            en = "An urge is like an ocean wave—it peaks, but always subsides within 10-15 minutes. Surf through it.",
            author = "Mindfulness Principle"
        ),
        Quote(
            hi = "जो अपनी इंद्रियों को जीत लेता है, वह संपूर्ण संसार पर विजय प्राप्त कर सकता है।",
            hinglish = "Jo apne man aur indriyo ko control kar leta hai, wo duniya me kuch bhi haasil kar sakta hai.",
            en = "He who conquers his senses and desires conquers the world.",
            author = "Bhagavad Gita"
        ),
        Quote(
            hi = "हर बार जब आप वासना को ना कहते हैं, आपकी इच्छाशक्ति और मर्दानगी दोगुनी हो जाती है।",
            hinglish = "Har baar jab aap urge ko NO bolte ho, aapki willpower double ho jati hai.",
            en = "Every time you say NO to an urge, your mental strength and self-control double.",
            author = "Willpower Law"
        ),
        Quote(
            hi = "अनुशासन की कीमत हमेशा पछतावे के दर्द से बहुत कम होती है।",
            hinglish = "Discipline ka pain kuch pal ka hota hai, par Regret ka dard lamba rehta hai.",
            en = "The pain of discipline weighs ounces, but the pain of regret weighs tons.",
            author = "Jim Rohn"
        ),
        Quote(
            hi = "असली शक्ति किसी और को हराने में नहीं, अपनी ही कमजोरियों पर काबू पाने में है।",
            hinglish = "Real power dusron ko harane me nahi, apni kamzoriyon par jeet pane me hai.",
            en = "Real strength is not about conquering others, but mastering yourself.",
            author = "Lao Tzu"
        )
    )

    // Scientific Advice / Knowledge Cards
    val tips = listOf(
        TipItem(
            titleHi = "15-मिनट का नियम (The 15-Minute Rule)",
            titleEn = "The 15-Minute Urge Surfing Rule",
            descHi = "वैज्ञानिक शोध बताते हैं कि किसी भी तीव्र इच्छा का चरम केवल 10 से 15 मिनट रहता है। यदि आप इस दौरान कमरे से बाहर निकल जाएं या ठंडा पानी पिएं, तो मस्तिष्क सामान्य स्थिति में आ जाता है।",
            descEn = "Neuroscience shows intense urges naturally subside after 10-15 minutes if you redirect attention and change physical state."
        ),
        TipItem(
            titleHi = "ट्रिगर्स को पहचानें और बदलें (HALT Principle)",
            titleEn = "Identify HALT Triggers",
            descHi = "ज्यादातर वासना तब आती है जब आप Hungry (भूखे), Angry (गुस्से में), Lonely (अकेले) या Tired (थके) होते हैं। फोन को बिस्तर से दूर रखें।",
            descEn = "Most slips happen when Lonely, Bored, Stressed, or in bed with a phone. Keep devices outside sleeping area."
        ),
        TipItem(
            titleHi = "डोपामाइन रीबूट कैसे काम करता है?",
            titleEn = "How Dopamine Reboots",
            descHi = "अश्लीलता और बार-बार हस्तमैथुन मस्तिष्क के डोपामाइन रिसेप्टर्स को सुन्न कर देता है। 30-90 दिन का संयम मस्तिष्क को फिर से संवेदनशील, ऊर्जावान और तेज बना देता है।",
            descEn = "Abstaining for 30-90 days resets desensitized dopamine pathways, bringing back natural motivation and sharp focus."
        ),
        TipItem(
            titleHi = "फिजिकल रीसेट तकनीक (Physical Reset)",
            titleEn = "Physical Emergency Reset",
            descHi = "जब भी दिमाग में गलत विचार आएं: 15 पुश-अप्स लगाएं, चेहरे पर ठंडा पानी छिड़कें, या तुरंत किसी दोस्त/परिवार के पास चले जाएं।",
            descEn = "Do 15 rapid pushups, splash ice-cold water on your face, or step into a room with other people immediately."
        )
    )
}

data class Quote(
    val hi: String,
    val hinglish: String,
    val en: String,
    val author: String
)

data class TipItem(
    val titleHi: String,
    val titleEn: String,
    val descHi: String,
    val descEn: String
)
