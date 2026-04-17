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