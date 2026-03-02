package Lecture._3_Aggregation

/* Shop aggregates Product objects (Shop has a collection of Products)
 * This is Aggregation because: Products can exist independently of Shop. */

class Shop(val name: String) {

    // Encapsulation: the list is private
    private val products = mutableListOf<Product>()

    // Adds a product to the shop.
    fun addProduct(p: Product) {
        products.add(p)
    }

    /* Searches for a product by name.
     * Returns Product? because it may return null. */
    fun searchForProduct(searchName: String): Product? {
        for (currentProduct in products) {
            if (currentProduct.name == searchName) {
                return currentProduct
            }
        }
        return null
    }

    /* Attempts to sell a product by name.
     * Demonstrates:
     * - Safe call operator (?.)
     * - Elvis operator (?:) */
    fun sellProduct(productName: String): Boolean {

        val p = searchForProduct(productName)

        // If p is null → return false
        // If p is not null → return result of sell()
        return p?.sell() ?: false
    }
}