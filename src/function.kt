fun erick() {
    println("This is my function") // Added quotes
}

fun main(args: Array<String>) {
    erick()
    erick()
    // Provided values for name, age, and course
    emobstud(name = "John", age = 20, course = "Kotlin")
}

fun emobstud(name: String, age: Int, course: String) {
    // Added proper string interpolation syntax
    println("Student name: $name, age: $age, course: $course")
}