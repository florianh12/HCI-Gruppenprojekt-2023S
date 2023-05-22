package at.ac.univie.hci.ProjectM3.view.artist

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import androidx.cardview.widget.CardView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.databinding.ArtistCardViewBinding
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.artist.SocialMediaPlatform
import kotlin.properties.Delegates


class ArtistView(context: Context, attrs: AttributeSet) : CardView(context, attrs) {
    private var binding: ArtistCardViewBinding
    private var showEdit by Delegates.notNull<Boolean>()

    init {
        binding = ArtistCardViewBinding.inflate(LayoutInflater.from(context), this, true)

        context.theme.obtainStyledAttributes(
            attrs,
            R.styleable.ArtistView,
            0, 0
        ).apply {
            try {
                showEdit = getBoolean(R.styleable.ArtistView_showEdit, false)
            } finally {
                recycle()
            }
        }

        if (showEdit) {
            binding.editImage.visibility = View.VISIBLE
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    fun setArtist(artist: Artist) {
        if (showEdit) {
            binding.editImage.setOnClickListener {
                ImagePickActivityHolder.pickListener = object : ImagePickListener {
                    override fun imageSelected() {
                        artist.profileImg = ImagePickActivityHolder.image
                        artist.profileImg?.let {
                            binding.profilePictureView.setImageBitmap(artist.profileImg); binding.profilePictureView.postInvalidate()
                        }
                    }
                }
                val intent =
                    Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                ImagePickActivityHolder.resultLauncher.launch(intent)
            }

        }

        artist.profileImg?.let { binding.profilePictureView.setImageBitmap(artist.profileImg) }
        binding.artistName.text = artist.name
        binding.artistGenres.text = artist.genres.joinToString(separator = "/")

        artist.soundcloudPreviewLink?.let {
            val html =
                "<!DOCTYPE html><html> <head> <meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"target-densitydpi=high-dpi\" /> <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"> <link rel=\"stylesheet\" media=\"screen and (-webkit-device-pixel-ratio:1.5)\" href=\"hdpi.css\" /></head> <body style=\"background:black;margin:0 0 0 0; padding:0 0 0 0;\"> <iframe id=\"sc-widget " +
                        "\" width=\"100%\" height=\"50%\"" +
                        " src=\"https://w.soundcloud.com/player/?url=" + artist.soundcloudPreviewLink + "color=ff5500&amp;auto_play=false&amp;hide_related=false&amp;show_comments=true&amp;show_user=true&amp;show_reposts=false\" frameborder=\"no\" scrolling=\"no\"></iframe>" +
                        "<script src=\"https://w.soundcloud.com/player/api.js\" type=\"text/javascript\"></script> </body> </html> "
            binding.soundcloudWebView.visibility = View.VISIBLE
            binding.soundcloudWebView.settings.javaScriptEnabled = true
            binding.soundcloudWebView.settings.loadWithOverviewMode = true
            binding.soundcloudWebView.settings.useWideViewPort = true
            binding.soundcloudWebView.settings.mediaPlaybackRequiresUserGesture = false
            binding.soundcloudWebView.loadDataWithBaseURL("", html, "text/html", "UTF-8", "")
        } ?: run {
            binding.soundcloudWebView.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD]?.let {
            binding.soundcloudLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            binding.soundcloudLink.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY]?.let {
            binding.spotifyLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            binding.spotifyLink.visibility = View.GONE
        }

        artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE]?.let {
            binding.youtubeLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            binding.youtubeLink.visibility = View.GONE
        }
        artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM]?.let {
            binding.instagramLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            binding.instagramLink.visibility = View.GONE
        }
        artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK]?.let {
            binding.facebookLink.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK]!!)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            binding.facebookLink.visibility = View.GONE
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