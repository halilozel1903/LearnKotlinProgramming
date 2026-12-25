# Learn Kotlin Programming

[![CI](https://github.com/halilozel1903/LearnKotlinProgramming/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/LearnKotlinProgramming/actions/workflows/ci.yml)
[![Kotlin 2.5.0](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](gradle/libs.versions.toml)
[![JDK 21](https://img.shields.io/badge/JDK-21-437291)](build.gradle.kts)
[![License: MIT](https://img.shields.io/badge/license-MIT-green)](LICENSE)

Thirteen commented lessons for people who have never programmed before. They start with the first line of code and end with sets and hash tables. Every lesson is one file that you can run and change.

## Quick start

You need JDK 21 or newer. The wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0.

```bash
git clone https://github.com/halilozel1903/LearnKotlinProgramming.git
cd LearnKotlinProgramming
./gradlew -q runTypeConversions
```

```text
number1 = 5411
number2 = 65
maybeNumber = null
intValue = 1
9.99 as Int = 9
300 as Byte = 44
"true" as Boolean = true
Char with code 65: A
Code of 'A': 65
```

`./gradlew -q runLesson -Plesson=TypeConversions` does the same by file name. In IntelliJ IDEA or Android Studio, press the run arrow next to any `main()`.

## Lessons

Follow them from top to bottom.

| Lesson | Source | Gradle task | Topics |
| --- | --- | --- | --- |
| Hello World | [HelloWorld.kt](src/main/kotlin/HelloWorld.kt) | `runHelloWorld` | Entry point, `println` / `print` |
| Variables | [Variables.kt](src/main/kotlin/Variables.kt) | `runVariables` | `var`, `val`, type inference |
| Data types | [DataTypes.kt](src/main/kotlin/DataTypes.kt) | `runDataTypes` | Numeric types, `Char`, `String`, `Boolean` |
| String | [String.kt](src/main/kotlin/String.kt) | `runString` | Concatenation, iteration, `trim`, case, `split` |
| Type conversions | [TypeConversions.kt](src/main/kotlin/TypeConversions.kt) | `runTypeConversions` | `toInt`, `toIntOrNull`, rounding, overflow, `Char` codes |
| Loops | [Loops.kt](src/main/kotlin/Loops.kt) | `runLoops` | `while`, `for`, ranges, `break` / `continue`, `repeat` |
| When | [When.kt](src/main/kotlin/When.kt) | `runWhen` | `when` statement and expression, type checks |
| Functions | [Functions.kt](src/main/kotlin/Functions.kt) | `runFunctions` | Parameters, defaults, single-expression functions, `vararg` |
| Map | [Map.kt](src/main/kotlin/Map.kt) | `runMap` | Read-only and mutable maps, keys and values |
| Arrays | [Arrays.kt](src/main/kotlin/Arrays.kt) | `runArrays` | `arrayOf`, `IntArray`, indices |
| Lists / ArrayList | [ArrayList.kt](src/main/kotlin/ArrayList.kt) | `runArrayList` | `listOf`, `mutableListOf`, list operations |
| Set | [Set.kt](src/main/kotlin/Set.kt) | `runSet` | `setOf`, uniqueness, set statistics |
| HashSet | [HashSet.kt](src/main/kotlin/HashSet.kt) | `runHashSet` | `hashSetOf`, set algebra |

## Why learn Kotlin?

1. **Open source** — compiler, IDE plugins, and build tools are open source.
2. **Interoperable** — designed to work with Java and Android codebases.
3. **Concise** — less boilerplate than Java for the same ideas.
4. **Tool-friendly** — developed by JetBrains (IntelliJ IDEA, Android Studio).
5. **Null safety** — the type system helps you avoid null-pointer mistakes.
6. **Multiplatform** — share logic across Android, iOS, server, desktop, and web targets.
7. **Modern toolchain** — Kotlin 2.x uses the stable K2 compiler by default.

## Tests

```bash
./gradlew build
```

[LessonsTest](src/test/kotlin/LessonsTest.kt) runs every lesson and checks what it prints. GitHub Actions does the same for each change.

## Project layout

```
src/main/kotlin/     Lesson sources (one file per topic)
src/test/kotlin/     A run of every lesson, and unit tests
gradle/              Version catalog and wrapper
```

## Resources

- [Getting started with Kotlin](https://kotlinlang.org/docs/getting-started.html)
- [Kotlin documentation](https://kotlinlang.org/docs/home.html)
- [Android Kotlin guides](https://developer.android.com/kotlin)
- [Kotlin Playground](https://play.kotlinlang.org/)
- [Kotlin releases](https://kotlinlang.org/docs/releases.html)

## Support

If this project helps you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

This project is licensed under the [MIT License](LICENSE).
