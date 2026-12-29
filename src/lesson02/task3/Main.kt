package lesson02.task3

fun main() {
    print("Enter N: ")
    val n = readln();

    val N = n.toIntOrNull()

    if (N != null) {
        for (i in 1..10) {
            println("$N * $i = ${N * i}")
        }
    } else {
        println("Invalid input")
    }
}
