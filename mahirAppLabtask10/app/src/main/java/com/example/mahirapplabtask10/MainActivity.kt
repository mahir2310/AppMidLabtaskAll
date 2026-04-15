package com.example.mahirapplabtask10

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        applyInsets()
        bindDashboard()
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }

    private fun bindDashboard() {
        val studentName = getString(R.string.student_name)
        findViewById<TextView>(R.id.tvWelcome).text = getString(R.string.welcome_message, studentName)
        findViewById<TextView>(R.id.tvCounterValue).text = EventRepository.events.size.toString()

        val featuredEvent = EventRepository.featuredEvent()
        findViewById<ImageView>(R.id.ivFeaturedEvent).setImageResource(featuredEvent.imageRes)
        findViewById<TextView>(R.id.tvFeaturedTitle).text = featuredEvent.title
        findViewById<TextView>(R.id.tvFeaturedMeta).text =
            getString(R.string.event_extra_info, featuredEvent.date, featuredEvent.venue)

        val openEvents = Intent(this, EventsListActivity::class.java)
        findViewById<MaterialButton>(R.id.btnBrowseEvents).setOnClickListener { startActivity(openEvents) }
        findViewById<MaterialButton>(R.id.btnRegisterNow).setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java).putExtra(EventDetailActivity.EXTRA_EVENT, featuredEvent))
        }

        setupQuickAction(R.id.btnMyBookings, "Booking history demo is ready from each event")
        setupQuickAction(R.id.btnNotifications, "Notifications center can be added next")
        setupQuickAction(R.id.btnProfile, "Profile card reserved for student details")

        findViewById<MaterialCardView>(R.id.cardFeatured).setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java).putExtra(EventDetailActivity.EXTRA_EVENT, featuredEvent))
        }
    }

    private fun setupQuickAction(buttonId: Int, message: String) {
        findViewById<MaterialButton>(buttonId).setOnClickListener {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}
