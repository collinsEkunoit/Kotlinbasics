import java.util.Scanner

fun main() {
    val reader = Scanner(System.`in`)

    print("Enter first number: ")
    val num1 = reader.nextDouble()

    print("Enter an operator (+, -, *, /): ")
    val operator = reader.next()[0]

    print("Enter second number: ")
    val num2 = reader.nextDouble()

    val result = when (operator) {
        '+' -> num1 + num2
        '-' -> num1 - num2
        '*' -> num1 * num2
        '/' -> if (num2 != 0.0) num1 / num2 else "Error: Division by zero"
        else -> "Invalid operator"
    }

    println("Result: $result")
}