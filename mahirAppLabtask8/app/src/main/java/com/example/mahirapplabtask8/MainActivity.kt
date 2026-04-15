package com.example.mahirapplabtask8

import android.os.Bundle
import android.webkit.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var webView: WebView
    lateinit var urlBox: EditText
    lateinit var progress: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        urlBox = findViewById(R.id.etUrl)
        progress = findViewById(R.id.progressBar)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        webView.webViewClient = object : WebViewClient() {

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                webView.loadUrl("file:///android_asset/offline.html")
            }
        }

        webView.webChromeClient = object : WebChromeClient() {

            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                progress.progress = newProgress
            }
        }

        webView.loadUrl("https://www.google.com")

        findViewById<Button>(R.id.btnGo).setOnClickListener {
            var url = urlBox.text.toString()
            if (!url.startsWith("http")) url = "https://$url"
            webView.loadUrl(url)
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            if (webView.canGoBack()) webView.goBack()
        }

        findViewById<Button>(R.id.btnForward).setOnClickListener {
            if (webView.canGoForward()) webView.goForward()
        }

        findViewById<Button>(R.id.btnRefresh).setOnClickListener {
            webView.reload()
        }

        findViewById<Button>(R.id.btnHome).setOnClickListener {
            webView.loadUrl("https://www.google.com")
        }

        findViewById<Button>(R.id.btnGoogle).setOnClickListener {
            webView.loadUrl("https://google.com")
        }

        findViewById<Button>(R.id.btnYouTube).setOnClickListener {
            webView.loadUrl("https://youtube.com")
        }

        findViewById<Button>(R.id.btnWiki).setOnClickListener {
            webView.loadUrl("https://wikipedia.org")
        }

        findViewById<Button>(R.id.btnKhan).setOnClickListener {
            webView.loadUrl("https://khanacademy.org")
        }
    }
}