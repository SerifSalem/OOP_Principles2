package Lecture._1_CatRevisionAndSoC

/* This version is IDEAL. The class handles logic only.
 * The application handles presentation. */

class CatIdeal(var weight: Int) {

    fun eat(amount: Int): Boolean {
        // Business logic ONLY
        return if (weight + amount <= 20) {
            weight += amount
            true    // Success
        } else {
            false   // Failure
        }
    }
}

fun main() {
    val cat = CatIdeal(15)
    // The application decides how to present the result.
    val result = cat.eat(7)
    if (result) {
        println("Cat ate food successfully.")
    } else {
        println("Cat cannot eat that amount of food.")
    }

    println("Current weight: ${cat.weight}")
}

/* Separation of Concerns (SoC)
Each part of the program should handle one responsibility only.
- The Cat class → handles rules (weight limit logic)
- The main() function / application layer → handles output
 */