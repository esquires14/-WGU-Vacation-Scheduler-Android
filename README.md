# Vacation Scheduler

## Application Purpose
The Vacation Scheduler is an Android mobile application designed to help users plan and organize their vacations. Users can create multiple vacation plans, add excursions to each vacation, set alerts for important dates, and share their vacation details with others.

## Features
- Create, view, edit, and delete vacations
- Add vacation details including title, hotel, start date, and end date
- Add multiple excursions to each vacation
- Set date-based alerts for vacation start/end dates and excursion dates
- Share vacation details via SMS, email, or other sharing options
- Input validation for dates and data integrity
- Prevents deletion of vacations with associated excursions

## Android Version
- **Minimum SDK**: API 26 (Android 8.0 Oreo)
- **Target SDK**: API 34 (Android 14)
- **Compiled SDK**: API 34

## How to Use the Application

### Getting Started
1. Launch the app - you'll see the home screen
2. Tap **"View My Vacations"** to access your vacation list

### Managing Vacations

#### Creating a Vacation
1. On the Vacation List screen, tap the **+**  button
2. Enter vacation details:
    - **Title**: Name of your vacation (e.g., "Bermuda Trip")
    - **Hotel**: Where you're staying
    - **Start Date**: Click the field to open date picker
    - **End Date**: Click the field to open date picker
3. Tap **"Save Vacation"**

**Validation Rules:**
- All fields are required
- Dates must be in MM/DD/YYYY format
- End date must be after start date

#### Viewing/Editing a Vacation
1. From the Vacation List, tap any vacation card
2. Modify any fields as needed
3. Tap **"Save Vacation"** to update

#### Setting Vacation Alerts
1. Open a vacation's details
2. Tap **"Set Start Date Alert"** or **"Set End Date Alert"**
3. Grant alarm permission if prompted (Android 12+)
4. You'll receive a notification on the specified date at 8:00 AM

#### Sharing a Vacation
1. Open a vacation's details
2. Tap **"Share Vacation"**
3. Choose how to share (SMS, Email, etc.)
4. The vacation details will be pre-populated in your sharing method

#### Deleting a Vacation
1. Open a vacation's details
2. Tap **"Delete Vacation"**
3. Confirm deletion
    - **Note**: You cannot delete a vacation if it has excursions attached

### Managing Excursions

#### Adding an Excursion
1. Open a vacation's details
2. Tap **"Add Excursion"**
3. Enter excursion details:
    - **Title**: Name of the activity (e.g., "Snorkeling")
    - **Date**: Click the field to open date picker
4. Tap **"Save Excursion"**

**Validation Rules:**
- All fields are required
- Date must be in MM/DD/YYYY format
- Excursion date must be between vacation start and end dates

#### Viewing/Editing an Excursion
1. From a vacation's details, scroll to the Excursions section
2. Tap any excursion card
3. Modify fields as needed
4. Tap **"Save Excursion"** to update

#### Setting Excursion Alerts
1. Open an excursion's details
2. Tap **"Set Excursion Alert"**
3. Grant alarm permission if prompted
4. You'll receive a notification on the excursion date at 8:00 AM

#### Deleting an Excursion
1. Open an excursion's details
2. Tap **"Delete Excursion"**
3. Confirm deletion

## Rubric Compliance

### B1: Vacation CRUD Operations
- **Location**: VacationListActivity, VacationDetailsActivity
- **Features**: Add unlimited vacations, edit, delete with validation

### B2: Vacation Details
- **Location**: VacationDetailsActivity
- **Fields**: Title, Hotel, Start Date, End Date

### B3: Vacation Features
- **B3a**: Detailed view in VacationDetailsActivity
- **B3b**: Edit/delete in VacationDetailsActivity
- **B3c**: Date format validation (MM/DD/YYYY)
- **B3d**: End date after start date validation
- **B3e**: Start/end date alerts via VacationAlertReceiver
- **B3f**: Share functionality using Intent.ACTION_SEND
- **B3g**: Excursion list displayed in RecyclerView
- **B3h**: Add/update/delete excursions

### B4: Excursion Details
- **Location**: ExcursionDetailsActivity
- **Fields**: Title, Date

### B5: Excursion Features
- **B5a**: Detailed view in ExcursionDetailsActivity
- **B5b**: Edit/delete in ExcursionDetailsActivity
- **B5c**: Date format validation (MM/DD/YYYY)
- **B5d**: Excursion date alert via ExcursionAlertReceiver
- **B5e**: Date within vacation range validation

## Technical Architecture

### Database (Room)
- **Entities**: Vacation, Excursion
- **DAOs**: VacationDAO, ExcursionDAO
- **Database**: VacationDatabase (SQLite via Room)
- **Foreign Key**: Excursion.vacationID references Vacation.vacationID with RESTRICT on delete

### Activities
- MainActivity - Home screen
- VacationListActivity - List of all vacations
- VacationDetailsActivity - Vacation CRUD and excursion list
- ExcursionDetailsActivity - Excursion CRUD

### Adapters
- VacationAdapter - RecyclerView adapter for vacation list
- ExcursionAdapter - RecyclerView adapter for excursion list

### Broadcast Receivers
- VacationAlertReceiver - Handles vacation date notifications
- ExcursionAlertReceiver - Handles excursion date notifications

## Installation

### From Source
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on emulator or physical device (API 26+)

### From APK
1. Locate `app-release.apk` in the releases
2. Install on Android device (enable "Install from Unknown Sources" if needed)
3. Launch the app

## Git Repository
[Your GitLab repository URL here]

## Developer Information
- **Course**: D308 - Mobile Application Development (Android)
- **Institution**: Western Governors University
- **Development Environment**: Android Studio
- **Language**: Java
- **Build System**: Gradle
- **Student ID**: 011962689

## Version History
- **v1.0** - Initial release with full vacation and excursion management

## License
Educational project for WGU - D308 Course