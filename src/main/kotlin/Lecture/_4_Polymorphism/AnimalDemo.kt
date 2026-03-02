package Lecture._4_Polymorphism

/* Demonstrating Polymorphism
 * A superclass reference (Animal) can point to subclass objects (Dog, Cat, Cow).
 */

fun main() {

    // We create a list of type Animal. But we store different subclasses inside it.
    val animals = mutableListOf<Animal>()

    animals.add(Dog("Fido"))
    animals.add(Cat("Clyde"))
    animals.add(Cow())

    /* Polymorphism happens here.
     * Even though 'animal' is of type Animal,
     * the overridden method in the correct subclass is executed at runtime.
     * This is called: Runtime Polymorphism (Dynamic Dispatch). */
    for (animal in animals) {
        println(animal.makeNoise())
    }
}