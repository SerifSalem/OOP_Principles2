package Lecture._1_CatRevisionAndSoC

/* This version is NOT ideal.
 * The class is tightly coupled to console output. */

class CatNotIdeal(var weight: Int) {

    fun eat(amount: Int) {
        // Business logic mixed with presentation (BAD DESIGN)

        if (weight + amount <= 20) {
            weight += amount
            println("Cat ate food.")   // Direct console output (Avoid this style)
        } else {
            println("Cat cannot eat food.")  // Direct console output (Avoid this style)
        }
    }
}

fun main() {
    val cat = CatNotIdeal(15)

    // The Cat class forces console output. This would NOT work well in:
    // - GUI applications
    // - Android apps
    // - Web applications

    cat.eat(3)
}