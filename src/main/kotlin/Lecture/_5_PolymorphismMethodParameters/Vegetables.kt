package Lecture._5_PolymorphismMethodParameters

class Vegetables(wt: Int) : Food(wt) {

    // Cooking time = 10 × weight
    override fun getCookingTime() = 10 * weight
}