package at.ac.univie.hci.ProjectM3.view.event

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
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
import java.util.Calendar
import java.util.LinkedList

class EventCreationActivity : AppCompatActivity() {
    lateinit var image: Bitmap
    val tags = LinkedList<String>()

    //initialising data for Start DateTime
    val cal = Calendar.getInstance()
    var year = cal.get(Calendar.YEAR)
    var month = cal.get(Calendar.MONTH)
    var day = cal.get(Calendar.DAY_OF_MONTH)
    var hour = cal.get(Calendar.HOUR_OF_DAY)
    var minute = cal.get(Calendar.MINUTE)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_creation)
        //finding all buttons needed to be able to set onClickListeners
        val addButton = findViewById<Button>(R.id.AddButtonCreate)
        val timeSlotButton = findViewById<Button>(R.id.TimeSlotButtonCreate)
        val tagButton = findViewById<Button>(R.id.TagButtonCreate)
        val backButton = findViewById<ImageButton>(R.id.backButtonCreateEvent)
        val galleryButton = findViewById<ImageButton>(R.id.GalleryButtonCreateEvent)
        val dateButton = findViewById<Button>(R.id.buttonSetDate)
        val timeButton = findViewById<Button>(R.id.buttonSetTime)

        //writing current date into date set information as we initialize our parameters with it
        val dateText = findViewById<TextView>(R.id.StartDateCreation)
        val timeText = findViewById<TextView>(R.id.StartTimeCreation)

        dateText.text = day.toString() + ". " + month.toString() + ". " + year.toString()
        timeText.text = hour.toString() + ":" + minute.toString()

        addButton.setOnClickListener {
            val nameView = findViewById<EditText>(R.id.EventNameEditText)
            val description = findViewById<EditText>(R.id.editTextDescriptionCreate)
            val addrText = findViewById<EditText>(R.id.editTextLocationCreate)
            val descText = description.text.toString()
            val name = nameView.text.toString()

            //Setting the Start Time to set parameters
            val beginTime = LocalDateTime.of(
                year, month, day, hour, minute
            )

            val address = addrText.text.toString()

            var end = beginTime
            for (slot: TimeSlot in TimeSlotList.timeslots) {
                if (end.isBefore(slot.end)) {
                    end = slot.end
                }
            }

            //it is important to check for a good name and that at least some form of address is given
            if (name != null && name != "" && address != null && address != "") {
                val event = Event(
                    UserData.user.eventOrganizerProfile,
                    image,
                    name,
                    tags,
                    LatLng(.0, .0),
                    address,
                    descText,
                    beginTime,
                    end,
                    TimeSlotList.timeslots
                )
                UserData.user.eventOrganizerProfile.myEvents.add(event)
                TimeSlotList.timeslots.clear()
                finish()
            } else {
                val errorText = findViewById<TextView>(R.id.errorTextCreate)
                errorText.visibility = View.VISIBLE
            }
        }
        timeSlotButton.setOnClickListener {
            val beginTime = LocalDateTime.of(
                year, month, day, hour, minute
            )
            if (beginTime != null) {
                val intent = Intent(this, TimeSlotCreateActivity::class.java)
                intent.putExtra("StartTime", beginTime)
                startActivity(intent)
            }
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
        dateButton.setOnClickListener {
            val dateDialog = DatePickerDialog(this,
                DatePickerDialog.OnDateSetListener { view, pickedYear, pickedMonth, pickedDay ->
                    year = pickedYear
                    month = pickedMonth
                    day = pickedDay
                }, year, month, day
            )
            dateDialog.show()
        }
        timeButton.setOnClickListener {
            val timeDialog = TimePickerDialog(
                this,
                TimePickerDialog.OnTimeSetListener { view, pickedHour, pickedMinute ->
                    hour = pickedHour
                    minute = pickedMinute
                },
                hour,
                minute,
                false
            )
            timeDialog.show()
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
            }
        }
}