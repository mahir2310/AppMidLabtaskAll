# 🖼️ Step-by-Step: Adding Custom Images & Resources

## 📸 Adding a Custom App Logo

### Method 1: Using Android Studio UI (Recommended)

**Step 1: Open the Resource Manager**
1. In Android Studio, go to: **View** → **Tool Windows** → **Resource Manager**
2. Or press: **Cmd+Shift+A** (Mac) / **Ctrl+Shift+A** (Windows) and search for "Resource Manager"

**Step 2: Import Your Image**
1. Click the **+** button in the Resource Manager
2. Select **Import Drawables**
3. Choose your logo image file (PNG, JPG, or WebP)
4. Click **Next**
5. Leave resolution set to: **xxxhdpi**
6. Name it: `app_logo`
7. Click **Import**

Android Studio will automatically create the necessary density folders (hdpi, mdpi, xhdpi, etc.)

**Step 3: Update the Layout**
1. Open: `app/src/main/res/layout/activity_main.xml`
2. Find the line with app logo (around line 21):
   ```xml
   android:src="@drawable/ic_launcher_foreground"
   ```
3. Replace with:
   ```xml
   android:src="@drawable/app_logo"
   ```
4. Find the user avatar line (around line 94) and do the same

**Step 4: Rebuild**
- Click: **Build** → **Rebuild Project**

### Method 2: Manual File Addition

**Step 1: Prepare Your Image**
- Format: PNG (8-16 KB) or WebP (smaller)
- Size: 100x100 pixels or 128x128 pixels
- Use 32-bit PNG with transparency if needed

**Step 2: Add to Project Manually**
1. Open File Explorer
2. Navigate to: `C:\Users\LENOVO\AndroidStudioProjects\mahirLabtask2\app\src\main\res\`
3. Create a folder: `drawable` (if it doesn't exist)
4. Place your image file here, named: `app_logo.png` or `app_logo.webp`

**Step 3: Refresh Android Studio**
1. In Android Studio, right-click on: **app/res**
2. Select: **Synchronize** or press **Ctrl+Alt+Y**

**Step 4: Update Layout**
```xml
<!-- Change this: -->
android:src="@drawable/ic_launcher_foreground"

<!-- To this: -->
android:src="@drawable/app_logo"
```

## 🎭 Adding Multiple Images

### Adding Both Logo and Avatar

**Logo location:** `app/src/main/res/drawable/app_logo.webp`

**Avatar location:** `app/src/main/res/drawable/user_avatar.webp`

**Update activity_main.xml:**
```xml
<!-- Line ~21 - App Logo -->
<ImageView
    android:id="@+id/appLogo"
    android:src="@drawable/app_logo"
    ... />

<!-- Line ~94 - User Avatar -->
<ImageView
    android:id="@+id/userAvatar"
    android:src="@drawable/user_avatar"
    ... />
```

## 📁 Folder Structure Reference

After adding images, your structure should look like:
```
app/src/main/res/
├── drawable/              ← Your images here
│   ├── app_logo.webp
│   ├── user_avatar.webp
│   ├── button_background.xml
│   ├── edit_text_background.xml
│   ├── profile_card_background.xml
│   └── logout_button_background.xml
├── drawable-hdpi/         ← Auto-created for densities
├── drawable-mdpi/
├── drawable-xhdpi/
├── drawable-xxhdpi/
├── drawable-xxxhdpi/
├── layout/
│   └── activity_main.xml
├── values/
│   ├── colors.xml
│   └── strings.xml
└── mipmap-*/
    └── ic_launcher.webp
```

## 🎨 Adding Colors to colors.xml

**File location:** `app/src/main/res/values/colors.xml`

### Current Colors (Already Added)
```xml
<color name="primary_blue">#1976D2</color>
<color name="button_blue">#1976D2</color>
<color name="logout_red">#E63946</color>
<color name="card_background">#F5F5F5</color>
<color name="edit_text_border">#CCCCCC</color>
```

### How to Add More Colors
1. Open: `app/src/main/res/values/colors.xml`
2. Add new color entries:
```xml
<resources>
    <!-- Existing colors -->
    <color name="primary_blue">#1976D2</color>
    
    <!-- New colors you want to add -->
    <color name="accent_purple">#9C27B0</color>
    <color name="text_dark">#212121</color>
    <color name="text_light">#757575</color>
    <color name="success_green">#4CAF50</color>
</resources>
```

### Common Colors by Name
```
Blues:        #1976D2, #42A5F5, #0D47A1
Reds:         #E63946, #F44336, #D32F2F
Greens:       #4CAF50, #66BB6A, #2E7D32
Purples:      #9C27B0, #AB47BC, #6A1B9A
Oranges:      #FF9800, #FFA726, #E65100
Grays:        #BDBDBD, #757575, #424242
```

## ✏️ Adding Strings to strings.xml

**File location:** `app/src/main/res/values/strings.xml`

### Current Strings (Already Added)
```xml
<string name="app_name">mahirLabtask2</string>
<string name="welcome_back">Welcome Back!</string>
<string name="username_hint">Username</string>
<string name="password_hint">Password</string>
<string name="forgot_password">Forgot Password?</string>
<string name="login_button">Login</string>
<string name="logout_button">Logout</string>
<string name="user_avatar">User Avatar</string>
```

### How to Add More Strings
```xml
<resources>
    <!-- Existing -->
    <string name="app_name">mahirLabtask2</string>
    
    <!-- New strings -->
    <string name="error_invalid_credentials">Invalid username or password</string>
    <string name="error_empty_fields">Please fill all fields</string>
    <string name="success_login">Login successful!</string>
    <string name="success_logout">Logged out successfully</string>
    <string name="reset_email_sent">Password reset link sent to your email</string>
</resources>
```

## 🎯 Using String Resources in Code

**In MainActivity.kt:**
```kotlin
// Instead of hardcoding strings
Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()

// Use string resources
Toast.makeText(this, getString(R.string.error_invalid_credentials), Toast.LENGTH_SHORT).show()
```

## 🖌️ Creating Custom Drawable Shapes

### Example: Custom Button Style

**Create file:** `app/src/main/res/drawable/custom_button.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="@color/primary_blue" />
    <corners android:radius="12dp" />
    <stroke
        android:width="1dp"
        android:color="#FFFFFF" />
</shape>
```

**Use in layout:**
```xml
<Button
    android:background="@drawable/custom_button"
    ... />
```

## 📦 Organizing Drawable Resources

### Keep drawable folder organized:
```
drawable/
├── backgrounds/
│   ├── edit_text_background.xml
│   ├── button_background.xml
│   └── profile_card_background.xml
├── icons/
│   ├── app_logo.webp
│   └── user_avatar.webp
└── shapes/
    └── custom_button.xml
```

**Note:** Android doesn't support subfolders in res/drawable/. Keep flat structure.

## 🔄 Replace Existing Resources

### To change the app icon:
1. **Old path:** `app/src/main/res/mipmap-*/ic_launcher.webp`
2. **New path:** Add your icon to all mipmap folders:
   - mipmap-hdpi/
   - mipmap-mdpi/
   - mipmap-xhdpi/
   - mipmap-xxhdpi/
   - mipmap-xxxhdpi/

### Or use Android Studio method:
1. Right-click on **app** folder
2. New → **Image Asset**
3. Upload your icon
4. Studio creates all sizes automatically

## 🌍 Adding Dark Mode Support

### Create Dark Colors

**File:** `app/src/main/res/values-night/colors.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Dark mode colors -->
    <color name="primary_blue">#64B5F6</color>
    <color name="card_background">#1E1E1E</color>
    <color name="edit_text_border">#424242</color>
    <color name="text_dark">#E0E0E0</color>
</resources>
```

Android automatically switches colors based on device settings!

## 🚀 Image Format Guide

### WebP (Recommended)
- ✅ Smallest file size
- ✅ Better compression
- ✅ Supports transparency
- ✅ Better quality than PNG
- Size: ~2-3 KB for logo

### PNG
- ✅ Standard format
- ✅ Supports transparency
- ✅ Good quality
- Size: ~5-8 KB for logo

### JPG
- ✅ Good for photos
- ✅ Smaller than PNG
- ❌ No transparency
- Size: ~2-5 KB

**Conversion:**
- Use free tools like: https://cloudconvert.com/
- Or use ImageMagick: `convert image.png image.webp`

## 💾 File Paths for Quick Reference

| Item | Path |
|------|------|
| App Logo | `app/src/main/res/drawable/app_logo.webp` |
| User Avatar | `app/src/main/res/drawable/user_avatar.webp` |
| Colors | `app/src/main/res/values/colors.xml` |
| Strings | `app/src/main/res/values/strings.xml` |
| Layout | `app/src/main/res/layout/activity_main.xml` |
| MainActivity | `app/src/main/java/com/example/mahirlabtask2/MainActivity.kt` |
| Build config | `app/build.gradle.kts` |

## ✅ Checklist

- [ ] Image files prepared (PNG or WebP format)
- [ ] Image size appropriate (~100x100 dp)
- [ ] Added to `drawable/` folder
- [ ] Layout updated with correct `android:src`
- [ ] Project rebuilt successfully
- [ ] No red errors in Android Studio
- [ ] Colors defined in `colors.xml`
- [ ] Strings defined in `strings.xml`
- [ ] Dark mode colors added (optional)
- [ ] Tested on emulator/device

## 🐛 Troubleshooting

| Problem | Solution |
|---------|----------|
| Image not showing | Check file name matches layout reference |
| Error: "Cannot resolve symbol" | Rebuild project (Build → Rebuild) |
| Pixelated image | Use higher resolution source |
| Color not changing | Verify colors.xml has your color |
| String reference error | Check strings.xml has the key |
| App crashes on startup | Check drawable file exists |

## 📞 Quick Help

**Need to change button color?**
→ Edit `colors.xml` - change `button_blue` hex value

**Want different login text?**
→ Edit `strings.xml` - change `welcome_back` value

**Need new background for inputs?**
→ Edit `edit_text_background.xml` - modify border/color

**Want custom font?**
→ Add .ttf file to `assets/fonts/` and use in code

---

**You're all set! Happy customizing! 🎨**

