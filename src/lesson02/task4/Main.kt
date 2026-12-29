package lesson02.task4

fun main() {
    print("Enter N: ");
    val n = readln()

    val N = n.toIntOrNull() ?: 0

    if (N <= 0) {
        println("Invalid input")
        return
    }

    var currentFibonacci = 1
    var previousFibonacci = 0

    if (N <= 2) {
        println(N - 1)
    } else {
        for (i in 3..N) {
            val temp = currentFibonacci + previousFibonacci
            previousFibonacci = currentFibonacci
            currentFibonacci = temp
            // println("$i: $currentFibonacci")
        }
        println(currentFibonacci)
    }
}
