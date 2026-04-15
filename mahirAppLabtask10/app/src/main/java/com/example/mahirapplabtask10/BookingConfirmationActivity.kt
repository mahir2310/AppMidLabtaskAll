package com.example.mahirapplabtask10

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class BookingConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_booking_confirmation)
        applyInsets()
        setupToolbar()
        bindContent()
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.confirmationRoot)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }
    }

    private fun setupToolbar() {
        findViewById<MaterialToolbar>(R.id.confirmationToolbar).setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun bindContent() {
        val eventTitle = intent.getStringExtra(EXTRA_EVENT_TITLE).orEmpty()
        val seatCount = intent.getIntExtra(EXTRA_SEAT_COUNT, 0)
        val total = intent.getDoubleExtra(EXTRA_TOTAL, 0.0)

        findViewById<TextView>(R.id.tvConfirmationMessage).text =
            getString(R.string.booking_success_message, eventTitle)
        findViewById<TextView>(R.id.tvConfirmationMeta).text =
            "${getString(R.string.seat_selection_summary, seatCount)}  |  ${getString(R.string.total_price_format, total)}"

        findViewById<MaterialButton>(R.id.btnDone).setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java).addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                )
            )
            finish()
        }
    }

    companion object {
        const val EXTRA_EVENT_TITLE = "extra_event_title"
        const val EXTRA_SEAT_COUNT = "extra_seat_count"
        const val EXTRA_TOTAL = "extra_total"
    }
}
