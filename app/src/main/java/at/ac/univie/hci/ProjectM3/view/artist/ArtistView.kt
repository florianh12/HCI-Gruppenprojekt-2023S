package at.ac.univie.hci.ProjectM3.view.artist

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.webkit.WebView
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.artist.SocialMediaPlatform


class ArtistView(context: Context, attrs: AttributeSet) : CardView(context, attrs) {
    var profilePicture: ImageView
    var artistName: TextView
    var artistGenres: TextView
    var soundcloudPreview: WebView
    var soundcloudLink: ImageButton
    var spotifyLink: ImageButton
    var youtubeLink: ImageButton
    var instagramLink: ImageButton
    var facebookLink: ImageButton

    init {
        LayoutInflater.from(context).inflate(R.layout.artist_card_view, this, true)
        profilePicture = findViewById(R.id.profilePictureView)
        artistName = findViewById(R.id.artistName)
        artistGenres = findViewById(R.id.artistGenres)
        soundcloudPreview = findViewById(R.id.soundcloudWebView)
        soundcloudLink = findViewById(R.id.soundcloudLink)
        spotifyLink = findViewById(R.id.spotifyLink)
        youtubeLink = findViewById(R.id.youtubeLink)
        instagramLink = findViewById(R.id.instagramLink)
        facebookLink = findViewById(R.id.facebookLink)
    }

    fun setArtist(artist: Artist) {
        artist.profileImg?.let { profilePicture.setImageBitmap(artist.profileImg) }
        artistName.text = artist.name
        artistGenres.text = artist.genres.joinToString(separator = "/")

        artist.soundcloudPreviewLink?.let {
            val html =
                "<!DOCTYPE html><html> <head> <meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"target-densitydpi=high-dpi\" /> <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"> <link rel=\"stylesheet\" media=\"screen and (-webkit-device-pixel-ratio:1.5)\" href=\"hdpi.css\" /></head> <body style=\"background:black;margin:0 0 0 0; padding:0 0 0 0;\"> <iframe id=\"sc-widget " +
                        "\" width=\"100%\" height=\"50%\"" +
                        " src=\"https://w.soundcloud.com/player/?url=" + artist.soundcloudPreviewLink + "color=ff5500&amp;auto_play=false&amp;hide_related=false&amp;show_comments=true&amp;show_user=true&amp;show_reposts=false\" frameborder=\"no\" scrolling=\"no\"></iframe>" +
                        "<script src=\"https://w.soundcloud.com/player/api.js\" type=\"text/javascript\"></script> </body> </html> "
            soundcloudPreview.visibility = View.VISIBLE
            soundcloudPreview.settings.javaScriptEnabled = true
            soundcloudPreview.settings.loadWithOverviewMode = true
            soundcloudPreview.settings.useWideViewPort = true
            soundcloudPreview.settings.mediaPlaybackRequiresUserGesture = false
            soundcloudPreview.loadDataWithBaseURL("", html, "text/html", "UTF-8", "")
        } ?: run {
            soundcloudPreview.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD]?.let {
            soundcloudLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            soundcloudLink.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY]?.let {
            spotifyLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            spotifyLink.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE]?.let {
            youtubeLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            youtubeLink.visibility = View.GONE
        }
        artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM]?.let {
            instagramLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            instagramLink.visibility = View.GONE
        }
        artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK]?.let {
            facebookLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            facebookLink.visibility = View.GONE
        }

    }

    /**
     * Go to the given URL. Used for the social media links
     * @param url Web URL of the social media platform
     */
    private fun goToURL(url: String) {
        val uri = Uri.parse(url)
        val intent = Intent(Intent.ACTION_VIEW, uri)
        context.startActivity(intent)
    }
}