fun main() {
    //standard library functions - already exists

    var number = Math.sqrt(144.0)
    println("The square root number is $number")


    var results = Math.max(80, 78)
    println("The maximum value is $results")
    println()
    day()
    sum(5, 20)
    sum(30, 50)
}
//user - defined functions
fun day(){
    println("Today is Wednesday")

}
// parameters/variables and Arguments/values
fun sum(x: Int, y: Int){

    println(x + y)
}

