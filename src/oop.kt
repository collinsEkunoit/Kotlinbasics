class person(val jina: String,var age: Int ){
    fun  Introduce(){
        println("Hi, My name is $jina and iam $age years old")
    }
}
fun  main(args: Array<String>){
    val myobj=person(jina = "collins", age = 23)
    myobj.Introduce()
    val myobj2=person(jina = "jane", age = 32)
}