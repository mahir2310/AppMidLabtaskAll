package com.example.mahirapplabtask10

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import java.util.Random

class SeatBookingActivity : AppCompatActivity() {

    private lateinit var event: Event
    private lateinit var seatAdapter: SeatAdapter
    private lateinit var selectedSummary: TextView
    private lateinit var totalSummary: TextView
    private lateinit var confirmButton: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seat_booking)

        event = intent.getSerializableExtra(EXTRA_EVENT) as? Event ?: EventRepository.featuredEvent()
        applyInsets()
        setupToolbar()
        setupGrid()
        setupConfirmButton()
        setupBackHandling()
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bookingRoot)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }
    }

    private fun setupToolbar() {
        val toolbar = findViewById<MaterialToolbar>(R.id.bookingToolbar)
        toolbar.title = event.title
        toolbar.setNavigationOnClickListener { attemptExit() }
    }

    private fun setupGrid() {
        selectedSummary = findViewById(R.id.tvSelectedSeats)
        totalSummary = findViewById(R.id.tvTotalPrice)
        seatAdapter = SeatAdapter(this, buildSeats(), ::updateSummary)

        findViewById<GridView>(R.id.gridSeats).apply {
            numColumns = 6
            adapter = seatAdapter
            setOnItemClickListener { _, _, position, _ ->
                seatAdapter.toggleSeat(position)
            }
        }

        updateSummary()
    }

    private fun buildSeats(): MutableList<Seat> {
        val random = Random(event.id.toLong() * 97L)
        return MutableList(48) { index ->
            val booked = random.nextInt(100) < 30
            Seat(label = "S${index + 1}", state = if (booked) SeatState.BOOKED else SeatState.AVAILABLE)
        }
    }

    private fun updateSummary() {
        val selectedCount = seatAdapter.selectedCount()
        selectedSummary.text = getString(R.string.seat_selection_summary, selectedCount)
        totalSummary.text = getString(R.string.total_price_format, selectedCount * event.price)
        if (::confirmButton.isInitialized) {
            confirmButton.isEnabled = selectedCount > 0
            confirmButton.alpha = if (selectedCount > 0) 1f else 0.5f
        }
    }

    private fun setupConfirmButton() {
        confirmButton = findViewById(R.id.btnConfirmBooking)
        confirmButton.setOnClickListener {
            val seatCount = seatAdapter.selectedCount()
            if (seatCount == 0) return@setOnClickListener
            val total = seatCount * event.price
            startActivity(
                Intent(this, BookingConfirmationActivity::class.java)
                    .putExtra(BookingConfirmationActivity.EXTRA_EVENT_TITLE, event.title)
                    .putExtra(BookingConfirmationActivity.EXTRA_SEAT_COUNT, seatCount)
                    .putExtra(BookingConfirmationActivity.EXTRA_TOTAL, total)
            )
        }
        updateSummary()
    }

    private fun setupBackHandling() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                attemptExit()
            }
        })
    }

    private fun attemptExit() {
        if (seatAdapter.selectedCount() == 0) {
            finish()
            return
        }

        AlertDialog.Builder(this)
            .setTitle(R.string.leave_booking_title)
            .setMessage(R.string.leave_booking_message)
            .setPositiveButton(R.string.leave) { _, _ -> finish() }
            .setNegativeButton(R.string.stay, null)
            .show()
    }

    companion object {
        const val EXTRA_EVENT = "extra_event"
    }
}
