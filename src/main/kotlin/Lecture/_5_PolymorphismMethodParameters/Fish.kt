package Lecture._5_PolymorphismMethodParameters

class Fish(wt: Int) : Food(wt) {

    // Cooking time = 50 × weight
    override fun getCookingTime() = 50 * weight
}