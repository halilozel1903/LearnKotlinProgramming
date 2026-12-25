import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

/** Runs every lesson and checks what it prints. */
class LessonsTest {

    private val expected = mapOf(
        "HelloWorld" to listOf("Hello World!", "We Love Kotlin"),
        "Variables" to listOf("66", "Halil", "2026"),
        "DataTypes" to listOf("Spanish, age 23", "-12345", "newNumber: 1000", "unsignedCount: 42"),
        "String" to listOf("2 + 3 = 23", "WE LOVE KOTLIN", "[How, I, Met, Your, Mother]", "newSeries size: 4"),
        "TypeConversions" to listOf(
            "number1 = 5411",
            "number2 = 65",
            "maybeNumber = null",
            "9.99 as Int = 9",
            "300 as Byte = 44",
            "Char with code 65: A",
        ),
        "Loops" to listOf("while: count = 3", "0 1 2 3 ", "2 4 6 8 10 ", "1 2 4 5 6 7 ", "languages[2] = Swift"),
        "When" to listOf("Grade: B", "Day 3 is Wednesday", "Integer: 42", "Comfortable"),
        "Functions" to listOf("Hello, Ada.", "Hello, Grace!!!", "sum = 42", "isEven(7) = false"),
        "Map" to listOf("Turkey -> Ankara", "France -> null", "France -> unknown", "Bob's score: 90"),
        "Arrays" to listOf("Numbers[1] = 42", "chars[2] = c", "0, 1, 4, 9, 16"),
        "ArrayList" to listOf(
            "indexOf(12): -1",
            "lastIndexOf(45): 3",
            "remove(45): true -> [21, 33, 45]",
            "remove(12): false -> [21, 33, 45]",
            "removeAt(1): 33 -> [21, 45]",
            "after clear(): []",
        ),
        "Set" to listOf("The max element in the set is: 10", "The element at index 3 is: London"),
        "HashSet" to listOf("Contains 'z': true"),
    )

    @Test
    fun `every lesson prints what it teaches`() {
        expected.forEach { (lesson, lines) ->
            val output = run(lesson)
            lines.forEach { assertContains(output, it, message = lesson) }
        }
    }

    @Test
    fun `every lesson file is checked`() {
        val files = File("src/main/kotlin").listFiles().orEmpty().map { it.nameWithoutExtension }
        assertEquals(files.toSet(), expected.keys)
    }

    private fun run(lesson: String): String {
        val captured = ByteArrayOutputStream()
        val original = System.out
        System.setOut(PrintStream(captured, true, Charsets.UTF_8))
        try {
            Class.forName("${lesson}Kt").getMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        return captured.toString(Charsets.UTF_8)
    }
}
