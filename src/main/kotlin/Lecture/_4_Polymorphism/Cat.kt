package Lecture._4_Polymorphism

// Cat is a subclass of Animal. It provides its own implementation of makeNoise().

class Cat(val name: String) : Animal() {

    // Concise function syntax. The return type is inferred automatically.
    override fun makeNoise() = "Meow!"
}