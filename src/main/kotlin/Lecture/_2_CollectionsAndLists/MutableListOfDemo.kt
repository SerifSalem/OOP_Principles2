package Lecture._2_CollectionsAndLists

/* Creating a Mutable List in Kotlin
 * ----------------------------------
 * A MutableList allows us to add, remove, or modify elements. */

fun main() {

    /* mutableListOf() creates a MutableList.
     * Unlike listOf(), this list CAN be modified.
     * The type inferred here is: MutableList<String> */

    val peopleList = mutableListOf(
        "Mark Cranshaw",
        "Rob Cooper",
        "Al Monger",
        "Mark Udall",
        "Margaret Jones"
    )

    /* We can add new elements using add().
     * This is possible because this is a MutableList. */

    peopleList.add("Roger Forster")

    /* Notice that peopleList is declared as val, NOT var.
     * val means the REFERENCE cannot change.
     * It does NOT mean the object itself cannot change.
     * The list object remains the same in memory, but its contents are modified. */

    // Assigning a completely new list using same reference will not compile.
    // peopleList = mutableListOf("New Person")  // Not allowed

    for (p in peopleList) {
        println("$p was formerly a member of staff.")
    }

    /* Creating an EMPTY mutable list
     * --------------------------------
     * We must specify the type explicitly using angle brackets. */

    val emptyList = mutableListOf<String>()
    emptyList.add("Serif QAHE")

    println("Empty list now contains: $emptyList")
}