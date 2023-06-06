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
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.TagList
import at.ac.univie.hci.ProjectM3.model.event.TimeSlotList
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotCreateActivity
import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Calendar
import java.util.Date
import java.util.LinkedList


class EventCreationActivity : AppCompatActivity() {
    var image: Bitmap? = null

    //initialising data for Start DateTime
    val cal = Calendar.getInstance()
    var year = cal.get(Calendar.YEAR)
    var month = cal.get(Calendar.MONTH)+1
    var day = cal.get(Calendar.DAY_OF_MONTH)
    var hour = cal.get(Calendar.HOUR_OF_DAY)
    var minute = cal.get(Calendar.MINUTE)

    var endYear = cal.get(Calendar.YEAR)
    var endMonth = cal.get(Calendar.MONTH)+1
    var endDay = cal.get(Calendar.DAY_OF_MONTH)
    var endHour = cal.get(Calendar.HOUR_OF_DAY)
    var endMinute = cal.get(Calendar.MINUTE)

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
        val endButton = findViewById<Button>(R.id.endButtonSetDate)
        val endTimeButton = findViewById<Button>(R.id.endButtonSetTime)

        //writing current date into date set information as we initialize our parameters with it
        val dateText = findViewById<TextView>(R.id.StartDateCreation)
        val timeText = findViewById<TextView>(R.id.StartTimeCreation)

        val endDateText = findViewById<TextView>(R.id.EndDateCreation)
        val endTimeText = findViewById<TextView>(R.id.EndTimeCreation)

        dateText.text = day.toString() + ". " + month.toString() + ". " + year.toString()
        timeText.text = hour.toString() + ":" + minute.toString()

        endDateText.text = endDay.toString() + ". " + endMonth.toString() + ". " + endYear.toString()
        endTimeText.text = endHour.toString() + ":" + endMinute.toString()

        //initialising the RecyclerView to show set Tags
        val tagRecView = findViewById<RecyclerView>(R.id.tagRecViewCreate)
        tagRecView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        tagRecView.adapter = EditTagAdapter()

        //Button to add the event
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

            val endTime = LocalDateTime.of(
                endYear, endMonth, endDay, endHour, endMinute
            )

            val address = addrText.text.toString()


            //it is important to check for a good name and that at least some form of address is given
            if (name != null && name != "" && address != null && address != "") {
                val event = Event(
                    UserData.user,
                    image,
                    name,
                    TagList.tags.toList(),
                    address,
                    descText,
                    beginTime,
                    endTime,
                    LinkedList(TimeSlotList.timeslots.toList())
                )
                TimeSlotList.timeslots.clear()
                TagList.tags.clear()
                AllEvents.events.add(event)
                finish()
            } else {
                val errorText = findViewById<TextView>(R.id.errorTextCreate)
                errorText.visibility = View.VISIBLE
            }
        }
        //button to change set time Slots
        timeSlotButton.setOnClickListener {
            val beginTime = LocalDateTime.of(
                year, month, day, hour, minute
            )
            val endTime = LocalDateTime.of(
                endYear, endMonth, endDay, endHour, endMinute
            )
            val intent = Intent(this, TimeSlotCreateActivity::class.java)
            intent.putExtra("StartTime", beginTime)
            intent.putExtra("EndTime", endTime)
            startActivity(intent)
        }
        //button to add a tag
        tagButton.setOnClickListener {
            val text = findViewById<EditText>(R.id.tagEditText)
            val tag = text.text.toString()
            if (tag != null && tag != "") {
                TagList.tags.add(tag)
                tagRecView.layoutManager =
                    LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
                tagRecView.adapter = EditTagAdapter()
            } else {

            }
        }
        //button to go back
        backButton.setOnClickListener {
            TimeSlotList.timeslots.clear()
            TagList.tags.clear()
            finish()
        }
        //button to set a picture for the event
        galleryButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            resultLauncher.launch(intent)
        }

        //button to change the date the event starts at
        dateButton.setOnClickListener {
            val dateDialog = DatePickerDialog(
                this,
                DatePickerDialog.OnDateSetListener { view, pickedYear, pickedMonth, pickedDay ->
                    val beginTime = LocalDateTime.of(
                        year, month, day, hour, minute
                    )
                    year = pickedYear
                    month = pickedMonth + 1
                    day = pickedDay
                    val newBeginTime = LocalDateTime.of(
                        year, month, day, hour, minute
                    )
                    if (beginTime.isBefore(newBeginTime)) {
                        val duration = Duration.between(beginTime, newBeginTime)
                        setTimeSlotsBack(duration)
                    } else {
                        val duration = Duration.between(newBeginTime, beginTime)
                        setTimeSlotsForward(duration)
                    }
                    dateText.text =
                        day.toString() + ". " + month.toString() + ". " + year.toString()

                    var currentMaxtime  =LocalDateTime.of(year, month, day, hour, minute)
                    for (slot in TimeSlotList.timeslots) {
                        if (slot.end.isAfter(currentMaxtime)) {
                            currentMaxtime = slot.end
                        }
                    }
                    endYear = currentMaxtime.year
                    endMonth = currentMaxtime.monthValue
                    endDay = currentMaxtime.dayOfMonth
                    endDateText.text = endDay.toString()+". "+endMonth.toString()+". "+endYear.toString()
                }, year, month-1, day
            )
            dateDialog.show()
        }

        //Button to change the time the event starts
        timeButton.setOnClickListener {
            val timeDialog = TimePickerDialog(
                this,
                TimePickerDialog.OnTimeSetListener { view, pickedHour, pickedMinute ->
                    val beginTime = LocalDateTime.of(
                        year, month, day, hour, minute
                    )
                    hour = pickedHour
                    minute = pickedMinute
                    val newBeginTime = LocalDateTime.of(
                        year, month, day, hour, minute
                    )
                    if (beginTime.isBefore(newBeginTime)) {
                        val duration = Duration.between(beginTime, newBeginTime)
                        setTimeSlotsBack(duration)
                    } else {
                        val duration = Duration.between(newBeginTime, beginTime)
                        setTimeSlotsForward(duration)
                    }
                    timeText.text = hour.toString() + ":" + minute.toString()

                    var currentMaxtime  =LocalDateTime.of(year, month, day, hour, minute)
                    for (slot in TimeSlotList.timeslots) {
                        if (slot.end.isAfter(currentMaxtime)) {
                            currentMaxtime = slot.end
                        }
                    }
                    endHour = currentMaxtime.hour
                    endMinute = currentMaxtime.minute
                    endTimeText.text = endHour.toString()+":"+endMinute.toString()
                },
                hour,
                minute,
                false
            )
            timeDialog.show()
        }

        endButton.setOnClickListener {
            val dateDialog = DatePickerDialog(
                this,
                DatePickerDialog.OnDateSetListener { view, pickedYear, pickedMonth, pickedDay ->
                    endYear = pickedYear
                    endMonth = pickedMonth + 1
                    endDay = pickedDay
                    endDateText.text = endDay.toString()+". "+endMonth.toString()+". "+endYear.toString()
                }, year, month-1, day
            )
            var currentMaxtime  =LocalDateTime.of(year, month, day, hour, minute)
            for (slot in TimeSlotList.timeslots) {
                if (slot.end.isAfter(currentMaxtime)) {
                    currentMaxtime = slot.end
                }
            }
            val date : Date = Date.from(currentMaxtime.atZone(ZoneId.systemDefault()).toInstant())
            dateDialog.datePicker.minDate = date.time
            dateDialog.show()
        }
        endTimeButton.setOnClickListener {
            val timeDialog = TimePickerDialog(
                this,
                TimePickerDialog.OnTimeSetListener { view, pickedHour, pickedMinute ->
                    val startTime = LocalDateTime.of(year, month, day, hour, minute)
                    var endTime = LocalDateTime.of(endYear, endMonth, endDay, endHour, endMinute)
                    if(endTime.isAfter(startTime)) {
                        findViewById<TextView>(R.id.endTimeErrorMessage).visibility = View.INVISIBLE
                        endHour = pickedHour
                        endMinute = pickedMinute
                        endTimeText.text = endHour.toString() + ":" + endMinute.toString()
                    }
                    else{
                        findViewById<TextView>(R.id.endTimeErrorMessage).visibility = View.VISIBLE
                    }
                },
                hour,
                minute,
                false
            )
            timeDialog.show()
        }
    }



    //used to get Results from activities, specifically to get an image from gallery
    private val resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            val data = it.data
            if (it.resultCode == Activity.RESULT_OK && data != null) {
                if (data.data != null && data.data is Uri) {
                    if (Build.VERSION.SDK_INT < 28) {
                        image = MediaStore.Images.Media.getBitmap(this.contentResolver, data.data)
                    } else {
                        val source = ImageDecoder.createSource(this.contentResolver, data.data!!)
                        image = ImageDecoder.decodeBitmap(source)
                    }
                    val imgButton = findViewById<ImageButton>(R.id.GalleryButtonCreateEvent)
                    imgButton.setImageBitmap(image)
                }
            }
        }

    //when the start changes, we have to adjust the timeslots accordingly
    fun setTimeSlotsBack(duration: Duration) {
        for (tslot in TimeSlotList.timeslots) {
            tslot.begin = tslot.begin.plusMinutes(duration.toMinutes())
            tslot.end = tslot.end.plusMinutes(duration.toMinutes())
        }
    }

    fun setTimeSlotsForward(duration: Duration) {
        for (tslot in TimeSlotList.timeslots) {
            tslot.begin = tslot.begin.minusMinutes(duration.toMinutes())
            tslot.end = tslot.end.minusMinutes(duration.toMinutes())
        }
    }
}