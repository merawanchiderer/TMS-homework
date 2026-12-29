package lesson05.task4

/*4*. Массив-палиндром
Проверьте, читается ли массив одинаково с обеих сторон*/
fun main() {
    println()
    println("Lesson 5 Task 4")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    var palindrome = true
    for (i in 0 until arr.size / 2) {
        if (arr[i] != arr[arr.size - i - 1]) {
            palindrome = false
            break
        }
    }
    println(
        if (palindrome) "The array is a palindrome."
        else "The array isn't a palindrome."
    )
}
