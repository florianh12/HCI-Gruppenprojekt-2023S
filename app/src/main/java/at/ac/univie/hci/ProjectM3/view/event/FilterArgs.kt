package at.ac.univie.hci.ProjectM3.view.event

import java.time.LocalDateTime

object FilterConsts {
    const val SALARY_LOW_LIMIT = 0
    const val SALARY_HIGH_LIMIT = 100000
    val GENRES = listOf("Rock", "Pop", "Techno", "Jazz", "DnB", "Klassik")
}
data class FilterArgs(
    val salary_low_limit: Int = FilterConsts.SALARY_LOW_LIMIT,
    val salary_high_limit: Int = FilterConsts.SALARY_HIGH_LIMIT,
    val begin: LocalDateTime = LocalDateTime.now(),
    val end: LocalDateTime = LocalDateTime.MAX,
    val genreTags: List<String> = listOf(),
)