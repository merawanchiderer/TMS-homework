package lesson04.task2

/*Строка в ASCII-коды и обратно
Строку — в коды через пробел,
строку кодов — обратно в текст.
Циклы и методы String
«Hi» → «72 105» → «Hi»*/

fun main() {
    print("Enter string: ")
    val string = readln()
    var ascii = ""
    var newString = ""

    for (i in 0 until string.length) {
        ascii += string[i].code
        ascii += " "
    }
    println(ascii)

    var prevSpace = 0
    while (prevSpace != ascii.length) {
        val space = ascii.indexOf(" ", prevSpace)
        val symbol = ascii.substring(prevSpace, space)
        newString += Char(symbol.toInt())
        prevSpace = space + 1
    }
    print(newString)
}
