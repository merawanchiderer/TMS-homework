package lesson04.task1

/*Переворот слов (без массивов)
Программа принимает строку и переставляет слова в обратном порядке.
Только методы String и StringBuilder
«Я люблю Kotlin» → «Kotlin люблю Я»*/

fun main() {
    print("Enter string: ")
    val string = readln().trim()
    val sb = StringBuilder(string)
    val ssb = StringBuilder()

    while (sb.isNotEmpty()) {
        val lastSpace = sb.lastIndexOf(" ")
        if (lastSpace == -1) {
            ssb.append(sb)
            sb.clear()
        } else {
            val word = sb.substring(lastSpace + 1)
            ssb.append(word).append(" ")
            sb.delete(lastSpace, lastSpace + word.length + 1)
        }
    }

    print(ssb)
}
