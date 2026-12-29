package lesson07.task2

class Student(
    val name: String,
    private val maxNumOfGrades: Int = 3
) {
    private var grades = IntArray(maxNumOfGrades)
    private var numOfGrades = 0

    fun addGrade(grade: Int): Boolean {
        if (numOfGrades >= maxNumOfGrades || grade !in 0..10) {
            return false
        } else {
            grades[numOfGrades] = grade
            numOfGrades++
            return true
        }
    }

    fun average(): Double {
        if (numOfGrades == 0) {
            return 0.0
        } else {
            var sum = 0
            for (i in 0 until numOfGrades) {
                sum += grades[i]
            }
            return sum / numOfGrades.toDouble()
        }
    }
}

class Group(
    val title: String,
    val students: Array<Student>
) {
    fun best(): Student? {
        if (students.isEmpty()) return null
        var bestStudent = students[0]
        for (student in students) {
            if (student.average() > bestStudent.average()) bestStudent = student
        }
        return bestStudent
    }
}

fun main() {
    val student1 = Student("John")
    student1.addGrade(100)
    student1.addGrade(10)
    student1.addGrade(8)

    val student2 = Student("Mark")
    student2.addGrade(7)
    student2.addGrade(6)

    val group1 = Group("Group 1", students = arrayOf(student1, student2))
    println(group1.best()?.name)
}
