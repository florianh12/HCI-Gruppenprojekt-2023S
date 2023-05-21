package at.ac.univie.hci.ProjectM3.model.artist

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import at.ac.univie.hci.ProjectM3.R
import com.github.javafaker.Faker
import java.util.EnumMap
import kotlin.random.Random

object AllArtists {
    val artists = mutableListOf<Artist>()
    private val fakeGenerator = Faker()
    private val pictures =
        mutableListOf<Bitmap>() //The Instance-Variables below need to have the same length as this one
    private val soundcloud = mutableListOf<String>()
    private val soundcloudPreview = mutableListOf<String>()
    private val spotify = mutableListOf<String>()
    private val youtube = mutableListOf<String>()
    private val instagram = mutableListOf<String>()
    private val facebook = mutableListOf<String>()


    fun initialize(context: Context) {

        soundcloudPreview.add("https://soundcloud.com/bros-tv-733718966/pengo-switch-x-kt-kinga-siren-dub-vip?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        soundcloud.add("https://soundcloud.com/bros-tv-733718966?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        spotify.add("")
        youtube.add("")
        instagram.add("https://www.instagram.com/karl.nehammer/")
        facebook.add("https://www.facebook.com/nehammerkarl/")

        soundcloudPreview.add("https://soundcloud.com/dominique_2/jahseh?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        soundcloud.add("https://soundcloud.com/user-401565899?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        spotify.add("https://open.spotify.com/artist/7KksEpdok2fNHMXn9O24lU")
        youtube.add("https://www.youtube.com/@DonaldDucc")
        instagram.add("https://www.instagram.com/realdonaldtrump/")
        facebook.add("https://www.facebook.com/DonaldTrump/")

        soundcloudPreview.add("https://soundcloud.com/vladimirputin-2/sets/for-the-ls?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        soundcloud.add("https://soundcloud.com/vladimirputin-2?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        spotify.add("https://open.spotify.com/artist/7xBu5EPnT0ywaHvkAlgNth")
        youtube.add("https://www.youtube.com/@thegreatdictator2534")
        instagram.add("https://www.instagram.com/russian_kremlin/")
        facebook.add("https://www.facebook.com/events/the-lyric/the-great-dictator-pg/1358979377503701/?locale=de_DE")

        soundcloudPreview.add("https://soundcloud.com/brianthesun/heroes?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        soundcloud.add("https://soundcloud.com/brianthesun?utm_source=clipboard&utm_medium=text&utm_campaign=social_sharing")
        spotify.add("https://open.spotify.com/artist/5CVx8gIHxBaYMuQVXr8ogM")
        youtube.add("https://www.youtube.com/@ukrainianpatrioticsongswit2552")
        instagram.add("https://www.instagram.com/zelenskiy_official/")
        facebook.add("https://www.facebook.com/zelenskiy.official/")

        pictures.add(BitmapFactory.decodeResource(context.resources, R.drawable.artistpicture0))
        pictures.add(BitmapFactory.decodeResource(context.resources, R.drawable.artistpicture1))
        pictures.add(BitmapFactory.decodeResource(context.resources, R.drawable.artistpicture2))
        pictures.add(BitmapFactory.decodeResource(context.resources, R.drawable.artistpicture3))
        println("Pictures:" + pictures.size)
        for (i in 0 until 4) {
            val social = EnumMap<SocialMediaPlatform, String>(SocialMediaPlatform::class.java)
            if (soundcloud[i].isNotEmpty())
                social.replace(SocialMediaPlatform.SOUNDCLOUD, soundcloud[i])
            if (spotify[i].isNotEmpty())
                social.replace(SocialMediaPlatform.SPOTIFY, spotify[i])
            if (youtube[i].isNotEmpty())
                social.replace(SocialMediaPlatform.YOUTUBE, youtube[i])
            if (instagram[i].isNotEmpty())
                social.replace(SocialMediaPlatform.INSTAGRAM, instagram[i])
            if (facebook[i].isNotEmpty())
                social.replace(SocialMediaPlatform.FACEBOOK, facebook[i])
            val genres = mutableListOf<String>()
            for (j in 0 until Random.nextInt(10))
                genres.add(fakeGenerator.music().genre())
            artists.add(
                Artist(
                    fakeGenerator.name().fullName(),
                    genres,
                    pictures[i],
                    soundcloudPreview[i],
                    social
                )
            )
        }
    }
}