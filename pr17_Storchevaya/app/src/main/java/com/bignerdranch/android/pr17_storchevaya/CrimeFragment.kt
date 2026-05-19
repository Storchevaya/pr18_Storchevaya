package com.bignerdranch.android.pr17_storchevaya

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import java.text.DateFormat
import java.util.Locale

class CrimeFragment : Fragment() {

    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateButton: Button
    private lateinit var solvedCheckBox: CheckBox
    private lateinit var suspectButton: Button
    private lateinit var reportButton: Button
    private lateinit var photoImageView: ImageView
    private lateinit var fabCamera: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_crime, container, false)

        titleField = view.findViewById(R.id.crime_title)
        dateButton = view.findViewById(R.id.crime_date)
        solvedCheckBox = view.findViewById(R.id.crime_solved)
        suspectButton = view.findViewById(R.id.crime_suspect)
        reportButton = view.findViewById(R.id.crime_report)
        photoImageView = view.findViewById(R.id.crime_photo)

        fabCamera = view.findViewById(R.id.fab_camera) as FloatingActionButton

        val dateFormat = DateFormat.getDateInstance(DateFormat.LONG, Locale.getDefault())
        dateButton.text = dateFormat.format(crime.date)
        dateButton.isEnabled = false

        fabCamera.setOnClickListener {
            Toast.makeText(context, "Выбрать фото", Toast.LENGTH_SHORT).show()
        }

        suspectButton.setOnClickListener {
            Toast.makeText(context, "Выбрать подозреваемого", Toast.LENGTH_SHORT).show()
        }

        reportButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "Преступление: ${crime.title}")
            startActivity(Intent.createChooser(intent, "Отправить отчет"))
        }

        return view
    }

    override fun onStart() {
        super.onStart()

        titleField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                crime.title = s.toString()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        solvedCheckBox.setOnCheckedChangeListener { _, isChecked ->
            crime.isSolved = isChecked
            Snackbar.make(
                requireView(),
                "Преступление ${if (isChecked) "раскрыто" else "отмечено как нераскрыто"}",
                Snackbar.LENGTH_SHORT
            ).setAction("Отменить") {
                crime.isSolved = !isChecked
                solvedCheckBox.isChecked = !isChecked
            }.show()
        }
    }
}