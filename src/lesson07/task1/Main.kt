package lesson07.task1

class User(
    var login: String,
    var email: String,
    private var password: String,
) {
    companion object {
        var totalUsers: Int = 0
            private set
    }

    init {
        totalUsers++
    }

    fun checkPassword(input: String): Boolean {
        return input == password
    }

    fun changePassword(oldPassword: String, newPassword: String): Boolean {
        if (!checkPassword(oldPassword) || newPassword.length < 6) {
            return false
        } else {
            password = newPassword
            return true
        }
    }

    override fun toString(): String {
        return "User(login='$login', email='$email')"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is User) return false
        return login == other.login
    }

    override fun hashCode(): Int {
        return login.hashCode()
    }
}

fun main() {
    val user = User("admin", "admin@example.com", "admin")
    println("check admin: ${user.checkPassword("admin")}")
    println("check 1234: ${user.checkPassword("1234")}")
    println("change (wrong old): ${user.changePassword("1234", "1234")}")
    println("change (short new): ${user.changePassword("admin", "1234")}")
    println("change (valid): ${user.changePassword("admin", "secret123")}")
    println("check secret123: ${user.checkPassword("secret123")}")
    println(user)

    val sameLoginUser = User("admin", "other@example.com", "qwerty")
    println("equals by login: ${user == sameLoginUser}")
    println("hashCode equal: ${user.hashCode() == sameLoginUser.hashCode()}")
    println("total users: ${User.totalUsers}")
}
