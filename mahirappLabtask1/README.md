# Student Registration Form App

## Overview
A complete Android application for student registration that collects personal information including student ID, full name, email, password, age, gender, favorite sports, country, and date of birth.

## Features
- ✅ **Clean UI Design**: Well-organized form with proper spacing and alignment
- ✅ **Multiple Input Types**: Text, Email, Number, Password, and Date fields
- ✅ **Gender Selection**: RadioGroup for single selection (Male, Female, Other)
- ✅ **Sports Selection**: CheckBoxes for multiple selections (Football, Cricket, Basketball, Badminton)
- ✅ **Country Dropdown**: Spinner with predefined countries
- ✅ **Date Picker**: DatePickerDialog for date of birth selection
- ✅ **Form Validation**: 
  - No empty fields
  - Age must be greater than 0
  - Email must contain "@" symbol
  - At least one gender must be selected
- ✅ **Submit Functionality**: Displays all entered data in a formatted Toast message
- ✅ **Reset Functionality**: Clears all fields and resets selections

## Project Structure
```
mahirappLabtask1/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mahirapplabtask1/
│   │   │   │   └── MainActivity.kt
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   └── activity_main.xml
│   │   │       └── values/
│   │   │           └── strings.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Technical Details
- **Language**: Kotlin
- **Minimum SDK**: 24
- **Target SDK**: 36
- **Architecture**: Single Activity with findViewById

## UI Components
1. **Title**: "Student Registration Form" (24sp, bold, centered)
2. **EditText Fields**: Student ID, Full Name, Email, Password, Age
3. **RadioGroup**: Gender selection (Male, Female, Other)
4. **CheckBoxes**: Sports selection (Football, Cricket, Basketball, Badminton)
5. **Spinner**: Country selection
6. **DatePicker**: Date of Birth selection
7. **Buttons**: Submit and Reset (side-by-side layout)

## How to Build
```bash
./gradlew assembleDebug
```

## How to Push to GitHub

1. **Create a GitHub Repository**:
   - Go to https://github.com/new
   - Create a new repository named "StudentRegistrationApp"
   - Do NOT initialize with README (we already have one)

2. **Add Remote and Push**:
   ```bash
   git remote add origin https://github.com/YOUR_USERNAME/StudentRegistrationApp.git
   git branch -M main
   git push -u origin main
   ```

3. **Replace `YOUR_USERNAME`** with your actual GitHub username

## Code Highlights

### Form Validation
```kotlin
private fun validateForm(...): Boolean {
    // Checks for empty fields
    // Validates age > 0
    // Validates email contains "@"
    // Validates gender selection
    // Validates country selection
}
```

### Submit Functionality
```kotlin
private fun handleSubmit() {
    // Validates form
    // Collects all data
    // Displays formatted Toast message
}
```

### Reset Functionality
```kotlin
private fun handleReset() {
    // Clears all EditTexts
    // Unchecks RadioButtons
    // Unchecks CheckBoxes
    // Resets Spinner to first item
    // Resets Date selection
}
```

## Testing Checklist
- [ ] All form fields appear and are properly aligned
- [ ] Can enter text in EditText fields
- [ ] Can select one gender option (RadioGroup)
- [ ] Can select multiple sports options (CheckBoxes)
- [ ] Can select country from Spinner
- [ ] Can select date from DatePickerDialog
- [ ] Submit shows formatted message with all data
- [ ] Submit shows error message when fields are empty
- [ ] Reset clears all fields and selections

## Author
Lab Task 01 - Student Registration Form App

## Date
April 2026

