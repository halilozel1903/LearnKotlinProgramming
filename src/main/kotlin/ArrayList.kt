fun main() {
    /**
     * Kotlin lists come in two flavors:
     * - listOf() creates a read-only List.
     * - mutableListOf() creates a MutableList whose size can grow or shrink.
     *
     * ArrayList is the Java class underneath most mutable lists. You can still
     * construct it directly, but mutableListOf() is the usual Kotlin style.
     * Lists keep insertion order and may contain duplicate elements.
     */

    val languages = mutableListOf("Kotlin", "Java", "Swift", "Objective-C")

    for (language in languages) {
        println("Mobile programming language: $language")
    }

    // You can still create a Java ArrayList when you want that type explicitly.
    val ageList = ArrayList<Int>(3)
    ageList.add(12)
    ageList.add(21)
    ageList.add(33)

    for (age in ageList) {
        println("Age: $age")
    }

    println("size of ageList: ${ageList.size}")

    // Index access is preferred over get() / set().
    println("ageList[1]: ${ageList[1]}")

    ageList[0] = 45

    // indexOf() returns the first match, or -1 if the value is missing.
    println("indexOf(45): ${ageList.indexOf(45)}")
    println("indexOf(12): ${ageList.indexOf(12)}")

    ageList.add(45)

    // lastIndexOf() returns the last match, or -1 if the value is missing.
    println("lastIndexOf(45): ${ageList.lastIndexOf(45)}")

    println("before removing: $ageList")

    // remove() deletes the first matching value and tells you whether it found one.
    println("remove(45): ${ageList.remove(45)} -> $ageList")
    println("remove(12): ${ageList.remove(12)} -> $ageList")

    // removeAt() deletes the element at the given index and returns it.
    println("removeAt(1): ${ageList.removeAt(1)} -> $ageList")

    // clear() removes every element.
    ageList.clear()
    println("after clear(): $ageList")

    // buildList { } is a concise way to create a read-only list with several steps.
    val prepared = buildList {
        add("Kotlin")
        add("Gradle")
    }
    println(prepared)
}
