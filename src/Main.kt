// Eager filtering (default)
// -----------------------
// - filter runs immediately on the whole list.
// - A new list containing filtered items is created right away in memory.
// - Good for small or one-step operations, but creates extra lists if you chain operations!
fun eager() {
    val nums = listOf(1, 2, 3, 4, 5)
    val greaterThanTwo = nums.filter { it > 2 } // filter checks all elements now, result: [3, 4, 5]
    println(greaterThanTwo) // Output: [3, 4, 5]
}

// Lazy filtering (using sequences)
// -------------------------------
// - Converts the list to a Sequence, so operations are performed only as needed.
// - No list or result is truly created until you "consume" it, like with toList(), first(), etc.
// - Much more memory-efficient for large lists or long chains of operations, since it avoids making temporary lists.
fun lazy() {
    val nums = listOf(1, 2, 3, 4, 5)
    // asSequence() turns the list into a Sequence (lazy chain)
    // filter is NOT run yet!
    // toList() triggers all the work, and creates the final list only at this step
    val greaterThanTwo = nums.asSequence().filter { it > 2 }.toList()
    println(greaterThanTwo) // Output: [3, 4, 5]
}

fun main() {
    eager() // Shows eager, immediate result
    lazy()  // Shows lazy, sequence-based result
}
