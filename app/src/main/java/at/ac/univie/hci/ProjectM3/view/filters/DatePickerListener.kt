package at.ac.univie.hci.ProjectM3.view.filters

import android.app.DatePickerDialog
import android.content.Context
import android.view.View
import android.view.View.OnClickListener
import android.widget.Button
import android.widget.DatePicker
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class DatePickerListener(private val context: Context, private val button: Button) : OnClickListener, DatePickerDialog.OnDateSetListener {
    private val calendar = Calendar.getInstance()

    init {
        button.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val dialog = DatePickerDialog(
            context,
            this,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        dialog.show()
    }

    override fun onDateSet(view: DatePicker?, year: Int, month: Int, dayOfMonth: Int) {
        calendar.set(Calendar.YEAR, year)
        calendar.set(Calendar.MONTH, month)
        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

        val dateFormat = DateStringConverter.format
        val simpleFormat = SimpleDateFormat(dateFormat, Locale.US)
        button.text = simpleFormat.format(calendar.time)
    }
}