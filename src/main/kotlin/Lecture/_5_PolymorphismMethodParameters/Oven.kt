package Lecture._5_PolymorphismMethodParameters

/* Demonstrates polymorphism in method parameters.
 * The parameter type is Food (superclass), but we can pass any subclass of Food.
 */

class Oven {

    fun cook(f: Food): String {
        /* Runtime Binding happens here.
         * The compiler does NOT know whether f is Fish, Vegetables, or Cake.
         * The decision is made at runtime.
         */
        val n = f.getCookingTime()

        return "Cooking for $n minutes."
    }
}