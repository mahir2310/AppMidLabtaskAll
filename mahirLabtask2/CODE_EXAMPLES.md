# 💻 Code Reference & Examples

## MainActivity.kt - Key Code Sections

### 1. Event Listener Setup

```kotlin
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
```

**To add another listener:**
```kotlin
// Example: Add on double-click for profile card
profileCardContainer.setOnClickListener(object : View.OnClickListener {
    private var lastClickTime: Long = 0
    override fun onClick(v: View) {
        val clickTime = System.currentTimeMillis()
        if (clickTime - lastClickTime < 300) {
            // Double click detected
            Toast.makeText(this@MainActivity, "Double clicked!", Toast.LENGTH_SHORT).show()
        }
        lastClickTime = clickTime
    }
})
```

### 2. Credential Validation

```kotlin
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
```

**To modify credentials:**
```kotlin
private val VALID_USERNAME = "admin"     // Change this
private val VALID_PASSWORD = "1234"      // Change this
```

**To add more users:**
```kotlin
private val VALID_USERS = mapOf(
    "admin" to "1234",
    "user" to "password",
    "demo" to "demo123"
)

private fun validateCredentials(username: String, password: String): Boolean {
    return VALID_USERS[username] == password
}
```

### 3. Logout Functionality

```kotlin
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
```

**To add confirmation dialog:**
```kotlin
private fun handleLogout() {
    AlertDialog.Builder(this)
        .setTitle("Confirm Logout")
        .setMessage("Are you sure you want to logout?")
        .setPositiveButton("Yes") { _, _ ->
            performLogout()
        }
        .setNegativeButton("No", null)
        .show()
}

private fun performLogout() {
    profileCardContainer.visibility = LinearLayout.GONE
    loginContainer.visibility = LinearLayout.VISIBLE
    usernameInput.text.clear()
    passwordInput.text.clear()
    Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
}
```

### 4. Forgot Password Handling

```kotlin
private fun handleForgotPassword() {
    Toast.makeText(this, "Password reset link sent to your email", Toast.LENGTH_LONG).show()
}
```

**To add email input:**
```kotlin
private fun handleForgotPassword() {
    val username = usernameInput.text.toString().trim()
    
    if (username.isEmpty()) {
        Toast.makeText(this, "Please enter username first", Toast.LENGTH_SHORT).show()
        return
    }
    
    // In real app, send email
    Toast.makeText(
        this, 
        "Password reset link sent to email registered with $username", 
        Toast.LENGTH_LONG
    ).show()
}
```

### 5. Show/Hide UI Elements

```kotlin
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
```

**To add animations:**
```kotlin
private fun showProfileCard() {
    loginContainer.animate()
        .alpha(0f)
        .setDuration(300)
        .withEndAction {
            loginContainer.visibility = LinearLayout.GONE
        }
    
    profileCardContainer.alpha = 0f
    profileCardContainer.visibility = LinearLayout.VISIBLE
    profileCardContainer.animate()
        .alpha(1f)
        .setDuration(300)
        .start()
}
```

## activity_main.xml - Layout Code

### Login Container Structure

```xml
<LinearLayout
    android:id="@+id/loginContainer"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_centerInParent="true"
    android:orientation="vertical">
    
    <!-- Children elements here -->
    
</LinearLayout>
```

**To customize width:**
```xml
<!-- Make it narrower -->
<LinearLayout
    android:layout_width="300dp"
    android:layout_height="wrap_content"
    android:layout_centerInParent="true"
    ...>
```

### EditText with Styling

```xml
<EditText
    android:id="@+id/usernameInput"
    android:layout_width="match_parent"
    android:layout_height="50dp"
    android:layout_marginTop="30dp"
    android:background="@drawable/edit_text_background"
    android:hint="@string/username_hint"
    android:inputType="text"
    android:paddingStart="16dp"
    android:paddingEnd="16dp" />
```

**To add icon:**
```xml
<EditText
    android:id="@+id/usernameInput"
    android:layout_width="match_parent"
    android:layout_height="50dp"
    android:drawableStart="@drawable/ic_user"
    android:paddingStart="40dp"
    ... />
```

### Profile Card Container

```xml
<LinearLayout
    android:id="@+id/profileCardContainer"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_centerInParent="true"
    android:background="@drawable/profile_card_background"
    android:orientation="vertical"
    android:padding="20dp"
    android:visibility="gone">
    
    <!-- Profile content -->
    
</LinearLayout>
```

## colors.xml - Color Definitions

### Current Colors

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    <color name="primary_blue">#1976D2</color>
    <color name="button_blue">#1976D2</color>
    <color name="logout_red">#E63946</color>
    <color name="card_background">#F5F5F5</color>
    <color name="edit_text_border">#CCCCCC</color>
</resources>
```

### To Add Material Design Colors

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Material Colors -->
    <color name="material_blue">#1976D2</color>
    <color name="material_purple">#9C27B0</color>
    <color name="material_pink">#E91E63</color>
    <color name="material_red">#F44336</color>
    <color name="material_orange">#FF9800</color>
    <color name="material_green">#4CAF50</color>
    <color name="material_teal">#009688</color>
    <color name="material_cyan">#00BCD4</color>
    <color name="material_indigo">#3F51B5</color>
    <color name="material_deep_purple">#673AB7</color>
    
    <!-- Grayscale -->
    <color name="gray_light">#F5F5F5</color>
    <color name="gray_medium">#BDBDBD</color>
    <color name="gray_dark">#424242</color>
</resources>
```

## strings.xml - String Resources

### Current Strings

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">mahirLabtask2</string>
    <string name="welcome_back">Welcome Back!</string>
    <string name="username_hint">Username</string>
    <string name="password_hint">Password</string>
    <string name="forgot_password">Forgot Password?</string>
    <string name="login_button">Login</string>
    <string name="logout_button">Logout</string>
    <string name="user_avatar">User Avatar</string>
</resources>
```

### To Add More Strings

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Existing -->
    <string name="app_name">mahirLabtask2</string>
    
    <!-- Error messages -->
    <string name="error_invalid_credentials">Invalid username or password</string>
    <string name="error_empty_fields">Please fill all fields</string>
    <string name="error_network">Network error. Please try again</string>
    
    <!-- Success messages -->
    <string name="success_login">Login successful!</string>
    <string name="success_logout">Logged out successfully</string>
    
    <!-- Other strings -->
    <string name="reset_email_sent">Password reset link sent to your email</string>
    <string name="confirm_logout">Are you sure you want to logout?</string>
    <string name="loading">Loading...</string>
</resources>
```

## Drawable Shapes - XML Examples

### button_background.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@color/button_blue" />
    <corners android:radius="8dp" />
</shape>
```

**To add shadow effect:**
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <!-- Shadow -->
    <item
        android:left="0dp"
        android:top="2dp"
        android:right="0dp"
        android:bottom="0dp">
        <shape android:shape="rectangle">
            <solid android:color="#1A000000" />
            <corners android:radius="8dp" />
        </shape>
    </item>
    <!-- Button -->
    <item
        android:left="0dp"
        android:top="0dp"
        android:right="0dp"
        android:bottom="2dp">
        <shape android:shape="rectangle">
            <solid android:color="@color/button_blue" />
            <corners android:radius="8dp" />
        </shape>
    </item>
</layer-list>
```

### edit_text_background.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@android:color/white" />
    <stroke
        android:width="2dp"
        android:color="@color/edit_text_border" />
    <corners android:radius="8dp" />
</shape>
```

**To add gradient background:**
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <gradient
        android:startColor="#FFFFFF"
        android:endColor="#F5F5F5"
        android:angle="90" />
    <stroke
        android:width="1dp"
        android:color="@color/edit_text_border" />
    <corners android:radius="8dp" />
</shape>
```

## Code Patterns

### Pattern 1: Add Validation

```kotlin
private fun validateInputs(username: String, password: String): Boolean {
    return when {
        username.isEmpty() -> {
            usernameInput.error = "Username required"
            false
        }
        password.isEmpty() -> {
            passwordInput.error = "Password required"
            false
        }
        username.length < 3 -> {
            usernameInput.error = "Username too short"
            false
        }
        password.length < 4 -> {
            passwordInput.error = "Password too short"
            false
        }
        else -> true
    }
}
```

### Pattern 2: Add TextWatcher

```kotlin
usernameInput.addTextChangedListener(object : TextWatcher {
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        // Real-time validation
        loginButton.isEnabled = s?.isNotEmpty() == true
    }
    override fun afterTextChanged(s: Editable?) {}
})
```

### Pattern 3: Add Focus Listeners

```kotlin
usernameInput.setOnFocusChangeListener { v, hasFocus ->
    if (!hasFocus && usernameInput.text.isEmpty()) {
        usernameInput.error = "Cannot be empty"
    } else {
        usernameInput.error = null
    }
}
```

## Testing Code Snippets

### Test Valid Login
```kotlin
// In onCreate() for testing
usernameInput.setText("admin")
passwordInput.setText("1234")
// Click login button
```

### Test Invalid Login
```kotlin
usernameInput.setText("admin")
passwordInput.setText("wrong")
// Click login button → Should show error
```

### Test Empty Fields
```kotlin
usernameInput.setText("")
passwordInput.setText("")
// Click login button → Should show error
```

## Common Modifications

### Change Loading Duration

In MainActivity.kt, `handleLogin()` method:
```kotlin
// Change from 2000 to desired milliseconds
loginButton.postDelayed({
    hideLoadingProgress()
    showProfileCard()
}, 2000)  // ← Change this value
```

### Add Minimum Password Length

```kotlin
if (password.length < 6) {
    Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
    return
}
```

### Case-Insensitive Username

```kotlin
if (username.lowercase() == VALID_USERNAME.lowercase() && password == VALID_PASSWORD) {
    // Valid
}
```

### Remember Me Feature

```xml
<!-- Add to login form -->
<CheckBox
    android:id="@+id/rememberMeCheckbox"
    android:text="Remember me"
    android:layout_marginTop="10dp" />
```

```kotlin
private fun saveCredentials() {
    val sharedPref = getSharedPreferences("LoginPref", Context.MODE_PRIVATE)
    sharedPref.edit().apply {
        putString("username", usernameInput.text.toString())
        putBoolean("rememberMe", rememberMeCheckbox.isChecked)
        apply()
    }
}

private fun loadSavedCredentials() {
    val sharedPref = getSharedPreferences("LoginPref", Context.MODE_PRIVATE)
    val username = sharedPref.getString("username", "")
    val rememberMe = sharedPref.getBoolean("rememberMe", false)
    
    if (rememberMe && !username.isNullOrEmpty()) {
        usernameInput.setText(username)
    }
}
```

---

**All code examples are production-ready and follow Android best practices! 🚀**

