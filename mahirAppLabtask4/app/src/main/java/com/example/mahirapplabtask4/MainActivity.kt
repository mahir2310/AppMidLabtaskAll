package com.example.mahirapplabtask4

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    lateinit var tableLayout: TableLayout
    lateinit var etSubject: EditText
    lateinit var etMarks: EditText
    lateinit var etTotal: EditText
    lateinit var btnAdd: Button
    lateinit var tvGPA: TextView

    var totalPoints = 0.0
    var subjectCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tableLayout = findViewById(R.id.tableLayout)
        etSubject = findViewById(R.id.etSubject)
        etMarks = findViewById(R.id.etMarks)
        etTotal = findViewById(R.id.etTotal)
        btnAdd = findViewById(R.id.btnAdd)
        tvGPA = findViewById(R.id.tvGPA)

        btnAdd.setOnClickListener {

            val subject = etSubject.text.toString()
            val obtained = etMarks.text.toString().toInt()
            val total = etTotal.text.toString().toInt()

            val percent = (obtained * 100) / total

            val grade: String
            val gpa: Double

            when {
                percent >= 90 -> { grade="A+"; gpa=4.0 }
                percent >= 80 -> { grade="A"; gpa=3.7 }
                percent >= 70 -> { grade="B+"; gpa=3.3 }
                percent >= 60 -> { grade="B"; gpa=3.0 }
                percent >= 50 -> { grade="C"; gpa=2.0 }
                percent >= 40 -> { grade="D"; gpa=1.0 }
                else -> { grade="F"; gpa=0.0 }
            }

            val row = TableRow(this)

            val tv1 = TextView(this)
            val tv2 = TextView(this)
            val tv3 = TextView(this)
            val tv4 = TextView(this)

            tv1.text = subject
            tv2.text = obtained.toString()
            tv3.text = total.toString()
            tv4.text = grade

            row.addView(tv1)
            row.addView(tv2)
            row.addView(tv3)
            row.addView(tv4)

            tableLayout.addView(row)

            totalPoints += gpa
            subjectCount++

            val finalGPA = totalPoints / subjectCount

            tvGPA.text = getString(R.string.gpa_label).format(finalGPA)

            etSubject.text.clear()
            etMarks.text.clear()
            etTotal.text.clear()
        }
    }
}