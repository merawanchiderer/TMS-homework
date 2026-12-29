package lesson06.task2

/*2. Частотная сортировка
Отсортируйте по частоте появления, по убыванию. При равной частоте — по возрастанию значения
[4, 5, 6, 5, 4, 3] → [4, 4, 5, 5, 3, 6]*/
fun main() {
    println()
    println("lesson 6 Task 2")
    print("Enter array: ")
    val arr = readln().trim().split(" ").map { it.toInt() }.toIntArray()
    println()

    arr.sort()
    val unique = IntArray(arr.size)
    unique[0] = arr[0]
    val count = IntArray(arr.size)
    count[0] = 1
    var numOfUnique = 1

    // заполняю массивы unique, count
    for (i in 1 until arr.size) {
        if (arr[i] != arr[i - 1]) {
            unique[numOfUnique] = arr[i]
            count[numOfUnique] = 1
            numOfUnique++
        } else {
            count[numOfUnique - 1]++
        }
    }

    // сортирую count и параллельно меняю unique
    for (i in 0 until numOfUnique - 1) {
        for (j in 0 until numOfUnique - 1 - i) {
            if (count[j] < count[j + 1] || (count[j] == count[j + 1] && unique[j] > unique[j + 1])) {
                val tempCount = count[j]
                count[j] = count[j + 1]
                count[j + 1] = tempCount

                val tempUnique = unique[j]
                unique[j] = unique[j + 1]
                unique[j + 1] = tempUnique
            }
        }
    }

    // собираю ответ
    val result = IntArray(arr.size)
    var k = 0
    for (i in 0 until numOfUnique) {
        for (c in 0 until count[i]) {
            result[k] = unique[i]
            k++
        }
    }
    println(result.contentToString())
}
