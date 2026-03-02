package Lecture._3_Aggregation

// Test class to demonstrate Aggregation in action.

fun main() {

    val shop = Shop("Cottage Stores")

    // Add products
    shop.addProduct(Product("Cheese", 1.99, 10))
    shop.addProduct(Product("Milk", 0.50, 20))
    shop.addProduct(Product("Bread", 1.19, 15))

    val testProducts = listOf("Cheese", "Spam")

    for (p in testProducts) {

        // If as an expression
        println(
            if (shop.sellProduct(p))
                "$p sold"
            else
                "$p could not be sold"
        )
    }
}