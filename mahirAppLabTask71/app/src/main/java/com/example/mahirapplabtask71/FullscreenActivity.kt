package com.example.mahirapplabtask71

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FullscreenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fullscreen)

        val root = findViewById<View>(R.id.fullscreenRoot)
        val imageView = findViewById<ZoomableImageView>(R.id.fullscreenImageView)
        val backButton = findViewById<ImageButton>(R.id.backButton)
        val imageResId = intent.getIntExtra(EXTRA_IMAGE_RES_ID, 0)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (imageResId != 0) {
            imageView.setImageResource(imageResId)
            imageView.resetZoom()
        }

        backButton.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    companion object {
        const val EXTRA_IMAGE_RES_ID = "extra_image_res_id"
    }
}
