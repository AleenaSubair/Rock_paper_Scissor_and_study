data class Input(val input: Double)
{
    operator fun plus(other: Input)= this.input - other.input
}
fun main(){
    val a = Input(80.0)
    val b = Input(60.0)

    val res = a + b

    println(res)
}
