import java.util.Scanner

// datatypes.kt

fun main(arg:Array<String>){
    var my_string: String ="kotlin"
    val my_int: Int = 42
    val my_double: Double = 3.14
    val my_booleans: Boolean = true
    val my_char: Char = 'A'

    println("Strings:$my_string")
    println("Int: $my_int")
    println("Double :$my_double")
    println("Booleans: $my_booleans")
    println("Char: $my_char")
  }

    // Arrays.kt
    fun main(args: Array<String>){
        var myarr=arrayOf("kenya","Tanzania","Uganda","Somalia","Ethiopia")
        println(message = " I was born in ${myarr[0]}")
        var mynum=arrayOf(4,12,8,0,32)

        //  range in kotlin
        println("number range")
        for (num in 1..5){
            println(num)
        }
        println("character range :")
        for (chr in 'a' ..'z')
            println(chr)
    }

    // concepulation.kt
    fun main(args: Array<String>) {
        val firsname="collins"
        val lastname="Nyakundi"
        println("my name is $firsname $lastname")
        val num1=34
        val num2=22
        println("the sum of $num1 and num2 is ${num2+num1}")
        println("the product of $num1 and num2 is ${num2*num1}")
        println("the difference of $num1 and num2 is ${num1-num2}")
        println("the quotient of $num1 and num2 is ${num1/num2}")
        println("the modulus of $num1 and num2 is ${num1/num2}")
        println("the LCM of $num1 and num2 is ${num1/num2}")
        println("the GCD of $num1 and num2 is ${num1/num2}")

    }
    // typecasting
    var num3=56.53
//    var num4=num3.toInt()


    // changing variable
    fun main(arg: Array<String>){
        val num:Int=10
        val numDouble: Double=num.toDouble()
    }

    // control statament.kt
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

    //function.kt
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

    //ifelsestatement.kt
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

    // inheritance
    open class Animals{
        fun eat(){
            println("This animal eats food")
        }
    }
    class cat:Animals(){
        fun meow(){
            println("Cats Meow")
        }
    }
    fun main(args: Array<String>){
        val cat1=cat()
        cat1.eat()
        val cat2=cat()
        cat2.meow()
    }

    // inputoutput.kt

    fun main(args:Array<String>){
        println("enter your name")
        val name=readlnOrNull()
        println("hello $name")
    }

    // largenumber.kt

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

    //  OOP.kt
    fun main(args: Array<String>) {
        var num=5

        while (num<10){
            print(num)
            num++

        }
        val names=arrayOf("Collins"," Eric","mercy","Anne")
        for(n in names){
            print(n)
        }

    }
// oop.kt 002
open class Mzazi {
    val dad = "likes watching football"
    val mum = "likes going shopping"
}

    class Boy : Mzazi() {
        fun boys() {
            println("The boy: $dad")
        }
    }

    class Girl : Mzazi() {
        fun girl() {
            println("The girl: $mum")
        }
    }

    fun main() {
        val mvulana = Boy()
        mvulana.boys()

        val msichana = Girl()
        msichana.girl()
    }

    // simple calculator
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

// variable
fun main(args:Array<String>){

    val school="emobilis"
    println("i study coding at $school")
}
