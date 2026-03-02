package Lecture._4_Polymorphism

/* Animal is an ABSTRACT superclass. Abstract means:
 * - You cannot create an Animal directly.
 * - It acts as a template for subclasses. */

abstract class Animal {

    // Abstract method. Subclasses MUST override this.
    abstract fun makeNoise(): String
}