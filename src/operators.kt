import kotlin.math.PI

fun main() {
    //arithmetic operators
    var x = 300
    var y = 5

    println(x + y)
    println(x - y)
    println(x * y)
    println(x / y)
    println(x % y)

    //comperison oprators
    println(x < y)
    println(x > y)
    println(x <= y)
    println(x >= y)
    println(x == y)
    println(x != y)

    //assignment operator
    var number = 10
    println(number)

    number = 3
    println(number)

    //logical operator - &&, ||, !
    println( 400 > 200  &&  50 == 25)
    println( 400 > 200  ||  50 == 25)
    println( !(400 > 200  ||  50 == 25))
}