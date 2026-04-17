fun main(args: Array<String>) {
    // 1. Get the first number
    print("Enter the first number: ")
    val num1 = readln().toInt()

    // 2. Get the second number
    print("Enter the second number: ")
    val num2 = readln().toInt()

    // 3. Compare them using if-else

    if (num1 > num2) {
        println("$num1 is the Largest")
        println("$num2 is the Smallest")
    } else if (num2 > num1) {
        println("$num2 is the Largest")
        println("$num1 is the Smallest")
    } else {
        println("Both numbers are equal")
    }
}
