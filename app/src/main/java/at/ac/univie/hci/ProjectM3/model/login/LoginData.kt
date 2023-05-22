package at.ac.univie.hci.ProjectM3.model.login

/**
 * @author Florian Hejze
 * */
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers

object LoginData {
    var loginTable = HashMap<String, String>()
    val pwds = mutableListOf<String>()

    init {
        pwds.add("lntovd")
        pwds.add("5cflhh")
        pwds.add("ox7dpu")
        pwds.add("3stg16")
    }

    fun initialize() {
        for ((user, password) in AllSavedUsers.users.values.zip(pwds))
            loginTable.put(user.username, password)
    }
}
