fun main(args: Array<String>) {
    print("Enter Marks: ")
    val marks = readln().toInt()

    if (marks in 80..100) {          // 80 to 100 (Inclusive)
        println("Distinction")
    }
    else if (marks in 60..<80) {     // 60 to 79
        println("Credit")
    }
    else if (marks in 40..<60) {     // 40 to 59
        println("Pass")
    }
    else if (marks in 0..<40) {      // 0 to 39
        println("Fail")
    }
    else {
        println("Invalid Marks! Please enter a number between 0 and 100.")
    }
}