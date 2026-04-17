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