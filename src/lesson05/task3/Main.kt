package lesson05.task3

/*3. Реверс массива
Разверните массив на месте, без второго массива,
и выведите результат*/
fun main() {
    println()
    println("Lesson 5 Task 3")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    for (i in 0 until arr.size / 2) {
        val tempIndex = arr.size - i - 1
        val tempElement = arr[tempIndex]
        arr[tempIndex] = arr[i]
        arr[i] = tempElement
    }
    println("Reversed array: ${arr.contentToString()}.")
}
