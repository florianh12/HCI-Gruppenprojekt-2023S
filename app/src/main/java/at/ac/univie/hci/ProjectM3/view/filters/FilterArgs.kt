package at.ac.univie.hci.ProjectM3.view.filters

import java.time.LocalDateTime


object FilterArgs {
    object FilterConsts {
        const val SALARY_LOW_LIMIT = 0.0
        const val SALARY_HIGH_LIMIT = 100000.0
        val GENRES = listOf("Rock", "Pop", "Techno", "Jazz", "DnB", "Klassik")
    }

    var salary_low_limit: Double = FilterConsts.SALARY_LOW_LIMIT
    var salary_high_limit: Double = FilterConsts.SALARY_HIGH_LIMIT
    var begin: LocalDateTime = LocalDateTime.of(2023, 1, 1, 0, 0)
    var end: LocalDateTime = LocalDateTime.of(2030, 1, 1, 0, 0)
    var genreTags: List<String> = listOf()
}