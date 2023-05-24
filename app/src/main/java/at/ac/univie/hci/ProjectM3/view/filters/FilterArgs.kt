package at.ac.univie.hci.ProjectM3.view.filters

import java.time.LocalDateTime
import java.util.logging.Filter


/**
 * @author David Wild
 * Object used for saving the filter settings
 */
object FilterArgs {
    object FilterConsts {
        const val SALARY_LOW_LIMIT = 0.0
        const val SALARY_HIGH_LIMIT = 100000.0
        val GENRES = listOf("Rock", "Pop", "Jazz", "Classic", "Techno", "Raggae", "Psytrance", "Drum and Bass", "Country", "Hip Hop")
    }

    var salary_low_limit: Double = FilterConsts.SALARY_LOW_LIMIT
    var salary_high_limit: Double = FilterConsts.SALARY_HIGH_LIMIT
    var begin: LocalDateTime = LocalDateTime.of(2023, 1, 1, 0, 0)
    var end: LocalDateTime = LocalDateTime.of(2030, 1, 1, 0, 0)
    var genreTagsAllSelected = true
    var genreTags: MutableMap<String, Boolean> = FilterConsts.GENRES.associateWith { false } .toMutableMap()
}