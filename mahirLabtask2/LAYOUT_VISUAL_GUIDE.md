# 📐 Layout Structure & Visual Guide

## Login Screen Layout

```
┌─────────────────────────────────────┐
│                                     │
│          [📷 App Logo]              │  ← ImageView (100x100 dp)
│                                     │
│     Welcome Back!                   │  ← Title TextView
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 👤 Username                 │   │  ← EditText (50dp height)
│  └─────────────────────────────┘   │
│                                     │
│  ┌─────────────────────────────┐   │
│  │ 🔒 Password                 │   │  ← EditText (50dp height)
│  └─────────────────────────────┘   │
│                                     │
│                   Forgot Password?  │  ← Link (bottom right)
│                                     │
│     ┌─────────────────────────┐    │
│     │      LOGIN BUTTON       │    │  ← Blue Button (50dp)
│     └─────────────────────────┘    │
│                                     │
└─────────────────────────────────────┘
```

## Profile Card Layout (Shown After Login)

```
┌─────────────────────────────────────┐
│                                     │
│          [👤 User Avatar]           │  ← ImageView (100x100 dp)
│                                     │
│       Admin User                    │  ← User Name (20sp)
│                                     │
│     admin@example.com               │  ← User Email (14sp)
│                                     │
│   Welcome to your profile!          │  ← Bio (12sp)
│                                     │
│     ┌─────────────────────────┐    │
│     │     LOGOUT BUTTON       │    │  ← Red Button (50dp)
│     └─────────────────────────┘    │
│                                     │
└─────────────────────────────────────┘
```

## Component Hierarchy

```
RelativeLayout (Main Container)
├── LinearLayout (Login Container - ID: loginContainer)
│   ├── ImageView (App Logo)
│   ├── TextView (Welcome Text)
│   ├── EditText (Username Input)
│   ├── EditText (Password Input)
│   ├── TextView (Forgot Password Link)
│   └── Button (Login Button)
│
├── LinearLayout (Profile Card Container - ID: profileCardContainer)
│   ├── ImageView (User Avatar)
│   ├── TextView (User Name)
│   ├── TextView (User Email)
│   ├── TextView (User Bio)
│   └── Button (Logout Button)
│
└── ProgressBar (Loading Indicator - ID: loadingProgressBar)
```

## Visibility States

### Initial State
```
Login Container ↔ VISIBLE
Profile Card    ↔ GONE
Progress Bar    ↔ GONE
```

### During Login
```
Login Container ↔ VISIBLE
Profile Card    ↔ GONE
Progress Bar    ↔ VISIBLE (shows for 2 seconds)
```

### After Successful Login
```
Login Container ↔ GONE
Profile Card    ↔ VISIBLE
Progress Bar    ↔ GONE
```

### After Logout
```
Login Container ↔ VISIBLE (fields cleared)
Profile Card    ↔ GONE
Progress Bar    ↔ GONE
```

## RelativeLayout Positioning Used

```xml
<!-- Login Container - Centered in parent -->
<LinearLayout
    android:layout_centerInParent="true"
    ...>

<!-- Profile Card - Also centered -->
<LinearLayout
    android:layout_centerInParent="true"
    ...>

<!-- Progress Bar - Centered -->
<ProgressBar
    android:layout_centerInParent="true"
    ...>
```

## Spacing & Dimensions

| Element | Dimension | Notes |
|---------|-----------|-------|
| Logo Size | 100x100 dp | Centered horizontally |
| EditText Height | 50 dp | Full width with padding |
| Button Height | 50 dp | Full width |
| Title Top Margin | 20 dp | Below logo |
| Username Margin | 30 dp | Below title |
| Password Margin | 15 dp | Below username |
| Forgot Password Margin | 10 dp | Below password |
| Login Button Margin | 25 dp | Below password |
| Card Padding | 20 dp | Internal card spacing |
| Root Padding | 20 dp | Screen edges |

## Layer Stack (Z-order)

```
1. Bottom: RelativeLayout background
2. Middle: LinearLayout containers (login OR profile)
3. Top: ProgressBar (when visible)
```

## Text Styling

| Component | Size | Style |
|-----------|------|-------|
| Title | 28 sp | bold |
| Username/Password | - | normal |
| Forgot Password Link | 14 sp | colored (#1976D2) |
| User Name | 20 sp | bold |
| User Email | 14 sp | normal |
| User Bio | 12 sp | centered |

## Color Scheme

```
Primary Blue (#1976D2)
├── Login Button
├── Forgot Password Link
└── Logout Red (#E63946)
    └── Logout Button

Card Background (#F5F5F5)
├── Profile Card Background
└── Borders (#CCCCCC)

Text Colors
├── Default: #000000 (black)
├── Links: #1976D2 (primary blue)
└── On Buttons: #FFFFFF (white)
```

## Drawable Shapes Reference

### edit_text_background.xml
```
┌─────────────────────────┐
│ Border: Gray (#CCCCCC)  │
│ Radius: 8dp             │
│ Fill: White (#FFFFFF)   │
└─────────────────────────┘
```

### button_background.xml
```
┌─────────────────────────┐
│ Fill: Blue (#1976D2)    │
│ Radius: 8dp             │
│ No Border               │
└─────────────────────────┘
```

### profile_card_background.xml
```
┌─────────────────────────┐
│ Border: Light Gray      │
│ Radius: 12dp            │
│ Fill: Light (#F5F5F5)   │
└─────────────────────────┘
```

### logout_button_background.xml
```
┌─────────────────────────┐
│ Fill: Red (#E63946)     │
│ Radius: 8dp             │
│ No Border               │
└─────────────────────────┘
```

## Event Flow Diagram

```
                    ┌─────────────────┐
                    │  APP STARTS     │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │ LOGIN SCREEN    │
                    │   VISIBLE       │
                    └────────┬────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
        ▼                    ▼                    ▼
  ┌──────────────┐    ┌──────────────┐    ┌──────────────────┐
  │ LOGIN BUTTON │    │ FORGOT PWD   │    │ EMPTY FIELDS     │
  │  PRESSED     │    │ LINK CLICKED │    │ AT START         │
  └──────┬───────┘    └──────┬───────┘    └──────────────────┘
         │                   │
         ▼                   ▼
  ┌──────────────┐    ┌──────────────┐
  │ VALIDATE     │    │ SHOW TOAST   │
  │ CREDENTIALS  │    │ "Reset link  │
  └──────┬───────┘    │  sent..."    │
         │            └──────────────┘
    ┌────┴─────────┐
    │              │
    ▼ VALID        ▼ INVALID
┌────────────┐  ┌──────────────┐
│ SHOW       │  │ SHOW ERROR   │
│ PROGRESS   │  │ TOAST        │
│ 2 SECONDS  │  └──────┬───────┘
└─────┬──────┘         │
      │                ▼
      │        ┌─────────────────┐
      │        │ STAY ON LOGIN   │
      │        │ SCREEN          │
      │        └─────────────────┘
      │
      ▼
┌────────────────────┐
│ SHOW PROFILE CARD  │
│ HIDE LOGIN FORM    │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ PROFILE SCREEN     │
│ VISIBLE            │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ LOGOUT BUTTON      │
│ PRESSED            │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ CLEAR ALL FIELDS   │
│ SHOW LOGIN FORM    │
│ HIDE PROFILE CARD  │
└────────┬───────────┘
         │
         ▼
┌────────────────────┐
│ BACK TO LOGIN      │
│ SCREEN             │
└────────────────────┘
```

## File Dependencies

```
MainActivity.kt
├── References: R.layout.activity_main
├── References: R.drawable.* (backgrounds)
├── References: R.string.* (text)
├── References: R.color.* (colors)
└── Manages: UI visibility & events

activity_main.xml
├── Uses: @drawable/edit_text_background
├── Uses: @drawable/button_background
├── Uses: @drawable/profile_card_background
├── Uses: @drawable/logout_button_background
├── Uses: @string/welcome_back
├── Uses: @string/username_hint
├── Uses: @string/password_hint
├── Uses: @string/forgot_password
├── Uses: @string/login_button
├── Uses: @string/logout_button
├── Uses: @string/user_avatar
├── Uses: @color/primary_blue
└── Uses: ic_launcher_foreground

colors.xml
├── Provides: primary_blue
├── Provides: button_blue
├── Provides: logout_red
├── Provides: card_background
└── Provides: edit_text_border

strings.xml
├── Provides: app_name
├── Provides: welcome_back
├── Provides: username_hint
├── Provides: password_hint
├── Provides: forgot_password
├── Provides: login_button
├── Provides: logout_button
└── Provides: user_avatar

drawable/*.xml (Shapes)
├── Renders: Backgrounds without images
├── Uses: Colors from colors.xml
└── Applied: To widgets via android:background
```

---

## Quick Visual Summary

```
┌──────────────────────────────────────┐
│        ANDROID RELATIVE LAYOUT        │
│                                      │
│  ┌───────────────────────────────┐  │
│  │  LOGIN FORM (LinearLayout)    │  │
│  │  Centered in Parent           │  │
│  │                               │  │
│  │  ┌─────────────────────────┐  │  │
│  │  │ Profile Card (Hidden)   │  │  │
│  │  │ Also Centered           │  │  │
│  │  └─────────────────────────┘  │  │
│  │                               │  │
│  │  ┌─────────────────────────┐  │  │
│  │  │ ProgressBar (Hidden)    │  │  │
│  │  │ Centered                │  │  │
│  │  └─────────────────────────┘  │  │
│  │                               │  │
│  └───────────────────────────────┘  │
│                                      │
└──────────────────────────────────────┘
```

---

This diagram shows the complete structure, positioning, and relationships of all components in the Login & Profile Card App.

