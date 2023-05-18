package at.ac.univie.hci.ProjectM3.model.artist

import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.user.User
import java.util.EnumMap

/**
 * Data class for an artist, as represented in the app
 * @author Philipp Steininger
 * @param name Artist name
 * @param profileImg Profile image of the artist
 * @param soundcloudPreviewLink Link to the song in the soundcloud preview
 * @param socialMediaLinks Link to the social media accounts of the artist
 *
 */
data class Artist(var name:String, val genres : MutableList<String>, var profileImg:Bitmap?, val soundcloudPreviewLink:String?, val socialMediaLinks:EnumMap<SocialMediaPlatform,String>)
