package lesson05.task1

/*1. Максимум и минимум
Найдите максимальный и минимальный элементы
массива и их индексы*/
fun main() {
    println()
    println("Lesson 5 Task 1")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    println("Finding min and max using .min() and .max():")
    println("Min element: ${arr.min()}. Min element's index: ${arr.indexOf(arr.min())}.")
    println("Max element: ${arr.max()}. Max element's index: ${arr.indexOf(arr.max())}.")
    println()

    println("Finding min and max using .sortedArray():")
    val sortedArr = arr.sortedArray()
    println("Min element: ${sortedArr[0]}. Min element's index: ${arr.indexOf(sortedArr[0])}.")
    println("Max element: ${sortedArr.last()}. Max element's index: ${arr.indexOf(sortedArr.last())}.")
    println()

    println("Finding min and max using an algorithm:")
    var min = arr[0]
    var max = arr[0]
    var indexMin = 0
    var indexMax = 0

    for (i in arr.indices) {
        if (arr[i] < min) {
            min = arr[i]
            indexMin = i
        } else if (arr[i] > max) {
            max = arr[i]
            indexMax = i
        }
    }

    println("Min element: $min. Min element's index: $indexMin.")
    print("Max element: $max. Max element's index: $indexMax.")
    println()
}
