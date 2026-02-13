Vacation Scheduler - Android Mobile Application
A comprehensive Android app for planning and organizing vacations with integrated excursion management, date alerts, and sharing capabilities.
🎓 Academic Context
Completed as part of D308 - Mobile Application Development (Android) coursework at Western Governors University (2025/2026)
📱 Features
Vacation Management

✈️ Create unlimited vacation plans with detailed information
📝 Edit and update existing vacation details
🗑️ Delete vacations (with protection against deleting vacations with excursions)
📅 Date validation ensures logical date ranges
🔔 Smart alerts for vacation start and end dates
📤 Share vacation plans via SMS, email, or other apps

Excursion Planning

🎯 Add multiple excursions to each vacation
⏰ Set individual alerts for each activity
✅ Date range validation ensures excursions fall within vacation dates
📋 Full CRUD operations for all excursions

User Experience

🎨 Clean, intuitive Material Design interface
🔒 Data persistence using Room Database
⚡ Real-time validation and error handling
📱 Responsive RecyclerView lists for smooth scrolling

🛠️ Technical Specifications
Platform:

Minimum SDK: API 26 (Android 8.0 Oreo)
Target SDK: API 34 (Android 14)
Language: Java
Architecture: MVVM with Room Database

Key Technologies:

Room Database - SQLite abstraction for data persistence
RecyclerView - Efficient list displays
AlarmManager - Scheduled notifications
Material Design - Modern UI components
Intent System - Sharing functionality

🏗️ Architecture
Database Schema (Room)
java@Entity: Vacation
  - vacationID (Primary Key, Auto-generated)
  - title
  - hotel
  - startDate
  - endDate

@Entity: Excursion
  - excursionID (Primary Key, Auto-generated)
  - vacationID (Foreign Key with RESTRICT)
  - title
  - date
Key Components
Activities:

MainActivity - Landing page
VacationListActivity - Displays all vacations
VacationDetailsActivity - Vacation CRUD + excursion list
ExcursionDetailsActivity - Excursion CRUD

Data Access:

VacationDAO - Database operations for vacations
ExcursionDAO - Database operations for excursions
VacationDatabase - Room database instance

UI Adapters:

VacationAdapter - RecyclerView for vacation list
ExcursionAdapter - RecyclerView for excursion list

Notifications:

VacationAlertReceiver - BroadcastReceiver for vacation alerts
ExcursionAlertReceiver - BroadcastReceiver for excursion alerts

📋 Prerequisites

Android Studio (latest version recommended)
Android device or emulator running API 26+
Java JDK 8 or higher

🚀 Installation
Option 1: Build from Source

Clone the repository

bashgit clone https://github.com/esquires14/WGU-Vacation-Scheduler-Android.git
cd WGU-Vacation-Scheduler-Android

Open in Android Studio

File → Open → Select project directory
Wait for Gradle sync to complete


Run the app

Connect Android device or start emulator
Click Run (▶️) button
Select deployment target



Option 2: Install APK

Download app-release.apk from Releases
Enable "Install from Unknown Sources" on Android device
Install and launch the app

📖 User Guide
Creating Your First Vacation

Launch app and tap "View My Vacations"
Tap the + button
Fill in details:

Title: "Summer in Bermuda"
Hotel: "Coral Beach Resort"
Start Date: 07/15/2026 (MM/DD/YYYY)
End Date: 07/22/2026


Tap "Save Vacation"

Adding Excursions

Open a vacation from the list
Scroll to Excursions section
Tap "Add Excursion"
Enter details:

Title: "Snorkeling at Horseshoe Bay"
Date: 07/17/2026 (must be within vacation dates)


Tap "Save Excursion"

Setting Alerts
For Vacations:

Open vacation details
Tap "Set Start Date Alert" or "Set End Date Alert"
Grant notification permission if prompted
Alert fires at 8:00 AM on the specified date

For Excursions:

Open excursion details
Tap "Set Excursion Alert"
Notification fires at 8:00 AM on excursion date

Sharing Vacation Plans

Open vacation details
Tap "Share Vacation"
Choose sharing method (SMS, Email, etc.)
Vacation details are auto-populated

✅ Validation Rules
Vacations

✔️ All fields required
✔️ Dates must be MM/DD/YYYY format
✔️ End date must be after start date
✔️ Cannot delete vacation with attached excursions

Excursions

✔️ All fields required
✔️ Date must be MM/DD/YYYY format
✔️ Date must fall between vacation start and end dates

🎯 Key Learning Outcomes

Built complete CRUD operations with Room Database
Implemented complex foreign key relationships with cascade rules
Created notification system using AlarmManager and BroadcastReceivers
Developed RecyclerView adapters with click listeners
Integrated Android sharing via Intent system
Applied input validation and error handling
Followed Material Design principles

📸 Screenshots
(Add screenshots of your application here)

Home screen
Vacation list
Vacation details with excursions
Add/edit forms
Date picker
Notification example

🔧 Build Configuration
gradleandroid {
    compileSdk 34
    defaultConfig {
        minSdk 26
        targetSdk 34
    }
}

dependencies {
    // Room Database
    implementation "androidx.room:room-runtime:2.5.2"
    annotationProcessor "androidx.room:room-compiler:2.5.2"
    
    // Material Design
    implementation 'com.google.android.material:material:1.9.0'
    
    // RecyclerView
    implementation 'androidx.recyclerview:recyclerview:1.3.1'
}
📝 License
This project was completed as academic coursework. Please refer to your institution's academic integrity policy before using this code.
👤 Author
Emily Squires

GitHub: @esquires14
LinkedIn: emily-squires-swe
