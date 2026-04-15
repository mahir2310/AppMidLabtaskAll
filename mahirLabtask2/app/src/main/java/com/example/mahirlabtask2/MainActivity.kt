package com.example.mahirlabtask2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // UI Elements
    private lateinit var loginContainer: LinearLayout
    private lateinit var profileCardContainer: LinearLayout
    private lateinit var loadingProgressBar: ProgressBar

    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var logoutButton: Button
    private lateinit var forgotPasswordText: TextView

    // Hardcoded credentials
    private val VALID_USERNAME = "admin"
    private val VALID_PASSWORD = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize UI elements
        initializeViews()

        // Set up event listeners
        setupEventListeners()
    }

    private fun initializeViews() {
        loginContainer = findViewById(R.id.loginContainer)
        profileCardContainer = findViewById(R.id.profileCardContainer)
        loadingProgressBar = findViewById(R.id.loadingProgressBar)

        usernameInput = findViewById(R.id.usernameInput)
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)
        logoutButton = findViewById(R.id.logoutButton)
        forgotPasswordText = findViewById(R.id.forgotPasswordText)
    }

    private fun setupEventListeners() {
        // Login button click listener
        loginButton.setOnClickListener {
            handleLogin()
        }

        // Logout button click listener
        logoutButton.setOnClickListener {
            handleLogout()
        }

        // Forgot password text click listener
        forgotPasswordText.setOnClickListener {
            handleForgotPassword()
        }
    }

    private fun handleLogin() {
        val username = usernameInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        // Validate inputs are not empty
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate credentials
        if (username == VALID_USERNAME && password == VALID_PASSWORD) {
            // Show loading progress bar
            showLoadingProgress()

            // Simulate loading delay (2 seconds)
            loginButton.postDelayed({
                hideLoadingProgress()
                showProfileCard()
            }, 2000)
        } else {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show()
        }
    }

    private fun handleLogout() {
        // Hide profile card and show login form
        profileCardContainer.visibility = LinearLayout.GONE
        loginContainer.visibility = LinearLayout.VISIBLE

        // Clear input fields
        usernameInput.text.clear()
        passwordInput.text.clear()

        // Show logout message
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
    }

    private fun handleForgotPassword() {
        Toast.makeText(this, "Password reset link sent to your email", Toast.LENGTH_LONG).show()
    }

    private fun showLoadingProgress() {
        loadingProgressBar.visibility = ProgressBar.VISIBLE
        loginButton.isEnabled = false
    }

    private fun hideLoadingProgress() {
        loadingProgressBar.visibility = ProgressBar.GONE
        loginButton.isEnabled = true
    }

    private fun showProfileCard() {
        // Hide login container and show profile card
        loginContainer.visibility = LinearLayout.GONE
        profileCardContainer.visibility = LinearLayout.VISIBLE
    }
}

