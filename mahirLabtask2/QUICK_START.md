# ✅ Lab Task 02 - QUICK START GUIDE

## 📌 What's Been Completed

Your **Login & Profile Card App** is now fully functional! Here's what's implemented:

### ✓ Features Working
- ✅ Login form with username & password inputs
- ✅ Credential validation (admin / 1234)
- ✅ Loading progress animation (2 seconds)
- ✅ Profile card display with user info
- ✅ Logout functionality
- ✅ Toast notifications for user feedback
- ✅ Beautiful UI with RelativeLayout
- ✅ Professional styling with rounded corners

## 🎮 Test the App

### Login Credentials
- **Username:** `admin`
- **Password:** `1234`

### Test Cases
1. **Valid Login:** Use admin/1234 → See loading bar → Profile card appears
2. **Invalid Login:** Use any other credentials → Error toast appears
3. **Forgot Password:** Click link → Toast shows "Password reset link sent..."
4. **Logout:** Click logout button → Returns to login screen

## 📂 Key Files

| File | Purpose |
|------|---------|
| `MainActivity.kt` | Event handling & logic |
| `activity_main.xml` | UI Layout (RelativeLayout) |
| `colors.xml` | Color definitions |
| `strings.xml` | Text strings |
| `drawable/*.xml` | Button & background shapes |

## 🎨 Where to Add Images

### To Add Custom Logo
1. **Add file:** Paste your logo image to `app/src/main/res/drawable/`
   - Name it: `app_logo.webp` (or `.png`)
   - Size: ~100x100 dp recommended
   
2. **Update layout:** Open `activity_main.xml`
   - Find line: `android:src="@drawable/ic_launcher_foreground"`
   - Change to: `android:src="@drawable/app_logo"`
   - Do this for BOTH the app logo (line ~21) and user avatar (line ~94)

### Supported Image Formats
- `.webp` - Modern, optimized format (recommended)
- `.png` - Standard format
- `.jpg` - For photos

## 🎯 Common Customizations

### Change Login Credentials
**File:** `MainActivity.kt` (Lines 31-32)
```kotlin
private val VALID_USERNAME = "admin"    // Change this
private val VALID_PASSWORD = "1234"     // Change this
```

### Change Button Colors
**File:** `colors.xml`
```xml
<color name="button_blue">#1976D2</color>    <!-- Login button color -->
<color name="logout_red">#E63946</color>     <!-- Logout button color -->
```

### Change App Text
**File:** `strings.xml`
```xml
<string name="welcome_back">Welcome Back!</string>
<string name="login_button">Login</string>
```

### Change Border Colors
**File:** `colors.xml`
```xml
<color name="edit_text_border">#CCCCCC</color>
```

## 🏗️ Project Structure
```
mahirLabtask2/
├── app/src/main/
│   ├── java/com/example/mahirlabtask2/
│   │   └── MainActivity.kt
│   ├── res/
│   │   ├── drawable/               ← Add images here
│   │   │   ├── button_background.xml
│   │   │   ├── edit_text_background.xml
│   │   │   ├── profile_card_background.xml
│   │   │   └── logout_button_background.xml
│   │   ├── layout/
│   │   │   └── activity_main.xml
│   │   ├── values/
│   │   │   ├── colors.xml          ← Customize colors here
│   │   │   └── strings.xml         ← Customize text here
│   │   └── mipmap-*/               (App icons)
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## 📱 Build & Run

### In Android Studio
- Click green **Play** button
- Select emulator or device
- App will install and run

### In Terminal
```bash
cd C:\Users\LENOVO\AndroidStudioProjects\mahirLabtask2
.\gradlew.bat build        # Build the app
```

## 📚 Full Guides Available

1. **LAB_TASK_GUIDE.md** - Complete documentation
2. **RESOURCES_GUIDE.md** - Detailed resource customization

## 🔍 Troubleshooting

| Problem | Solution |
|---------|----------|
| App crashes | Check that all drawable files exist |
| Colors not showing | Verify colors.xml is in `values/` folder |
| Images not visible | Ensure image files are in `drawable/` folder |
| EditTexts look plain | Drawable backgrounds might not be loading |

## 🚀 Next Steps

1. **Test the app** with the provided credentials
2. **Add custom logo** following the guide above
3. **Customize colors** to match your branding
4. **Update credentials** with your own
5. **Push to GitHub** when ready

## 📋 Resources Already Included

### Colors
- ✅ Primary Blue (#1976D2)
- ✅ Button Blue (#1976D2)
- ✅ Logout Red (#E63946)
- ✅ Card Background (#F5F5F5)
- ✅ Border Color (#CCCCCC)

### Strings
- ✅ Welcome Back
- ✅ Username/Password hints
- ✅ Button labels
- ✅ Forgot password link

### Drawables (XML Shapes)
- ✅ EditText backgrounds
- ✅ Button backgrounds
- ✅ Profile card styling
- ✅ Logout button styling

## ✨ Features Implemented

### Login Flow
1. User enters username and password
2. Click "Login" button
3. Credentials validated against hardcoded "admin"/"1234"
4. If invalid → Error toast
5. If valid → Loading bar shows for 2 seconds
6. Profile card appears

### Forgot Password
- Click "Forgot Password?" link
- Toast shows: "Password reset link sent to your email"

### Logout
- Click logout button
- Profile card hides
- Login form reappears
- Fields cleared

## 💡 Pro Tips

- Store custom images in highest resolution you have
- Android automatically scales for different screen sizes
- Use `.webp` format for smaller file sizes
- Test on different device sizes (phone, tablet)
- Use meaningful color names in colors.xml

## 📞 File Reference

### Need to add an image?
→ See **RESOURCES_GUIDE.md** - Complete image customization guide

### Need to understand the code?
→ See **LAB_TASK_GUIDE.md** - Full documentation

### Need quick answers?
→ This file! ← You are here

---

**App Status:** ✅ COMPLETE & READY TO USE

Push to GitHub when you're satisfied with customizations!

