package at.ac.univie.hci.ProjectM3.view.event

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.location.Geocoder
import android.location.Location
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.TimeSlotList
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotCreateActivity
import com.google.android.gms.maps.model.LatLng
import java.time.LocalDateTime
import java.util.LinkedList

class EventCreationActivity : AppCompatActivity() {
    lateinit var image: Bitmap
    val tags = LinkedList<String>()
    lateinit var location: LatLng
    var address: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_creation)
        val addButton = findViewById<Button>(R.id.AddButtonCreate)
        val timeSlotButton = findViewById<Button>(R.id.TimeSlotButtonCreate)
        val tagButton = findViewById<Button>(R.id.TagButtonCreate)
        val backButton = findViewById<ImageButton>(R.id.backButtonCreateEvent)
        val galleryButton = findViewById<ImageButton>(R.id.GalleryButtonCreateEvent)
        val mapsButton = findViewById<ImageButton>(R.id.MapButtonCreateEvent)
        addButton.setOnClickListener {
            val nameView = findViewById<EditText>(R.id.EventNameEditText)
            val start = findViewById<EditText>(R.id.editTextDateCreate)
            val description = findViewById<EditText>(R.id.editTextDescriptionCreate)
            val descText = description.text.toString()
            val name = nameView.text.toString()

            val begin = start.text.toString()
            val beginTime = LocalDateTime.parse(begin)

            var end = beginTime
            for (slot: TimeSlot in TimeSlotList.timeslots) {
                if (slot.end > end) {
                    end = slot.end
                }
            }

            if (name != null && name != "" && location != null) {
                val event = Event(
                    UserData.user.eventOrganizerProfile,
                    image,
                    name,
                    tags,
                    location,
                    address,
                    descText,
                    beginTime,
                    end,
                    TimeSlotList.timeslots
                )
                UserData.user.eventOrganizerProfile.myEvents.add(event)
                TimeSlotList.timeslots.clear()
                finish()
            }
        }
<<<<<<< HEAD
        timeSlotButton.setOnClickListener{
            val start = findViewById<EditText>(R.id.editTextDateCreate)
            val begin = start.text.toString()
            val beginTime = LocalDateTime.parse(begin)
            if(beginTime != null){
                val intent = Intent(this, TimeSlotCreateActivity::class.java)
                intent.putExtra("StartTime", beginTime)
                startActivity(intent)
            }
=======
        timeSlotButton.setOnClickListener {

>>>>>>> fbc3e93900fa5334ae578c18fccfc5b2c25baa91
        }
        tagButton.setOnClickListener {
            val text = findViewById<EditText>(R.id.tagEditText)
            tags.add(text.text.toString())
        }
        backButton.setOnClickListener {
            finish()
        }
        galleryButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            resultLauncher.launch(intent)
        }
        mapsButton.setOnClickListener {

        }
    }

    private val resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            val data = it.data
            if (it.resultCode == Activity.RESULT_OK && data != null) {
                if (data is Uri) {
                    if (Build.VERSION.SDK_INT < 28) {
                        image = MediaStore.Images.Media.getBitmap(this.contentResolver, data)
                    } else {
                        val source = ImageDecoder.createSource(this.contentResolver, data)
                        image = ImageDecoder.decodeBitmap(source)
                    }
                }
                if (data is Location) {
                    location = LatLng(data.latitude, data.longitude)
                    val geocoder = Geocoder(this)
                    try {
                        val addresses = geocoder.getFromLocation(data.latitude, data.longitude, 10)
                        val addr = addresses!![0]
                        var adString: String = addr.getAddressLine(0)
                        address = adString
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }
}