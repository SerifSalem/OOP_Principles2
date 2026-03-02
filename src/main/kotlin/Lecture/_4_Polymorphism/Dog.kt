package Lecture._4_Polymorphism

class Dog(val name: String) : Animal() {

    override fun makeNoise() = "Woof!"
}