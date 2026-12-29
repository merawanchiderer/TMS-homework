package lesson06.task1

/*1. Отрицательные вперёд
Переставьте отрицательные числа перед неотрицательными, сохраняя порядок внутри каждой группы
[4, -3, 2, -1, 0, -5] → [-3, -1, -5, 4, 2, 0]*/
fun main() {
    println()
    println("lesson 6 Task 1")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    val newArr = IntArray(arr.size)
    var newIndex = 0
    for (x in arr) {
        if (x < 0) {
            newArr[newIndex] = x
            newIndex++
        }
    }

    for (x in arr) {
        if (x >= 0) {
            newArr[newIndex] = x
            newIndex++
        }
    }
    println("Sorted array: ${newArr.contentToString()}.")
    println("The complexity of the algorithm in Big O notation: O(n).")
}
