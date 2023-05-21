package at.ac.univie.hci.ProjectM3.model.login

import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import com.github.javafaker.Faker

object LoginData {
    var loginTable = HashMap<String, String>()
    val fakeGenerator = Faker()

    fun initialize() {
        for (user in AllSavedUsers.users.values)
            loginTable.put(user.username, fakeGenerator.lorem().characters(6))
    }
}
