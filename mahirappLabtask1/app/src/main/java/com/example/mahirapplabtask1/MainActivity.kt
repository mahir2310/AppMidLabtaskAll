package com.example.mahirapplabtask1

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var etStudentID: EditText
    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etAge: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var cbFootball: CheckBox
    private lateinit var cbCricket: CheckBox
    private lateinit var cbBasketball: CheckBox
    private lateinit var cbBadminton: CheckBox
    private lateinit var spCountry: Spinner
    private lateinit var btnDatePicker: Button
    private lateinit var tvSelectedDate: TextView
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button

    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        setupCountrySpinner()
        setupDatePicker()
        setupButtons()
    }

    private fun initializeViews() {
        etStudentID = findViewById(R.id.etStudentID)
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etAge = findViewById(R.id.etAge)
        rgGender = findViewById(R.id.rgGender)
        cbFootball = findViewById(R.id.cbFootball)
        cbCricket = findViewById(R.id.cbCricket)
        cbBasketball = findViewById(R.id.cbBasketball)
        cbBadminton = findViewById(R.id.cbBadminton)
        spCountry = findViewById(R.id.spCountry)
        btnDatePicker = findViewById(R.id.btnDatePicker)
        tvSelectedDate = findViewById(R.id.tvSelectedDate)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnReset = findViewById(R.id.btnReset)
    }

    private fun setupCountrySpinner() {
        val countries = arrayOf(
            "-- Select Country --",
            "Bangladesh",
            "India",
            "USA",
            "UK",
            "Canada"
        )
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            countries
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spCountry.adapter = adapter
    }

    private fun setupDatePicker() {
        btnDatePicker.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    selectedDate = String.format(
                        "%02d/%02d/%04d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )
                    tvSelectedDate.text = "Selected: $selectedDate"
                },
                year,
                month,
                day
            )
            datePickerDialog.show()
        }
    }

    private fun setupButtons() {
        btnSubmit.setOnClickListener {
            handleSubmit()
        }

        btnReset.setOnClickListener {
            handleReset()
        }
    }

    private fun handleSubmit() {
        // Get all values
        val studentID = etStudentID.text.toString().trim()
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val age = etAge.text.toString().trim()
        val selectedGender = getSelectedGender()
        val selectedSports = getSelectedSports()
        val selectedCountry = spCountry.selectedItem.toString()
        val dob = selectedDate

        // Validation
        if (!validateForm(studentID, fullName, email, password, age, selectedGender, selectedCountry, dob)) {
            Toast.makeText(this, "Please complete all required fields", Toast.LENGTH_LONG).show()
            return
        }

        // Create formatted message
        val message = buildString {
            append("ID: $studentID\n")
            append("Name: $fullName\n")
            append("Email: $email\n")
            append("Password: $password\n")
            append("Age: $age\n")
            append("Gender: $selectedGender\n")
            append("Sports: $selectedSports\n")
            append("Country: $selectedCountry\n")
            append("DOB: $dob")
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun validateForm(
        studentID: String,
        fullName: String,
        email: String,
        password: String,
        age: String,
        selectedGender: String,
        selectedCountry: String,
        dob: String
    ): Boolean {
        // Check if fields are empty
        if (studentID.isEmpty() || fullName.isEmpty() || email.isEmpty() ||
            password.isEmpty() || age.isEmpty() || dob.isEmpty()
        ) {
            return false
        }

        // Check if age is valid
        val ageValue = age.toIntOrNull() ?: return false
        if (ageValue <= 0) {
            return false
        }

        // Check if email contains @
        if (!email.contains("@")) {
            return false
        }

        // Check if gender is selected
        if (selectedGender.isEmpty()) {
            return false
        }

        // Check if country is selected (not the first option)
        if (selectedCountry == "-- Select Country --") {
            return false
        }

        return true
    }

    private fun getSelectedGender(): String {
        return when (rgGender.checkedRadioButtonId) {
            R.id.rbMale -> "Male"
            R.id.rbFemale -> "Female"
            R.id.rbOther -> "Other"
            else -> ""
        }
    }

    private fun getSelectedSports(): String {
        val sports = mutableListOf<String>()
        if (cbFootball.isChecked) sports.add("Football")
        if (cbCricket.isChecked) sports.add("Cricket")
        if (cbBasketball.isChecked) sports.add("Basketball")
        if (cbBadminton.isChecked) sports.add("Badminton")
        return sports.joinToString(", ")
    }

    private fun handleReset() {
        // Clear EditTexts
        etStudentID.text.clear()
        etFullName.text.clear()
        etEmail.text.clear()
        etPassword.text.clear()
        etAge.text.clear()

        // Clear RadioButton
        rgGender.clearCheck()

        // Uncheck CheckBoxes
        cbFootball.isChecked = false
        cbCricket.isChecked = false
        cbBasketball.isChecked = false
        cbBadminton.isChecked = false

        // Reset Spinner
        spCountry.setSelection(0)

        // Reset Date
        selectedDate = ""
        tvSelectedDate.text = "No date selected"

        Toast.makeText(this, "Form reset successfully", Toast.LENGTH_SHORT).show()
    }
}