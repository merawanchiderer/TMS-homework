package lesson05.task2

/*2. Чётные и нечётные
Посчитайте, сколько в массиве чётных и сколько
нечётных чисел*/
fun main() {
    println()
    println("Lesson 5 Task 2")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    var even = 0
    var odd = 0
    for (x in arr) if (x % 2 == 0) even++ else odd++
    println("Number of even numbers in array: ${even}.")
    println("Number of odd numbers in array: ${odd}.")
}
