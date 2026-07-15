open class Animal{
    var isMammal = true
    var hasLimbs = true

}

class cow:Animal(){
    var hasHorns = true

    fun sound(){
        println("Moow! Moow! ")

    }

}

class cat :Animal(){
    fun sleep(){
        println("cat is sleeping")

    }


}

fun main() {
    var a = Animal()

    var c = cow()
    println(c.hasLimbs)
    c.sound()

    var ca  = cat()
}