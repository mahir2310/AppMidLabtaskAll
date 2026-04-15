package com.example.mahirapplabtask3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    lateinit var tvSteps: TextView
    lateinit var progressBar: ProgressBar
    lateinit var tvPercent: TextView
    lateinit var btnUpdate: Button

    var dailyGoal = 10000
    var steps = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSteps = findViewById(R.id.tvSteps)
        progressBar = findViewById(R.id.progressBar)
        tvPercent = findViewById(R.id.tvPercent)
        btnUpdate = findViewById(R.id.btnUpdate)

        btnUpdate.setOnClickListener {

            val input = EditText(this)

            AlertDialog.Builder(this)
                .setTitle("Enter Steps")
                .setView(input)
                .setPositiveButton("Update") { _, _ ->

                    steps = input.text.toString().toInt()

                    tvSteps.text = steps.toString()

                    val percent = (steps * 100) / dailyGoal

                    progressBar.progress = percent

                    tvPercent.text = getString(R.string.percent_format, percent)

                    if(percent >= 100){
                        Toast.makeText(this,"Goal Achieved! Great Job!",Toast.LENGTH_LONG).show()
                    }

                }
                .setNegativeButton("Cancel",null)
                .show()

        }
    }
}