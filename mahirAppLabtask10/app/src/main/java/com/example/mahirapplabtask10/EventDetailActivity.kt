package com.example.mahirapplabtask10

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.max

class EventDetailActivity : AppCompatActivity() {

    private var countdownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_event_detail)

        val event = intent.getSerializableExtra(EXTRA_EVENT) as? Event ?: EventRepository.featuredEvent()
        applyInsets()
        setupToolbar()
        bindEvent(event)
        setupRegisterButton(event)
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detailRoot)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }
    }

    private fun setupToolbar() {
        val toolbar = findViewById<MaterialToolbar>(R.id.detailToolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun bindEvent(event: Event) {
        findViewById<ImageView>(R.id.ivDetailHeader).setImageResource(event.imageRes)
        findViewById<TextView>(R.id.tvDetailTitle).text = event.title
        findViewById<TextView>(R.id.tvDetailDate).text = event.date
        findViewById<TextView>(R.id.tvDetailTime).text = event.time
        findViewById<TextView>(R.id.tvDetailVenue).text = event.venue
        findViewById<TextView>(R.id.tvDetailOrganizer).text = event.organizer
        findViewById<TextView>(R.id.tvDetailDescription).text = event.description

        findViewById<RecyclerView>(R.id.recyclerGallery).apply {
            layoutManager = LinearLayoutManager(this@EventDetailActivity, RecyclerView.HORIZONTAL, false)
            adapter = PhotoGalleryAdapter(event.galleryImages)
        }

        val speakersContainer = findViewById<LinearLayout>(R.id.speakersContainer)
        val inflater = LayoutInflater.from(this)
        speakersContainer.removeAllViews()
        event.speakers.forEach { speaker ->
            val card = inflater.inflate(R.layout.item_speaker, speakersContainer, false)
            card.findViewById<ImageView>(R.id.ivSpeaker).setImageResource(speaker.photoRes)
            card.findViewById<TextView>(R.id.tvSpeakerName).text = speaker.name
            card.findViewById<TextView>(R.id.tvSpeakerDesignation).text = speaker.designation
            speakersContainer.addView(card)
        }

        startCountdown(event)
    }

    private fun startCountdown(event: Event) {
        val formatter = SimpleDateFormat("yyyy-MM-dd hh:mm a", Locale.getDefault()).apply {
            timeZone = TimeZone.getDefault()
        }
        val eventDate = formatter.parse("${event.date} ${event.time}") ?: Date()
        val remaining = max(0L, eventDate.time - System.currentTimeMillis())
        val countdownLabel = findViewById<TextView>(R.id.tvCountdown)

        countdownTimer?.cancel()
        countdownTimer = object : CountDownTimer(remaining, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                val days = millisUntilFinished / (24 * 60 * 60 * 1000)
                val hours = (millisUntilFinished / (60 * 60 * 1000)) % 24
                val minutes = (millisUntilFinished / (60 * 1000)) % 60
                val seconds = (millisUntilFinished / 1000) % 60
                countdownLabel.text = getString(
                    R.string.countdown_prefix,
                    String.format(Locale.getDefault(), "%02dd %02dh %02dm %02ds", days, hours, minutes, seconds)
                )
            }

            override fun onFinish() {
                countdownLabel.text = getString(R.string.countdown_prefix, getString(R.string.event_is_live))
            }
        }.start()
    }

    private fun setupRegisterButton(event: Event) {
        findViewById<MaterialButton>(R.id.btnDetailRegister).setOnClickListener {
            startActivity(Intent(this, SeatBookingActivity::class.java).putExtra(SeatBookingActivity.EXTRA_EVENT, event))
        }
    }

    override fun onDestroy() {
        countdownTimer?.cancel()
        super.onDestroy()
    }

    companion object {
        const val EXTRA_EVENT = "extra_event"
    }
}
