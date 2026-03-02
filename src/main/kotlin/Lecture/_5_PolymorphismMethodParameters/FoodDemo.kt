package Lecture._5_PolymorphismMethodParameters

/* Demonstrates:
 * - Runtime Binding
 * - Polymorphism in method parameters
 */

fun main() {

    val oven = Oven()

    val f = Fish(3)        // 50 × 3 = 150
    val v = Vegetables(4)  // 10 × 4 = 40
    val c = Cake(2)        // 100 × 2 = 200

    println(oven.cook(f))
    println(oven.cook(v))
    println(oven.cook(c))
}