fun main() {
    /**
     * Kotlin does not convert numeric types automatically, even from a smaller
     * type to a larger one. You convert values with explicit functions:
     *
     * toByte(), toShort(), toInt(), toLong(), toFloat(), toDouble()
     *
     * A number never converts to a Boolean: compare it instead, as in n != 0.
     * Use Char(code) when you need the character with a given code.
     */

    val string1 = "54"
    val number2 = string1.toInt()

    // String + Int concatenates: "54" + 11 becomes "5411".
    println("number1 = ${string1 + 11}")

    // Int + Int adds: 54 + 11 becomes 65.
    println("number2 = ${number2 + 11}")

    // Safer parsing: toIntOrNull() returns null instead of throwing
    // when the text is not a valid integer.
    val maybeNumber = "not-a-number".toIntOrNull()
    println("maybeNumber = $maybeNumber")

    /*
    val b: Byte = 1 // OK: integer literals are checked at compile time.
    val i: Int = b  // Error: type mismatch. Use b.toInt() instead.
    */

    val byteValue: Byte = 1
    val intValue: Int = byteValue.toInt()
    println("intValue = $intValue")

    // toInt() on a decimal number drops the fraction. It does not round.
    println("9.99 as Int = ${9.99.toInt()}")

    // A value that does not fit is cut to the lower bits, so check the range first.
    println("300 as Byte = ${300.toByte()}")

    // toBooleanStrict() accepts only "true" and "false".
    println("\"true\" as Boolean = ${"true".toBooleanStrict()}")

    val code = 65
    println("Char with code $code: ${Char(code)}")
    println("Code of 'A': ${'A'.code}")
}
