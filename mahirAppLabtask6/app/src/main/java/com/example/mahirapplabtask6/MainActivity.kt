package com.example.mahirapplabtask6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import android.content.Intent

class MainActivity : AppCompatActivity() {

    lateinit var scrollView: ScrollView
    lateinit var btnBookmark: Button
    lateinit var btnShare: Button
    lateinit var btnTop: Button

    lateinit var secIntro: TextView
    lateinit var secKey: TextView
    lateinit var secAnalysis: TextView
    lateinit var secConclusion: TextView

    var bookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scrollView = findViewById(R.id.scrollView)

        btnBookmark = findViewById(R.id.btnBookmark)
        btnShare = findViewById(R.id.btnShare)
        btnTop = findViewById(R.id.btnTop)

        secIntro = findViewById(R.id.secIntro)
        secKey = findViewById(R.id.secKey)
        secAnalysis = findViewById(R.id.secAnalysis)
        secConclusion = findViewById(R.id.secConclusion)

        findViewById<Button>(R.id.btnIntro).setOnClickListener {
            scrollView.smoothScrollTo(0, secIntro.top)
        }

        findViewById<Button>(R.id.btnKey).setOnClickListener {
            scrollView.smoothScrollTo(0, secKey.top)
        }

        findViewById<Button>(R.id.btnAnalysis).setOnClickListener {
            scrollView.smoothScrollTo(0, secAnalysis.top)
        }

        findViewById<Button>(R.id.btnConclusion).setOnClickListener {
            scrollView.smoothScrollTo(0, secConclusion.top)
        }

        btnTop.setOnClickListener {
            scrollView.smoothScrollTo(0,0)
        }

        btnBookmark.setOnClickListener {

            bookmarked = !bookmarked

            if(bookmarked){
                btnBookmark.text="★"
                Toast.makeText(this,"Article Bookmarked",Toast.LENGTH_SHORT).show()
            }else{
                btnBookmark.text="☆"
                Toast.makeText(this,"Bookmark Removed",Toast.LENGTH_SHORT).show()
            }
        }

        btnShare.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type="text/plain"
            intent.putExtra(Intent.EXTRA_TEXT,
                "Check out this article: The Future of Artificial Intelligence")

            startActivity(Intent.createChooser(intent,"Share via"))

        }

    }
}