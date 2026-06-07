package com.codex.learning.data

data class Lesson(
    val id: String,
    val name: String,
    val description: String,
    val initialCode: String,
    val expectedOutputSnippet: String,
    val validationKeyword: String,
    val placeholderText: String = "[ Select code block below ]",
    val suggestions: List<String>,
    val correctSuggestion: String
)

data class LanguageTrack(
    val id: String,
    val name: String,
    val description: String,
    val iconName: String, // "python", "kotlin", "go", "ts", "rust"
    val accentColorHex: String,
    val level: String,
    val progress: Float,
    val lessons: List<Lesson>
)

object ContentRepository {
    val tracks = listOf(
        LanguageTrack(
            id = "python",
            name = "Python Track",
            description = "Learn scripting, automation, APIs, and data science fundamentals with clean pythonic execution.",
            iconName = "python",
            accentColorHex = "FFbd00ff", // Violet neon
            level = "Intermediate",
            progress = 0.40f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Variables & Types",
                    description = "Complete the Python variable assignment to activate the system. Set is_ready to True.",
                    initialCode = "name = \"Codex\"\nversion = 1.0\nis_ready = False  # Set this to True to pass\n\nif is_ready:\n    print(f\"Codex version {version} compiled successfully!\")",
                    expectedOutputSnippet = "Codex version 1.0 compiled successfully!",
                    validationKeyword = "is_ready = True",
                    suggestions = listOf("is_ready = True", "is_ready = None", "is_ready = \"True\""),
                    correctSuggestion = "is_ready = True"
                ),
                Lesson(
                    id = "2",
                    name = "Control Flow",
                    description = "Modify user_score value to pass the assertion condition (must be greater than 80).",
                    initialCode = "user_score = 75  # Change to > 80 to pass\n\nif user_score > 80:\n    print(\"ACCESS_GRANTED\")\nelse:\n    print(\"ACCESS_DENIED\")",
                    expectedOutputSnippet = "ACCESS_GRANTED",
                    validationKeyword = "user_score = 85",
                    suggestions = listOf("user_score = 60", "user_score = 80", "user_score = 85"),
                    correctSuggestion = "user_score = 85"
                ),
                Lesson(
                    id = "3",
                    name = "Functions & Returns",
                    description = "Write the return statement inside get_greet function to format output 'Hello, name!'",
                    initialCode = "def get_greet(name):\n    # Complete return line\n\nprint(get_greet(\"Codex\"))",
                    expectedOutputSnippet = "Hello, Codex!",
                    validationKeyword = "return f\"Hello, {name}!\"",
                    suggestions = listOf("return \"Hello, name!\"", "return f\"Hello, {name}!\"", "print(\"Hello\")"),
                    correctSuggestion = "return f\"Hello, {name}!\""
                ),
                Lesson(
                    id = "4",
                    name = "Classes & OOP",
                    description = "Bind input argument to instance variable self.role inside the constructor.",
                    initialCode = "class Developer:\n    def __init__(self, role):\n        # Complete variable binding\n\ndev = Developer(\"Expert\")\nprint(dev.role)",
                    expectedOutputSnippet = "Expert",
                    validationKeyword = "self.role = role",
                    suggestions = listOf("self.role = role", "role = self.role", "self.role = \"Expert\""),
                    correctSuggestion = "self.role = role"
                ),
                Lesson(
                    id = "5",
                    name = "Modules & Packages",
                    description = "Import math library module to calculate the square root of 64.",
                    initialCode = "# Import library\n\nprint(math.sqrt(64))",
                    expectedOutputSnippet = "8.0",
                    validationKeyword = "import math",
                    suggestions = listOf("import math", "include math", "require \"math\""),
                    correctSuggestion = "import math"
                )
            )
        ),
        LanguageTrack(
            id = "kotlin",
            name = "Kotlin Track",
            description = "Explore robust Android-native, type-safe development using Jetpack Compose principles.",
            iconName = "kotlin",
            accentColorHex = "FF00d1ff", // Electric Blue
            level = "Advanced",
            progress = 0.65f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Variables & Null Safety",
                    description = "Assign a non-null string to the null-safe username variable.",
                    initialCode = "var username: String? = null\n// Set username\nval length = username?.length ?: 0\nprint(\"length: \$length\")",
                    expectedOutputSnippet = "length: 9",
                    validationKeyword = "username = \"developer\"",
                    suggestions = listOf("username = \"developer\"", "username = null", "username = \"dev\""),
                    correctSuggestion = "username = \"developer\""
                ),
                Lesson(
                    id = "2",
                    name = "Control Flow & Ranges",
                    description = "Check if x is within the range 1..10 inside the when block.",
                    initialCode = "val x = 5\nwhen(x) {\n    # Check range -> println(\"IN_RANGE\")\n    else -> println(\"OUT\")\n}",
                    expectedOutputSnippet = "IN_RANGE",
                    validationKeyword = "in 1..10",
                    suggestions = listOf("in 1..10", "1 to 10", "x > 1 && x < 10"),
                    correctSuggestion = "in 1..10"
                ),
                Lesson(
                    id = "3",
                    name = "Functions & Lambdas",
                    description = "Write a lambda function expression multiply that takes two integers and multiplies them.",
                    initialCode = "// Complete lambda expression\n\nprint(multiply(3, 5))",
                    expectedOutputSnippet = "15",
                    validationKeyword = "val multiply = { a: Int, b: Int -> a * b }",
                    suggestions = listOf("val multiply = { a: Int, b: Int -> a * b }", "fun multiply(a, b) = a * b", "val multiply = (a, b) -> a * b"),
                    correctSuggestion = "val multiply = { a: Int, b: Int -> a * b }"
                ),
                Lesson(
                    id = "4",
                    name = "Classes & Interfaces",
                    description = "Define class Phone that inherits from open class Device.",
                    initialCode = "open class Device\n// Inherit class Phone\n",
                    expectedOutputSnippet = "SUCCESS",
                    validationKeyword = "class Phone : Device()",
                    suggestions = listOf("class Phone : Device()", "class Phone extends Device", "class Phone implements Device"),
                    correctSuggestion = "class Phone : Device()"
                ),
                Lesson(
                    id = "5",
                    name = "Coroutines & Delay",
                    description = "Simulate asynchronous background delay before execution log completes.",
                    initialCode = "suspend fun runTask() {\n    # Complete delay\n    print(\"Done\")\n}",
                    expectedOutputSnippet = "Done",
                    validationKeyword = "delay(1000)",
                    suggestions = listOf("delay(1000)", "Thread.sleep(1000)", "wait(1000)"),
                    correctSuggestion = "delay(1000)"
                )
            )
        ),
        LanguageTrack(
            id = "go",
            name = "Go Track",
            description = "Build concurrent web services, APIs, and microservices with Google's robust backend runtime.",
            iconName = "go",
            accentColorHex = "FF00F5D4", // Teal neon
            level = "Intermediate",
            progress = 0.00f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Packages & Imports",
                    description = "Complete package main imports statement to use fmt utility.",
                    initialCode = "package main\n# Complete import\n\nfunc main() {\n    fmt.Println(\"Hello Go\")\n}",
                    expectedOutputSnippet = "Hello Go",
                    validationKeyword = "import \"fmt\"",
                    suggestions = listOf("import \"fmt\"", "include \"fmt\"", "import fmt"),
                    correctSuggestion = "import \"fmt\""
                ),
                Lesson(
                    id = "2",
                    name = "Variables & Type Inference",
                    description = "Declare variable active of type bool with starting value true.",
                    initialCode = "package main\nfunc main() {\n    # Complete declaration\n    if active {\n        print(\"ONLINE\")\n    }\n}",
                    expectedOutputSnippet = "ONLINE",
                    validationKeyword = "var active bool = true",
                    suggestions = listOf("var active bool = true", "active := true", "active bool = true"),
                    correctSuggestion = "var active bool = true"
                )
            )
        ),
        LanguageTrack(
            id = "ts",
            name = "TypeScript Track",
            description = "Bring strict types, interfaces, and clean type-safety checks to your JavaScript web scripts.",
            iconName = "ts",
            accentColorHex = "FF007ACC", // TS Blue
            level = "Pro",
            progress = 0.80f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Basic Type Annotations",
                    description = "Annotate type for score and initialize it to 99.",
                    initialCode = "# Annotate number type\nlet nickname: string = \"ts_ninja\";\nconsole.log(score);",
                    expectedOutputSnippet = "99",
                    validationKeyword = "let score: number = 99;",
                    suggestions = listOf("let score: number = 99;", "var score = 99;", "let score: int = 99;"),
                    correctSuggestion = "let score: number = 99;"
                )
            )
        ),
        LanguageTrack(
            id = "rust",
            name = "Rust Track",
            description = "Write high-performance system-level compiler programs with strong memory safety guarantees.",
            iconName = "rust",
            accentColorHex = "FFE05A47", // Rust color
            level = "Beginner",
            progress = 0.10f,
            lessons = listOf(
                Lesson(
                    id = "1",
                    name = "Variables & Mutability",
                    description = "Declare count as a mutable variable and increment it.",
                    initialCode = "# Declare mutable count\ncount += 1;\nprint!(\"{}\", count);",
                    expectedOutputSnippet = "1",
                    validationKeyword = "let mut count = 0;",
                    suggestions = listOf("let mut count = 0;", "let count = 0;", "mut count = 0;"),
                    correctSuggestion = "let mut count = 0;"
                )
            )
        )
    )

    fun getTrackById(id: String): LanguageTrack? {
        return tracks.find { it.id == id }
    }
}
