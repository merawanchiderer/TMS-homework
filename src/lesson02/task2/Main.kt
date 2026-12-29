package lesson02.task2

fun main() {
    println("Enter the student's score: ")
    val score = readln()

    val checkedScore = score.toIntOrNull()

    when (score.toInt()) {
        in 0..29 -> println("F")
        in 30..49 -> println("D")
        in 50..74 -> println("C")
        in 75..89 -> println("B")
        in 90..100 -> println("A")
        else -> println("Invalid input")
    }
}
