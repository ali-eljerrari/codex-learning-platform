package com.codex.learning.data

data class Lesson(
    val id: String,
    val name: String,
    val description: String,
    val initialCode: String,
    val expectedOutputSnippet: String,
    val validationKeyword: String,
    val placeholderText: String = "[ Select block below ]",
    val suggestions: List<String>,
    val correctSuggestion: String
)

data class LanguageTrack(
    val id: String,
    val name: String,
    val description: String,
    val iconName: String, // "grammar", "vocabulary", "business", "pronunciation"
    val accentColorHex: String,
    val level: String,
    val progress: Float,
    val lessons: List<Lesson>
)

object ContentRepository {
    val tracks = listOf(
        LanguageTrack(
            id = "grammar",
            name = "Grammar & Structure",
            description = "Master the rules of the language, sentence construction, verb tenses, and clauses.",
            iconName = "grammar",
            accentColorHex = "FFBB86FC", // Neon Purple
            level = "Intermediate",
            progress = 0.45f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Subject-Verb Agreement",
                    description = "Choose the correct verb to complete: 'Every one of the members ____ present yesterday.'",
                    initialCode = "Every one of the members ____ present at the meeting yesterday.",
                    expectedOutputSnippet = "VERIFIED: Subject-Verb Agreement check successful.",
                    validationKeyword = "Every one of the members was present",
                    suggestions = listOf("was", "were", "is"),
                    correctSuggestion = "was"
                ),
                Lesson(
                    id = "2",
                    name = "Present Perfect Tense",
                    description = "Choose the correct verb form: 'She ____ (live) in London for five years, and she still lives there.'",
                    initialCode = "She ____ in London for five years, and she still lives there.",
                    expectedOutputSnippet = "VERIFIED: Present Perfect Tense correctly matches action continuing to present.",
                    validationKeyword = "She has lived in London",
                    suggestions = listOf("has lived", "lived", "is living"),
                    correctSuggestion = "has lived"
                ),
                Lesson(
                    id = "3",
                    name = "Relative Clauses",
                    description = "Select the correct relative pronoun: 'The scientist ____ discovered the vaccine was honored.'",
                    initialCode = "The scientist ____ discovered the vaccine was honored at the gala.",
                    expectedOutputSnippet = "VERIFIED: Relative pronoun refers back to the subject scientist.",
                    validationKeyword = "The scientist who discovered",
                    suggestions = listOf("who", "whom", "which"),
                    correctSuggestion = "who"
                ),
                Lesson(
                    id = "4",
                    name = "Conditional Sentences",
                    description = "Complete the third conditional: 'If I had studied harder, I ____ the exam.'",
                    initialCode = "If I had studied harder, I ____ the exam.",
                    expectedOutputSnippet = "VERIFIED: Third conditional hypothetical past outcome formatted correctly.",
                    validationKeyword = "would have passed",
                    suggestions = listOf("would have passed", "would pass", "will pass"),
                    correctSuggestion = "would have passed"
                )
            )
        ),
        LanguageTrack(
            id = "vocabulary",
            name = "Vocabulary & Idioms",
            description = "Expand your lexicon, master phrases, idioms, and double meanings for native eloquence.",
            iconName = "vocabulary",
            accentColorHex = "FF03DAC6", // Neon Blue/Teal
            level = "Beginner",
            progress = 0.82f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Idiom: Piece of Cake",
                    description = "Complete the idiom meaning 'very easy': 'Don't worry about the test; it's a ____.'",
                    initialCode = "Don't worry about the test; it's a ____.",
                    expectedOutputSnippet = "VERIFIED: Idiom verified as meaning a very simple task.",
                    validationKeyword = "piece of cake",
                    suggestions = listOf("piece of cake", "cup of tea", "walk in the park"),
                    correctSuggestion = "piece of cake"
                )
            )
        ),
        LanguageTrack(
            id = "business",
            name = "Business English",
            description = "Professional communication, resume language, negotiations, and formal presentations for the workplace.",
            iconName = "business",
            accentColorHex = "FF00E676", // Neon Green
            level = "Advanced",
            progress = 0.15f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Formal Email Closings",
                    description = "Choose the most appropriate formal closing for a corporate partner email.",
                    initialCode = "I look forward to our meeting.\n____,",
                    expectedOutputSnippet = "VERIFIED: Highly professional email closing applied.",
                    validationKeyword = "Sincerely yours",
                    suggestions = listOf("Sincerely yours", "Cheers", "Best regards"),
                    correctSuggestion = "Sincerely yours"
                )
            )
        ),
        LanguageTrack(
            id = "pronunciation",
            name = "Pronunciation & Phonetics",
            description = "Speak clearly, confidently, and master tricky vowel sounds, silent letters, and intonation.",
            iconName = "pronunciation",
            accentColorHex = "FFFF8F00", // Neon Orange
            level = "Intermediate",
            progress = 0.30f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Silent Letters",
                    description = "Identify the word containing a silent 'b'.",
                    initialCode = "Choose the silent 'b' word: ____",
                    expectedOutputSnippet = "VERIFIED: Phonetics validation successful.",
                    validationKeyword = "doubt",
                    suggestions = listOf("doubt", "double", "obtain"),
                    correctSuggestion = "doubt"
                )
            )
        )
    )

    fun getTrackById(id: String): LanguageTrack? {
        return tracks.find { it.id == id }
    }
}
