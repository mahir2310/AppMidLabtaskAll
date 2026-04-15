# 📦 Resources Guide - Adding Images and Customizing the App

## 🎨 Understanding Android Resources

Resources in Android are organized by type and density in the `app/src/main/res/` folder:

```
res/
├── drawable/          # Vector graphics, shapes, images
├── drawable-hdpi/     # Images for high-density screens
├── drawable-mdpi/     # Images for medium-density screens
├── drawable-xhdpi/    # Images for extra high-density screens
├── layout/            # XML layout files
├── values/            # Colors, strings, styles, dimensions
└── mipmap-*/          # App icons in various densities
```

## 🖼️ Adding Custom Images/Icons

### Step 1: Prepare Your Image
- **Format:** PNG or WebP (WebP is more efficient)
- **Size Recommendations:**
  - Small icons: 24x24 dp
  - App logo: 100x100 dp to 128x128 dp
  - Avatar images: 80x80 dp to 100x100 dp
- **Path:** Use resolution-independent sizes (dp)

### Step 2: Add Image to Project

**Option A: Using Android Studio**
1. Right-click on `app/src/main/res/`
2. Select "New" → "Image Asset"
3. Choose your image file
4. Android Studio will automatically create different density versions

**Option B: Manual Addition**
1. Place your image in: `app/src/main/res/drawable/`
   - Example: `app_logo.webp`
2. Android Studio will automatically recognize it

### Step 3: Reference in Layout
In `activity_main.xml`:
```xml
<ImageView
    android:id="@+id/appLogo"
    android:layout_width="100dp"
    android:layout_height="100dp"
    android:src="@drawable/app_logo" />
```

## 📋 Where to Add Specific Resources

### For App Logo
**File location:** `app/src/main/res/drawable/app_logo.webp`

**Update in activity_main.xml:**
Find this line (around line 21):
```xml
android:src="@drawable/ic_launcher_foreground"
```
Change to:
```xml
android:src="@drawable/app_logo"
```

### For User Avatar
**File location:** `app/src/main/res/drawable/user_avatar.webp`

**Update in activity_main.xml:**
Find this line (around line 94):
```xml
android:src="@drawable/ic_launcher_foreground"
```
Change to:
```xml
android:src="@drawable/user_avatar"
```

### For Background Image
To add a background image to the entire screen:

1. **Add image:** `app/src/main/res/drawable/background.webp`

2. **Update activity_main.xml root element:**
```xml
<RelativeLayout
    android:background="@drawable/background"
    ...>
```

## 🎯 Current Drawable Resources (XML-Based)

These files already exist and need **NO image files**:

### 1. edit_text_background.xml
- **Location:** `app/src/main/res/drawable/edit_text_background.xml`
- **Purpose:** Background for EditText fields
- **Customization:** Edit in Android Studio to change border color or radius

### 2. button_background.xml
- **Location:** `app/src/main/res/drawable/button_background.xml`
- **Purpose:** Background for login button
- **Customization:** Change in colors.xml or modify the shape

### 3. profile_card_background.xml
- **Location:** `app/src/main/res/drawable/profile_card_background.xml`
- **Purpose:** Profile card styling
- **Customization:** Edit XML to change appearance

### 4. logout_button_background.xml
- **Location:** `app/src/main/res/drawable/logout_button_background.xml`
- **Purpose:** Red button for logout
- **Customization:** Modify color or radius

## 🎨 Customizing Colors

### Edit Colors
File: `app/src/main/res/values/colors.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Change these hex values -->
    <color name="primary_blue">#1976D2</color>
    <color name="button_blue">#1976D2</color>
    <color name="logout_red">#E63946</color>
    <color name="card_background">#F5F5F5</color>
    <color name="edit_text_border">#CCCCCC</color>
</resources>
```

### Popular Color Values
```
Dark Blue:       #1565C0
Light Blue:      #42A5F5
Green:           #4CAF50
Red:             #F44336
Orange:          #FF9800
Purple:          #9C27B0
Light Gray:      #ECEFF1
Dark Gray:       #37474F
```

## ✏️ Customizing Text (Strings)

File: `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">MyApp</string>
    <string name="welcome_back">Welcome Back!</string>
    <string name="username_hint">Enter Username</string>
    <string name="password_hint">Enter Password</string>
    <string name="forgot_password">Forgot Password?</string>
    <string name="login_button">Login</string>
    <string name="logout_button">Logout</string>
    <string name="user_avatar">User Avatar</string>
</resources>
```

## 🔧 Modifying XML Drawable Shapes

### Edit Button Background
File: `app/src/main/res/drawable/button_background.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@color/button_blue" />      <!-- Fill color -->
    <stroke                                              <!-- Border -->
        android:width="2dp"
        android:color="#FFFFFF" />
    <corners android:radius="8dp" />                   <!-- Corner radius -->
</shape>
```

**Customization Tips:**
- Change `android:color="@color/button_blue"` to a different color
- Increase/decrease `android:radius` for more/less rounded corners
- Add `android:width` to stroke for border thickness

## 📐 Adding Custom Dimensions

Create file: `app/src/main/res/values/dimens.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Text sizes -->
    <dimen name="text_title">28sp</dimen>
    <dimen name="text_subtitle">16sp</dimen>
    <dimen name="text_small">14sp</dimen>
    
    <!-- Spacing -->
    <dimen name="spacing_small">8dp</dimen>
    <dimen name="spacing_medium">16dp</dimen>
    <dimen name="spacing_large">24dp</dimen>
    
    <!-- Component sizes -->
    <dimen name="icon_size_small">24dp</dimen>
    <dimen name="icon_size_large">100dp</dimen>
    <dimen name="button_height">50dp</dimen>
</resources>
```

Then use in layout:
```xml
<TextView
    android:textSize="@dimen/text_title"
    android:layout_height="@dimen/button_height" />
```

## 🎭 Adding Styles (Optional)

Create file: `app/src/main/res/values/styles.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="EditTextStyle">
        <item name="android:textColor">#000000</item>
        <item name="android:textSize">16sp</item>
        <item name="android:padding">12dp</item>
        <item name="android:background">@drawable/edit_text_background</item>
    </style>
    
    <style name="ButtonStyle">
        <item name="android:textColor">#FFFFFF</item>
        <item name="android:textSize">16sp</item>
        <item name="android:background">@drawable/button_background</item>
    </style>
</resources>
```

Use in layout:
```xml
<EditText
    style="@style/EditTextStyle"
    android:hint="@string/username_hint" />
```

## 📦 Adding Third-Party Icons

### Using Material Icons
1. Visit: https://fonts.google.com/icons
2. Download the icon as SVG
3. Convert to Android Vector Drawable (VectorDrawable)
4. Place in `drawable/` folder
5. Use like: `android:src="@drawable/icon_name"`

### Using Icon Fonts
Alternatively, add Material Design Icon Library to `build.gradle.kts`:
```kotlin
dependencies {
    implementation("androidx.compose.material:material-icons-extended:1.5.0")
}
```

## 🌙 Dark Mode Support

Create file: `app/src/main/res/values-night/colors.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="primary_blue">#64B5F6</color>
    <color name="card_background">#212121</color>
    <color name="edit_text_border">#404040</color>
</resources>
```

Android automatically switches between light and dark versions!

## 🚀 Quick Checklist

- [ ] Have you added your logo image to `app/src/main/res/drawable/`?
- [ ] Did you update the `android:src` attribute in the layout?
- [ ] Are all color values defined in `colors.xml`?
- [ ] Do string resources match the layout references?
- [ ] Have you tested on different screen sizes?

## 📝 Common File Locations Reference

| Item | Location |
|------|----------|
| App Logo | `res/drawable/app_logo.webp` |
| User Avatar | `res/drawable/user_avatar.webp` |
| Button Backgrounds | `res/drawable/button_background.xml` |
| Colors | `res/values/colors.xml` |
| Strings | `res/values/strings.xml` |
| Layouts | `res/layout/activity_main.xml` |
| App Icons | `res/mipmap-*/ic_launcher.webp` |

---

**Happy Customizing! 🎨**

