fun main() {

    var firstname = "Joseph"
    var lastname = "Gakuru"
    var school = "eMobilis"

    println(firstname[0])
    println(firstname.uppercase())
    println(lastname.lowercase())
    println(firstname + lastname) //string Concatenation
    println(firstname + " " + lastname)

    //string Interpolation
    println("My fullname is $firstname $lastname. I study at $school") //string interpolation
}