package at.ac.univie.hci.ProjectM3.view.event.timeslots

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.TimeSlotList
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.User
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.LinkedList

class TimeSlotCreateActivity : AppCompatActivity(), TimeSlotCreationInterface {

    var currentMaxtime : LocalDateTime? = null
    var endTime : LocalDateTime? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.time_slot_create)

        currentMaxtime = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("StartTime", LocalDateTime::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("StartTime") as LocalDateTime
        }
        if (currentMaxtime == null) {
            println("parcing no work")
            finish()
        }

        endTime = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("EndTime", LocalDateTime::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EndTime") as LocalDateTime
        }
        if (endTime == null) {
            println("parcing no work")
            finish()
        }

        for (slot in TimeSlotList.timeslots) {
            if (slot.end.isAfter(currentMaxtime)) {
                currentMaxtime = slot.end
            }
        }

        val eventEnd = findViewById<TextView>(R.id.endTextTSCreate)

        eventEnd.text = "End: " + endTime!!.format(DateTimeFormatter.ofPattern("dd.MM.yy, HH:mm"))

        val length = findViewById<EditText>(R.id.editTextLengthTCreate)
        val salary = findViewById<EditText>(R.id.editTextSalaryTCreate)
        val addButton = findViewById<Button>(R.id.addButtonTCreate)
        val backButton = findViewById<ImageButton>(R.id.backButtonCreateT)
        val recView = findViewById<RecyclerView>(R.id.currentSlotsRecView)
        recView.layoutManager = LinearLayoutManager(this)
        recView.adapter = EditTimeSlotAdapter(this)

        //adding a Timeslot and reloading the RecyclerView
        addButton.setOnClickListener {
            val slotLength = Integer.parseInt(length.text.toString())
            val newEnd = currentMaxtime!!.plusMinutes(slotLength.toLong())
            if(newEnd.isAfter(endTime)){
                val errorText = findViewById<TextView>(R.id.errorTextTScreate)
                errorText.text = "Timeslot end is after Event end"
                errorText.visibility = View.VISIBLE
            }
            else {
                val errorText = findViewById<TextView>(R.id.errorTextTScreate)
                errorText.visibility = View.INVISIBLE
                val sal = salary.text.toString().toDouble()
                if (slotLength != null && sal != null) {
                    TimeSlotList.timeslots.add(
                        TimeSlot(
                            currentMaxtime!!,
                            newEnd,
                            sal.toDouble(),
                            LinkedList<User>(),
                            null
                        )
                    )

                    recView.layoutManager = LinearLayoutManager(this)
                    recView.adapter = EditTimeSlotAdapter(this)

                    currentMaxtime = newEnd
                } else {
                    val errorText = findViewById<TextView>(R.id.errorTextTScreate)
                    errorText.text = "not all parameters valid"
                    errorText.visibility = View.VISIBLE
                }
            }
        }
        backButton.setOnClickListener {
            finish()
        }


    }

    override fun updateCurrentMaxTime(seconds: Long) {
        currentMaxtime = currentMaxtime!!.minusSeconds(seconds)
        println(currentMaxtime)
        println(TimeSlotList.timeslots)
    }
}