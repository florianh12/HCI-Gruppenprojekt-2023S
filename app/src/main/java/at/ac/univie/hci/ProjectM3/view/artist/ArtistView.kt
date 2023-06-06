package at.ac.univie.hci.ProjectM3.view.artist

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.databinding.ArtistCardViewBinding
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.artist.ArtistGenreAdapter
import at.ac.univie.hci.ProjectM3.model.artist.SocialMediaPlatform
import at.ac.univie.hci.ProjectM3.view.filters.FilterArgs
import kotlin.properties.Delegates

/**
 * Reuseable view for the artist profile
 * Uses the attribute showEdit, to determine, if the content is editable
 * @author Steininger Philipp
 */
class ArtistView(context: Context, attrs: AttributeSet) : CardView(context, attrs) {
    private var binding: ArtistCardViewBinding
    private var showEdit by Delegates.notNull<Boolean>()

    init {
        binding = ArtistCardViewBinding.inflate(LayoutInflater.from(context), this, true)

        // Retrieve the attribute showEdit from the styled attributes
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

        // If the view is editable, make all relevant components visible. Normally they are gone
        if (showEdit) {
            binding.editImage.visibility = View.VISIBLE
            binding.editArtistName.visibility = View.VISIBLE
            binding.editGenres.visibility = View.VISIBLE
            binding.editSoundcloud.visibility = View.VISIBLE
            binding.editSocialsButton.visibility = View.VISIBLE
        }
    }

    /**
     * Set the artist from outside of the view
     */
    @SuppressLint("SetJavaScriptEnabled")
    fun setArtist(artist: Artist) {
        if (showEdit) {
            setupEditableComponents(artist)
        }

        artist.profileImg?.let { binding.profilePictureView.setImageBitmap(artist.profileImg) }

        binding.artistName.setText(artist.name, TextView.BufferType.EDITABLE)

        binding.artistGenres.text = artist.genres.joinToString(separator = "/")

        artist.soundcloudPreviewLink?.let {
            setSoundCloudLink(artist.soundcloudPreviewLink!!)
        } ?: run {
            if (!showEdit) {
                binding.soundcloudWebView.visibility = View.GONE
            }
        }
        binding.soundcloudWebView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                //Hacky way to resize the layout to wrap the web view, which does not work,
                // because content is loaded after initialization of android view
                binding.layoutSoundcloud.requestLayout()
            }
        }
        // Setup all buttons for the social media links
        setupSocialMediaLink(
            artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD],
            binding.soundcloudLink
        )
        setupSocialMediaLink(
            artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY],
            binding.spotifyLink
        )
        setupSocialMediaLink(
            artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE],
            binding.youtubeLink
        )
        setupSocialMediaLink(
            artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM],
            binding.instagramLink
        )
        setupSocialMediaLink(
            artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK],
            binding.facebookLink
        )
    }

    /**
     * Set all the event listeners for the edit functionality
     * Requires the artist, so it can only be done, when the artist is set
     */
    private fun setupEditableComponents(artist: Artist) {
        //Setup the event listeners for the edit of the profile image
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

        //Setup the event listeners for the edit of the artist name
        binding.editArtistName.setOnClickListener {
            binding.artistName.clearFocus()
            binding.artistName.isFocusableInTouchMode =
                !binding.artistName.isFocusableInTouchMode
            if (binding.artistName.isFocusableInTouchMode) {
                binding.artistName.setSelection(0)
                binding.artistName.requestFocus()
                binding.artistName.setBackgroundResource(
                    android.R.drawable.editbox_background
                )
            } else {
                binding.artistName.setBackgroundResource(
                    R.drawable.transparent
                )
            }
        }
        binding.artistName.addTextChangedListener {
            artist.name = it.toString()
        }

        //Setup the event listeners for the selection of the artist genres
        binding.editGenres.setOnClickListener {
            if (binding.genreSelection.visibility == View.GONE) {
                binding.genreSelection.visibility = View.VISIBLE
            } else {
                binding.genreSelection.visibility = View.GONE
                artist.genres =
                    (binding.genreSelection.adapter as ArtistGenreAdapter).artistGenres.filterValues { it }.keys.toMutableList()
                binding.artistGenres.text = artist.genres.joinToString(separator = "/")

            }
        }
        binding.genreSelection.adapter =
            ArtistGenreAdapter(LinkedHashMap(FilterArgs.FilterConsts.GENRES.associateWith {
                artist.genres.contains(
                    it
                )
            }))
        binding.genreSelection.layoutManager = LinearLayoutManager(context)

        //Setup the event listeners for the edit of the soundcloud preview
        binding.editSoundcloud.setOnClickListener {
            if (binding.editSoundcloudBox.visibility == GONE) {
                binding.editSoundcloudBox.visibility = VISIBLE
                if (artist.soundcloudPreviewLink != null)
                    binding.soundcloudEdit.setText(
                        artist.soundcloudPreviewLink!!.removePrefix("https%3A//api.soundcloud.com/tracks/"),
                        TextView.BufferType.EDITABLE
                    )
            } else {
                binding.editSoundcloudBox.visibility = GONE
            }
        }
        binding.confirmSCEdit.setOnClickListener {
            val fullLink =
                binding.lblSoundCloud.text.toString() + binding.soundcloudEdit.text.toString()
            artist.soundcloudPreviewLink = fullLink
            setSoundCloudLink(fullLink)
            binding.editSoundcloudBox.visibility = GONE
        }

        //Setup the event listeners for the edit of the social buttons
        binding.editSocialsButton.setOnClickListener {
            if (binding.editSocialsLayout.visibility == View.GONE) {
                binding.editSocialsLayout.visibility = View.VISIBLE
                binding.soundcloudLinkEdit.setText(artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD])
                binding.spotifyEdit.setText(artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY])
                binding.youtubeEdit.setText(artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE])
                binding.instagramEdit.setText(artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM])
                binding.facebookEdit.setText(artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK])
            } else {
                binding.editSocialsLayout.visibility = View.GONE
            }
        }
        binding.confirmSCLEdit.setOnClickListener {
            artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD] =
                binding.soundcloudLinkEdit.text.toString()
            setupSocialMediaLink(
                artist.socialMediaLinks[SocialMediaPlatform.SOUNDCLOUD],
                binding.soundcloudLink
            )
        }
        binding.confirmSpotifyEdit.setOnClickListener {
            artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY] =
                binding.spotifyEdit.text.toString()
            setupSocialMediaLink(
                artist.socialMediaLinks[SocialMediaPlatform.SPOTIFY],
                binding.spotifyLink
            )
        }
        binding.confirmYoutubeEdit.setOnClickListener {
            artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE] =
                binding.youtubeEdit.text.toString()
            setupSocialMediaLink(
                artist.socialMediaLinks[SocialMediaPlatform.YOUTUBE],
                binding.youtubeLink
            )
        }
        binding.confirmInstagramEdit.setOnClickListener {
            artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM] =
                binding.instagramEdit.text.toString()
            setupSocialMediaLink(
                artist.socialMediaLinks[SocialMediaPlatform.INSTAGRAM],
                binding.instagramLink
            )
        }
        binding.confirmFacebookEdit.setOnClickListener {
            artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK] =
                binding.facebookEdit.text.toString()
            setupSocialMediaLink(
                artist.socialMediaLinks[SocialMediaPlatform.FACEBOOK],
                binding.facebookLink
            )
        }
    }

    /**
     * Setup the webview for soundcloud
     */
    @SuppressLint("SetJavaScriptEnabled")
    private fun setSoundCloudLink(link: String) {
        val html =
            "<!DOCTYPE html><html> <head> <meta charset=\"UTF-8\"><meta name=\"viewport\" " +
                    "content=\"target-densitydpi=high-dpi\" /> <meta name=\"viewport\" " +
                    "content=\"width=device-width, initial-scale=1\"> <link rel=\"stylesheet\" " +
                    "media=\"screen and (-webkit-device-pixel-ratio:1.5)\" href=\"hdpi.css\" /></head> " +
                    "<body style=\"background:black;margin:0 0 0 0; padding:0 0 0 0;\"> <iframe id=\"sc-widget " +
                    "\" width=\"100%\" height=\"50%\"" +
                    " src=\"https://w.soundcloud.com/player/?url=" + link +
                    "&color=6200ee&amp;auto_play=false&amp;hide_related=true&amp;show_comments=true&amp;" +
                    "show_user=false&amp;show_reposts=false\" frameborder=\"no\" scrolling=\"no\"></iframe>" +
                    "<script src=\"https://w.soundcloud.com/player/api.js\" type=\"text/javascript\"></script> </body> </html> "
        binding.soundcloudWebView.settings.javaScriptEnabled = true
        binding.soundcloudWebView.settings.loadWithOverviewMode = true
        binding.soundcloudWebView.settings.useWideViewPort = true
        binding.soundcloudWebView.settings.mediaPlaybackRequiresUserGesture = false
        binding.soundcloudWebView.loadDataWithBaseURL("", html, "text/html", "UTF-8", "")
    }

    /**
     * Setup one of the social media links
     * @param link Link to the profile
     * @param button Button, which leads to the profile
     */
    private fun setupSocialMediaLink(link: String?, button: ImageButton) {
        link?.let {
            button.visibility = VISIBLE
            button.setOnClickListener {
                // Navigate to the social media link, if it is provided
                goToURL(link)
            }
        } ?: run {
            // No link for social media provided, set the button invisible and unmanaged
            button.visibility = GONE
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