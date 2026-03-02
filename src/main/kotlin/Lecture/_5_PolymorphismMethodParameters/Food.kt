package Lecture._5_PolymorphismMethodParameters

/* Abstract superclass.
 * Runtime binding works because we reference subclass objects using a superclass type.
 */

abstract class Food(protected val weight: Int) {

    // Each subclass must define its own cooking time calculation.
    abstract fun getCookingTime(): Int
}