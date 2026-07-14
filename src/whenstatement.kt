fun main() {
    var day = 1


    var dayofweek = when(day){

        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"

        else -> "invalid day of week"

    }
    println("Today is $dayofweek")

    


}