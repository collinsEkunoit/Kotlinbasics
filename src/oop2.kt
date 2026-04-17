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