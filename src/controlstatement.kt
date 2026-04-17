fun main(args: Array<String>) {

    // 1. First, tell the user what to do
    print("Enter a number: ")

    // 2. Then, catch their input and store it in 'num'
    val num = readln().toInt()

    // 3. Now that you HAVE 'num', you can check the condition
    if (num % 2 == 0) {
        println("$num is an Even number")
    } else {
        println("$num is an Odd number")
    }

    // 4. Finally, move on to the next task
    print("Enter Age: ")
    val age = readln().toInt()
    println("You are $age years old not ellegible to vote for national general election.")
}