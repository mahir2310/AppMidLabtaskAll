# Login & Profile Card App - Lab Task 02 - Complete Guide

## 🎯 Project Overview

The app has been successfully created with a complete login and profile card system. The application features:
- A login form with username and password input
- Credential validation (admin/1234)
- Loading progress animation
- Profile card display with user information
- Logout functionality

## 📁 Project Structure

```
mahirLabtask2/
├── app/src/main/
│   ├── java/com/example/mahirlabtask2/
│   │   └── MainActivity.kt          # Main activity with event handling
│   └── res/
│       ├── drawable/                 # Drawable resources (backgrounds, shapes)
│       │   ├── edit_text_background.xml
│       │   ├── button_background.xml
│       │   ├── profile_card_background.xml
│       │   └── logout_button_background.xml
│       ├── layout/
│       │   └── activity_main.xml     # Main UI layout (RelativeLayout)
│       ├── values/
│       │   ├── colors.xml            # Color definitions
│       │   └── strings.xml           # String resources
│       └── mipmap-*/                 # App icons (already present)
```

## 🎨 UI Components Implemented

### 1. **Login Container**
   - App Logo/Icon (ImageView) - centered
   - Welcome Text - "Welcome Back!"
   - Username EditText - with border background
   - Password EditText - with password input type
   - Forgot Password Link - clickable text
   - Login Button - blue rounded button

### 2. **Profile Card Container (Initially Hidden)**
   - User Avatar (ImageView)
   - User Name (TextView)
   - User Email (TextView)
   - User Bio (TextView)
   - Logout Button - red rounded button

### 3. **Loading Progress Bar**
   - Centered in parent
   - Shows during login authentication

## ⚙️ Resources Guide

### Where to Add Images

**Location:** `app/src/main/res/` - Create a `drawable` folder if needed

1. **App Logo/Icon**
   - Used by `@id/appLogo` and `@id/userAvatar`
   - Currently using: `@drawable/ic_launcher_foreground`
   - To replace: Add your image as `app_logo.webp` and update layout reference
   - Recommended: Use `.webp` format (160x160 dp)

2. **Example: Adding a Custom Logo**
   ```
   Step 1: Add your logo image to: app/src/main/res/drawable/app_logo.webp
   Step 2: In activity_main.xml, change:
           android:src="@drawable/ic_launcher_foreground"
           to:
           android:src="@drawable/app_logo"
   ```

### Drawable Resources Created

All drawable resources are **shape-based XML files** (not image files):

1. **edit_text_background.xml** - White background with gray border and rounded corners
2. **button_background.xml** - Blue button background with rounded corners
3. **profile_card_background.xml** - Light gray card background with subtle border
4. **logout_button_background.xml** - Red button background for logout

**Note:** These are XML drawable resources. No image files needed!

### String Resources

Location: `app/src/main/res/values/strings.xml`

Current strings defined:
- `welcome_back` - "Welcome Back!"
- `username_hint` - "Username"
- `password_hint` - "Password"
- `forgot_password` - "Forgot Password?"
- `login_button` - "Login"
- `logout_button` - "Logout"
- `user_avatar` - "User Avatar"

### Color Resources

Location: `app/src/main/res/values/colors.xml`

Colors defined:
- `primary_blue` - #1976D2 (Login and forgot password link)
- `button_blue` - #1976D2 (Login button)
- `logout_red` - #E63946 (Logout button)
- `card_background` - #F5F5F5 (Profile card)
- `edit_text_border` - #CCCCCC (EditText and card borders)

## 🔑 Key Features

### 1. **Login Functionality**
   - Valid credentials: username = "admin", password = "1234"
   - Shows loading progress bar for 2 seconds
   - Displays error toast for invalid credentials
   - Clears fields after logout

### 2. **Forgot Password**
   - Clicking "Forgot Password?" shows toast: "Password reset link sent to your email"

### 3. **Logout**
   - Hides profile card, shows login form
   - Clears input fields
   - Shows success message

## 📝 Important Code Locations

### MainActivity.kt
- **handleLogin()** - Validates credentials and shows profile card
- **handleLogout()** - Returns to login screen
- **handleForgotPassword()** - Shows toast message
- **showLoadingProgress()** - Displays loading animation
- **showProfileCard()** - Switches UI visibility

## 🎯 How to Customize

### Change Credentials
In `MainActivity.kt`, line 31-32:
```kotlin
private val VALID_USERNAME = "admin"   // Change this
private val VALID_PASSWORD = "1234"    // Change this
```

### Change Colors
In `app/src/main/res/values/colors.xml`:
```xml
<color name="primary_blue">#1976D2</color>  <!-- Change hex color -->
<color name="logout_red">#E63946</color>    <!-- Change hex color -->
```

### Change Text
In `app/src/main/res/values/strings.xml`:
```xml
<string name="welcome_back">Welcome Back!</string>  <!-- Change text -->
```

## 🚀 Building & Running

The project has been successfully built. To run it:

1. **In Android Studio:**
   - Click the green play button (Run)
   - Select an emulator or connected device

2. **From Terminal:**
   ```
   ./gradlew build          # Build the project
   ./gradlew installDebug   # Install debug APK
   ```

## ✅ What Was Already Done

✓ Created RelativeLayout with proper positioning  
✓ Implemented login form UI with EditTexts  
✓ Created profile card container (initially hidden)  
✓ Added drawable backgrounds (XML shapes)  
✓ Implemented credential validation  
✓ Added loading progress indicator  
✓ Implemented logout functionality  
✓ Added toast messages for user feedback  
✓ Set up all event listeners  

## 📌 Next Steps (For Future Enhancement)

1. Replace hardcoded credentials with backend API
2. Add password strength indicator
3. Implement "Remember Me" checkbox
4. Add animations when switching screens
5. Add profile picture upload functionality
6. Implement actual password reset flow

## 🐛 Troubleshooting

**Issue:** EditText backgrounds not showing
- **Solution:** Ensure drawable resources are in `app/src/main/res/drawable/`

**Issue:** Colors not applying
- **Solution:** Make sure colors.xml is in `app/src/main/res/values/`

**Issue:** App crashes on login
- **Solution:** Ensure all UI element IDs in MainActivity.kt match activity_main.xml

## 📱 Testing Credentials

| Field | Value |
|-------|-------|
| Username | admin |
| Password | 1234 |

Try with wrong credentials to see the error toast!

---

**Lab Task 02 - Complete! ✅**

All requirements have been fulfilled. The app is ready to be pushed to GitHub.

