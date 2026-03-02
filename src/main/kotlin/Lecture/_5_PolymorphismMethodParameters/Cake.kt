package Lecture._5_PolymorphismMethodParameters

class Cake(wt: Int) : Food(wt) {

    // Cooking time = 100 × weight
    override fun getCookingTime() = 100 * weight
}