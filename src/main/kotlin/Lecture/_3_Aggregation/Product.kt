package Lecture._3_Aggregation

/* Product represents a single item in stock.
 * It contains its own business logic (e.g. selling). */

class Product(val name: String,var price: Double,var quantityInStock: Int) {

    override fun toString(): String {
        return "Name=$name, Price=$price, Quantity in stock=$quantityInStock"
    }

    // Attempts to sell one unit. Returns true if successful, false otherwise.

    // No println() here — we return a Boolean to keep logic separate from presentation.
    fun sell(): Boolean {
        return if (quantityInStock > 0) {
            quantityInStock--
            true
        } else {
            false
        }
    }
}