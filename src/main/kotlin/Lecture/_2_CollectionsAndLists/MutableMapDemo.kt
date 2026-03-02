package Lecture._2_CollectionsAndLists

/* The Map in Kotlin
 * -----------------
 * A Map stores data in key–value pairs. Similar to:
 * - HashMap in Java
 * - Dictionary in Python
 * - Associative array in PHP */

/* Unlike a List, a Map is indexed using KEYS (not numbers).
 * Keys can be Strings, Ints, etc., but all keys must be the same type.
 * All values must also be the same type. */

fun main() {
    /* Creating a MutableMap
     * ---------------------
     * mutableMapOf() creates a map that can be modified.
     * Syntax: "key" to "value"
     * Here both keys and values are of type String. */

    val olympus = mutableMapOf(
        "name" to "Mount Olympus",
        "height" to "2917m",
        "country" to "Greece"
    )

    /* We use square bracket syntax, map["key"]
     * This retrieves the value associated with that key. */

    println(
        "Name: ${olympus["name"]}, " +
                "height: ${olympus["height"]}, " +
                "highest in: ${olympus["country"]}"
    )

    // We can add new entries using: map["newKey"] = "newValue"
    olympus["comment"] = "Legendary home of the gods."

    println(olympus["comment"])
}