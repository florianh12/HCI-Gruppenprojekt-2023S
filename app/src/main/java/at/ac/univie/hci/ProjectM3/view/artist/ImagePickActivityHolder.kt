package at.ac.univie.hci.ProjectM3.view.artist

import android.content.Intent
import android.graphics.Bitmap
import androidx.activity.result.ActivityResultLauncher

/**
 * Holder object for the activity launcher to select a new profile picture
 * Shitty workaround, because Fragments cannot get the result from Activities
 * @author Steininger Philipp
 */
object ImagePickActivityHolder {
    var pickListener: ImagePickListener? = null
    lateinit var resultLauncher: ActivityResultLauncher<Intent>
    var image: Bitmap? = null
        set(value) {
            field = value
            pickListener?.imageSelected()
        }

}