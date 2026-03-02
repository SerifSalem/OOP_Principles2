package Lecture._2_CollectionsAndLists

/* Collections in Kotlin
 * ----------------------
 * Kotlin provides different collection types such as:
 * - List        (ordered collection)
 * - Set         (no duplicates)
 * - Map         (key–value pairs)
 *
 * Collections can be:
 * - Immutable (read-only)
 * - Mutable   (can be changed)
 *
 * This example demonstrates an IMMUTABLE List.
 */

fun main() {

    /* listOf() creates an immutable List.
     * - Type: List<String>
     * - Once created, it CANNOT be modified.
     * - No add(), remove(), or clear() methods available.
     * This is more efficient and safer when the data should not change.
     */

    val peopleList = listOf(
        "Mark Cranshaw",
        "Rob Cooper",
        "Al Monger",
        "Mark Udall",
        "Margaret Jones"
    )

    /* We use a for/in loop to iterate (loop)
     * through each element in the list. */

    for (p in peopleList) {
        println("$p was formerly a member of staff.")
    }

    // The following will not compile because listOf() returns an immutable List.
    // peopleList.add("New Person")
}