# Grama-Vaxi - Complete Development Documentation

I'll create two comprehensive documents for you:

## Part 1: Screen-by-Screen Design Prompts

---

### **SCREEN 1: Splash Screen**

**AI Prompt:**
```
Create a splash screen for a rural livestock health app called "Grama-Vaxi". 

Design Requirements:
- App logo: A simple, friendly cow/goat silhouette in white
- Background: Gradient from teal (#2C5F5D) to green (#4A7C59)
- App name "Grama-Vaxi" in both English and Kannada (ಗ್ರಾಮ-ವ್ಯಾಕ್ಸಿ)
- Tagline: "ನಿಮ್ಮ ಪಶುಗಳ ಆರೋಗ್ಯ ರಕ್ಷಕ" (Your Livestock Health Guardian)
- Clean, minimal design
- Large, readable fonts (minimum 18sp)
- Display duration: 2 seconds
- Smooth fade-in animation

Technical Implementation:
- Use ConstraintLayout
- Implement animation using AlphaAnimation or ViewPropertyAnimator
- Navigate to Onboarding screen if first launch, else Home screen
- Use SharedPreferences to check first launch status
```

---

### **SCREEN 2: Onboarding Screen**

**AI Prompt:**
```
Design a farmer-friendly onboarding screen for Grama-Vaxi livestock health app.

Layout:
- Title: "ಸ್ವಾಗತ" (Welcome) - Bold, 24sp
- Three input fields with large icons (48dp):
  1. 👤 Farmer Name (ಹೆಸರು) - EditText with hint
  2. 🏘️ Village Name (ಗ್ರಾಮ) - EditText with hint  
  3. 📍 Taluk (ತಾಲ್ಲೂಕು) - Spinner dropdown
  
- Large "ಪ್ರಾರಂಭಿಸಿ" (Start) button at bottom - 56dp height, rounded corners
- Color scheme: Primary teal (#2C5F5D), accent orange (#FF6B35)
- Padding: 24dp all sides
- Visual helper: Small illustration of a farmer with animals at top

Features:
- Form validation (non-empty fields)
- Save data to SharedPreferences
- Support both Kannada and English
- Large tap targets (minimum 48dp)
- Progress indicator during save

Technical:
- Use Material EditText with outlined style
- Implement TextInputLayout for floating labels
- Use string resources for localization (res/values-kn)
```

---

### **SCREEN 3: Home Screen (Animal Ledger Dashboard)**

**AI Prompt:**
```
Create the main dashboard/home screen showing the animal ledger.

Layout Structure:
TOP SECTION:
- Header with farmer name and village
- Total animals count badge
- "➕ ಪ್ರಾಣಿ ನೋಂದಣಿ" (Add Animal) - Prominent FAB button (56dp, orange)

MAIN SECTION:
- RecyclerView grid (2 columns on phone, 3 on tablet)
- Each animal card displays:
  * Animal photo (square, 120dp, rounded corners 8dp)
  * Name in bold (18sp)
  * Species icon (🐄/🐐/🐑)
  * Vaccination status badge:
    - Green ✅ "Up to Date"
    - Yellow ⚠️ "Due Soon" (within 7 days)
    - Red 🔴 "Overdue"
  * Next vaccine date
  * Tap to open details

BOTTOM NAVIGATION:
- 🏠 Home (Animals)
- 📅 Calendar (Vaccine Schedule)
- 🔔 Alerts (Camp Notifications)
- ⚙️ Settings

Empty State:
- Large animal illustration
- Text: "ನಿಮ್ಮ ಮೊದಲ ಪ್ರಾಣಿಯನ್ನು ಸೇರಿಸಿ" (Add your first animal)
- Animated + button

Technical:
- RecyclerView with GridLayoutManager
- CardView with elevation 4dp
- Load images with Glide/Coil
- Observe LiveData from ViewModel
- Swipe-to-refresh support
- ItemTouchHelper for swipe actions
```

---

### **SCREEN 4: Add/Register Animal Screen**

**AI Prompt:**
```
Design an icon-heavy, low-literacy friendly animal registration form.

Layout (Vertical ScrollView):

1. PHOTO SECTION (top):
   - Large circular image placeholder (160dp)
   - Camera icon overlay
   - Two buttons: "📷 ಕ್ಯಾಮೆರಾ" | "🖼️ ಗ್ಯಾಲರಿ"

2. SPECIES SELECTION (visual, no dropdown):
   - Label: "ಪ್ರಾಣಿ ಪ್ರಕಾರ"
   - Three large icon buttons (80dp each):
     🐄 Cow (ಹಸು) | 🐐 Goat (ಮೇಕೆ) | 🐑 Sheep (ಕುರಿ)
   - Selected state: colored background + checkmark

3. BASIC INFO:
   - Animal Name: EditText with large font (20sp)
   - Breed: Spinner with common breeds per species
   - Date of Birth: DatePicker button "📅 ಹುಟ್ಟಿದ ದಿನಾಂಕ"
   - Auto-calculate age display

4. VACCINATION HISTORY (Optional):
   - Toggle: "ಹಿಂದಿನ ಲಸಿಕೆ ಇದೆಯೇ?" (Any previous vaccines?)
   - If yes: Show last vaccine type + date picker

5. ACTIONS:
   - "💾 ಉಳಿಸಿ" (Save) - Large button, full width
   - "❌ ರದ್ದು" (Cancel) - Outlined button

Visual Design:
- Each section in separate card with 16dp margin
- Large icons (56dp minimum)
- High contrast colors
- Clear section dividers
- Success animation on save

Technical:
- Use ActivityResultContracts for camera/gallery
- Compress image to max 500KB before saving
- Save to internal storage with unique filename
- Validate all required fields
- Show progress dialog during save
- Calculate nextDueDate based on species and last vaccine
- Schedule WorkManager notification
```

---

### **SCREEN 5: Animal Detail Screen (Digital Health Card)**

**AI Prompt:**
```
Create a detailed digital health card for a single animal - this is the core feature.

HEADER SECTION (Card with gradient background):
- Large animal photo (200dp width, rounded)
- Animal name (24sp, bold)
- Species icon + breed name
- Age calculation (e.g., "3 ವರ್ಷ 5 ತಿಂಗಳು")
- ID badge: "GV-0042" style chip

STATUS BANNER:
- Current vaccination status with color coding:
  * Green: "✅ ಲಸಿಕೆ ಪೂರ್ಣ" (Vaccinated)
  * Yellow: "⚠️ ಲಸಿಕೆ ಬೇಕು" (Due Soon)
  * Red: "🔴 ತುರ್ತು: ಲಸಿಕೆ ತಪ್ಪಿದೆ" (Overdue)

VACCINATION HISTORY (Timeline):
- Vertical timeline view showing all vaccines
- Each entry shows:
  * Vaccine type (FMD, PPR, HS, etc.)
  * Date administered
  * Next due date
  * Administered by (vet name if available)
- Most recent at top

UPCOMING SECTION:
- Card: "ಮುಂದಿನ ಲಸಿಕೆ"
- Vaccine type + countdown ("15 ದಿನಗಳಲ್ಲಿ")
- Large button: "✓ ಇಂದು ಲಸಿಕೆ ಹಾಕಿದೆ" (Vaccinated Today)
  * On click: Update DB, recalculate next date, reschedule notification

ACTION BUTTONS (Bottom):
- "🚨 ಅನಾರೋಗ್ಯ ವರದಿ" (Report Sick)
- "✏️ ಮಾಹಿತಿ ತಿದ್ದು" (Edit Info)
- "🗑️ ಅಳಿಸು" (Delete)

METADATA FOOTER:
- Owner: Farmer name
- Village
- Registration date

Technical:
- Use NestedScrollView with CollapsingToolbarLayout
- RecyclerView for vaccination timeline
- Observe Animal + VaccinationRecord via ViewModel
- Confirmation dialog before delete
- Share card as image option (bonus)
```

---

### **SCREEN 6: Vaccine Calendar Screen**

**AI Prompt:**
```
Design a visual calendar showing all upcoming vaccination dates across all animals.

LAYOUT:

MONTH SELECTOR (Top):
- Horizontal month navigation: "< ಫೆಬ್ರವರಿ 2026 >"
- Quick jump to current month button

CALENDAR VIEW:
- Material CalendarView or custom implementation
- Date cells with colored dots indicating:
  * Green: Vaccination completed
  * Orange: Vaccination due
  * Red: Overdue
  * Blue: Camp scheduled
- Multiple dots if multiple animals on same day

LIST BELOW CALENDAR:
- "ಈ ತಿಂಗಳ ಲಸಿಕೆಗಳು" (This Month's Vaccinations)
- Grouped by date
- Each item shows:
  * Date
  * Animal name + photo (small, 48dp)
  * Vaccine type
  * Status icon
  * Quick action button: "✓ ಮುಗಿದಿದೆ" (Mark Done)

FILTER CHIPS (Below header):
- "ಎಲ್ಲಾ" (All)
- "ಬಾಕಿ ಇರುವ" (Pending)
- "ಮುಂದಿನ 7 ದಿನ" (Next 7 Days)

SUMMARY CARD (Top):
- "ಈ ತಿಂಗಳು: 12 ಲಸಿಕೆಗಳು"
- Breakdown: "8 ಬಾಕಿ, 4 ಮುಗಿದಿದೆ"

Technical:
- Use Material CalendarView
- Custom decorators for date highlighting
- RecyclerView with date headers
- Filter logic in ViewModel
- Click date to see all animals due
- Export calendar option (stretch)
```

---

### **SCREEN 7: Camp Alert Entry Screen**

**AI Prompt:**
```
Design a simple screen for entering upcoming government veterinary camp details.

PURPOSE: 
Village admin or farmer enters camp info → App schedules notifications 3 days before, 1 day before, and on the day.

FORM LAYOUT:

HEADER:
- Icon: 🏥
- Title: "ಶಿಬಿರ ಮಾಹಿತಿ" (Camp Information)
- Subtitle: "ಸರ್ಕಾರಿ ಲಸಿಕೆ ಶಿಬಿರ" (Government Vaccination Camp)

INPUT FIELDS:

1. Camp Location:
   - 📍 Icon
   - EditText: "ಶಿಬಿರದ ಸ್ಥಳ" (e.g., "ದೇವಾಲಯ ಚೌಕ")
   - Helper text: "ಉದಾ: ಶಾಲೆ ಮುಂದೆ, ಪಂಚಾಯತ ಕಚೇರಿ"

2. Camp Date:
   - 📅 Icon
   - DatePicker button: "ದಿನಾಂಕ ಆಯ್ಕೆಮಾಡಿ"
   - Display selected: "5 ಮೇ 2026, ಸೋಮವಾರ"

3. Camp Time (Optional):
   - 🕐 Icon
   - TimePicker: "ಬೆಳಿಗ್ಗೆ 10:00 ರಿಂದ"

4. Animals to Vaccinate:
   - Auto-list animals that are due or overdue
   - Checklist with animal photos
   - Pre-selected based on due dates

PREVIEW SECTION:
- "ಸೂಚನೆ ಪೂರ್ವವೀಕ್ಷಣೆ" (Notification Preview)
- Shows exactly what notification will say
- Example: "🔔 ಡಾಕ್ಟರ್ ನಾಳೆ ದೇವಾಲಯ ಚೌಕದಲ್ಲಿ ಬರುತ್ತಾರೆ..."

ACTIONS:
- "🔔 ಶಿಬಿರ ಉಳಿಸಿ ಮತ್ತು ಎಚ್ಚರಿಕೆ ಹಾಕಿ" (Save & Set Alert)
- "ರದ್ದು" (Cancel)

SUCCESS CONFIRMATION:
- Bottom sheet showing:
  * ✅ Camp saved
  * 🔔 3 notifications scheduled
  * List of alert times

Technical:
- Material DatePicker
- Save as CampEvent entity
- Schedule 3 WorkManager jobs:
  * T-3 days (3PM)
  * T-1 day (9AM)  
  * T-day (7AM)
- Each job includes camp location + due animals list
- Allow edit/delete of saved camps
```

---

### **SCREEN 8: Notifications Screen (Alert Center)**

**AI Prompt:**
```
Create a notification center showing all upcoming and past alerts.

LAYOUT:

TABS:
- "ಮುಂಬರುವ" (Upcoming)
- "ಇತಿಹಾಸ" (History)

UPCOMING TAB:
Categories:
1. "ಶಿಬಿರ ಎಚ್ಚರಿಕೆಗಳು" (Camp Alerts)
   - Card for each scheduled camp
   - Countdown: "3 ದಿನಗಳಲ್ಲಿ ಶಿಬಿರ"
   - Location + animals list
   - Action: "📍 ನಕ್ಷೆಯಲ್ಲಿ ನೋಡಿ" (if GPS added later)

2. "ಲಸಿಕೆ ಜ್ಞಾಪನೆಗಳು" (Vaccine Reminders)
   - List of animals with upcoming vaccines
   - Days until due
   - Quick action: "ಮುಂದೆ ಹಾಕಿ" (Snooze)

CARD DESIGN:
- Large icon (camp 🏥 vs vaccine 💉)
- Priority indicator (High/Medium/Low)
- Time/date prominent
- Swipe actions:
  * Right: Mark done ✅
  * Left: Dismiss ❌

HISTORY TAB:
- Past notifications (last 30 days)
- Grouped by week
- Show if action was taken
- Lighter colors for completed

SETTINGS ICON:
- Opens notification preferences
- Toggle sound/vibration
- Set preferred notification time
- Test notification button

EMPTY STATE:
- "ಯಾವುದೇ ಎಚ್ಚರಿಕೆಗಳಿಲ್ಲ" (No alerts)
- Happy animal illustration
- "ಎಲ್ಲಾ ಲಸಿಕೆಗಳೂ ಅಪ್-ಟು-ಡೇಟ್!" (All up to date!)

Technical:
- RecyclerView with ItemTouchHelper for swipe
- Load scheduled WorkManager jobs
- Query CampEvent + upcoming vaccines
- Section headers with date
- Pull to refresh
```

---

### **SCREEN 9: Report Sick Animal Screen (Simulated)**

**AI Prompt:**
```
Design a symptom reporting interface - simulated version without real backend.

HEADER:
- Red accent color (#D32F2F)
- Icon: 🚨
- Title: "ಅನಾರೋಗ್ಯ ವರದಿ" (Illness Report)
- Subtitle: Selected animal name

STEP 1: SYMPTOM CHECKLIST
"ರೋಗ ಲಕ್ಷಣಗಳು ಆಯ್ಕೆಮಾಡಿ" (Select Symptoms):

Visual symptom cards (grid, 2 columns):
- 🌡️ Fever (ಜ್ವರ)
- 🦵 Limping (ಕುಂಟುವುದು)
- 😞 Loss of appetite (ಹಸಿವು ಇಲ್ಲದಿರುವುದು)
- 💧 Excessive salivation (ಜೊಲ್ಲು ಸುರಿಯುವುದು)
- 😮‍💨 Difficulty breathing (ಉಸಿರಾಟದ ತೊಂದರೆ)
- 🟤 Diarrhea (ಅತಿಸಾರ)
- 👃 Nasal discharge (ಮೂಗು ಸುರಿಯುವುದು)
- ➕ Other (ಇತರೆ)

Multi-select checkboxes, large touch targets

STEP 2: SEVERITY
"ಎಷ್ಟು ಗಂಭೀರ?" (How severe?)
- Radio buttons with emoji scale:
  * 🙂 Mild (ಸಣ್ಣದು)
  * 😟 Moderate (ಮಧ್ಯಮ)
  * 😰 Severe (ಗಂಭೀರ)

STEP 3: DURATION
"ಎಷ್ಟು ದಿನಗಳಿಂದ?" (Since how many days?)
- Number picker: 1-14 days

OPTIONAL: Photo Upload
- "ಫೋಟೋ ಸೇರಿಸಿ" (Add Photo)
- Help vet diagnosis

AI SUGGESTION (if online):
- "🤖 AI ವಿಶ್ಲೇಷಣೆ" button
- Shows possible diseases (simulated)
- "ಸಾಧ್ಯತೆ: PPR - ತುರ್ತಾಗಿ ವೈದ್ಯರನ್ನು ಸಂಪರ್ಕಿಸಿ"

SUBMIT BUTTON:
- "📤 ವೈದ್ಯರಿಗೆ ಕಳುಹಿಸಿ" (Send to Vet)

CONFIRMATION (Simulated):
- Success animation (checkmark)
- "✅ ವರದಿ ಕಳುಹಿಸಲಾಗಿದೆ"
- "ವೈದ್ಯರು 24 ಗಂಟೆಯೊಳಗೆ ಸಂಪರ್ಕಿಸುತ್ತಾರೆ" (Mock message)
- Reference number: "REF-2026-042"

DISCLAIMER:
- Small text: "ಇದು ತುರ್ತು ಪರಿಸ್ಥಿತಿಯಾದರೆ, ತಕ್ಷಣ ವೈದ್ಯರನ್ನು ಕರೆ ಮಾಡಿ"
- Emergency number button

Technical:
- Multi-select RecyclerView with checkboxes
- Form validation (at least one symptom)
- Save report to Room DB
- Show in a "Reports History" section
- Simulated delay + success message
- Option to call vet directly
```

---

### **SCREEN 10: Settings Screen**

**AI Prompt:**
```
Create a comprehensive settings screen for app preferences and account management.

LAYOUT (Grouped Settings):

1. PROFILE SECTION:
   - Circular avatar with initials
   - Farmer name (editable)
   - Village + Taluk (editable)
   - "ಪ್ರೊಫೈಲ್ ಬದಲಿಸಿ" (Edit Profile)

2. LANGUAGE / ಭಾಷೆ:
   - Radio group:
     * 🅰️ ಕನ್ನಡ (Kannada)
     * 🅰️ English
   - Restart prompt after change

3. NOTIFICATION SETTINGS:
   - "ಸೂಚನೆಗಳು" (Notifications)
   - Toggles:
     * Enable notifications (ಚಾಲು/ಆಫ್)
     * Sound (ಧ್ವನಿ)
     * Vibration (ಕಂಪನ)
   - Preferred time picker (e.g., "9:00 AM")
   - Test notification button

4. DATA MANAGEMENT:
   - "💾 ಬ್ಯಾಕಪ್" (Backup)
     * Export data to file (simulated)
     * Last backup date display
   - "📥 ಮರು ಸ್ಥಾಪನೆ" (Restore)
     * Import from backup
   - "🗑️ ಎಲ್ಲಾ ಡೇಟಾ ಅಳಿಸಿ" (Delete All Data)
     * Confirmation dialog with password

5. VACCINATION DEFAULTS:
   - Default vaccine schedules per species
   - Reminder lead time (3/5/7 days)

6. ABOUT:
   - App version
   - "ಆಪ್ ಬಗ್ಗೆ" (About)
   - Privacy policy (simulated)
   - Help & Tutorial
   - Rate app
   - Share app

7. DANGER ZONE:
   - "ಖಾತೆ ಅಳಿಸಿ" (Delete Account)
   - Confirmation with explanation

VISUAL DESIGN:
- Material Preference Screen
- Category headers with icons
- Dividers between sections
- Toggle switches (Material style)
- Each setting in card with elevation

Technical:
- Use PreferenceFragmentCompat
- Save all settings to SharedPreferences
- Listen for language change → restart activity
- Validate before allowing data wipe
- Export DB to JSON (bonus feature)
```

---

### **SCREEN 11: Vaccine Detail/Edit Screen**

**AI Prompt:**
```
Design a screen to add or edit a specific vaccination record.

HEADER:
- "💉 ಲಸಿಕೆ ವಿವರ" (Vaccine Details)
- Breadcrumb: Animal name > Vaccinations > Edit

FORM FIELDS:

1. VACCINE TYPE:
   - Dropdown/Spinner:
     * FMD (Foot & Mouth Disease)
     * PPR (Peste des Petits Ruminants)
     * HS (Haemorrhagic Septicaemia)
     * BQ (Blackleg)
     * Custom/Other

2. DATE ADMINISTERED:
   - DatePicker: "ಲಸಿಕೆ ದಿನಾಂಕ"
   - Defaults to today
   - Cannot be future date

3. BATCH NUMBER (Optional):
   - EditText: "ಬ್ಯಾಚ್ ಸಂಖ್ಯೆ"

4. ADMINISTERED BY:
   - EditText: "ವೈದ್ಯರ ಹೆಸರು"
   - Defaults to "Govt. Veterinary Camp"

5. NEXT DUE DATE:
   - Auto-calculated based on vaccine type
   - Display: "ಮುಂದಿನ ಲಸಿಕೆ: [Date]"
   - Editable override option

6. NOTES:
   - Multi-line EditText
   - "ಟಿಪ್ಪಣಿಗಳು" (Notes)
   - Any side effects, reactions

SAVE BUTTON:
- "💾 ಉಳಿಸಿ ಮತ್ತು ಜ್ಞಾಪನೆ ಹೊಂದಿಸಿ"
- Saves to DB + schedules notification

DELETE (if editing):
- "🗑️ ದಾಖಲೆ ಅಳಿಸಿ" (Delete Record)
- Confirmation dialog

HISTORY TIMELINE (below form):
- Shows all past vaccines for this animal
- Quick reference while adding new

Technical:
- Pass animal ID via intent/arguments
- Load existing VaccinationRecord if editing
- Validate date (not future)
- Auto-calculate nextDueDate using VaccineScheduler
- Cancel existing WorkManager job if updating
- Schedule new notification
```

---

### **SCREEN 12: First-Time Tutorial Overlay**

**AI Prompt:**
```
Create an optional first-launch tutorial overlay (coach marks) - can be skipped.

APPROACH: Spotlight-style highlighting key features

SCREENS:

STEP 1: Home Screen
- Spotlight on FAB button
- Message: "ಇಲ್ಲಿ ಒತ್ತಿ ಹೊಸ ಪ್ರಾಣಿ ಸೇರಿಸಿ"
- (Tap here to add new animal)

STEP 2: Calendar Icon
- Highlight bottom nav calendar
- "ಲಸಿಕೆ ದಿನಾಂಕಗಳನ್ನು ಇಲ್ಲಿ ನೋಡಿ"
- (View all vaccine dates here)

STEP 3: Alerts Icon
- Highlight notification bell
- "ಶಿಬಿರ ಸೂಚನೆಗಳು ಇಲ್ಲಿ ಬರುತ್ತವೆ"
- (Camp alerts appear here)

STEP 4: Animal Card
- Tap on card to open health details
- "ಸಂಪೂರ್ಣ ಆರೋಗ್ಯ ಕಾರ್ಡ್ ನೋಡಿ"

STEP 5: Notification Demo
- Show sample notification
- "ಹೀಗೆ ಶಿಬಿರ ಎಚ್ಚರಿಕೆ ಬರುತ್ತದೆ"

CONTROLS:
- "ಮುಂದೆ" (Next) button
- "ಬಿಟ್ಟುಬಿಡಿ" (Skip) option
- Progress dots (5 steps)

FINAL SCREEN:
- "ಸಿದ್ಧ!" (Ready!)
- "ಈಗ ನಿಮ್ಮ ಮೊದಲ ಪ್ರಾಣಿಯನ್ನು ಸೇರಿಸಿ"
- Confetti animation

Technical:
- Use TapTargetView or SpotlightView library
- Save completion to SharedPreferences
- Option to replay from Settings
- Skip all with "Don't show again" checkbox
```

---

## Part 2: Complete SOP Document for AI-Antigravity

I'll now create a comprehensive Standard Operating Procedure (SOP) document:

---

<div style="page-break-after: always;"></div>

# 📋 STANDARD OPERATING PROCEDURE (SOP)

## **Grama-Vaxi Android Application**
### Complete Development Specification for AI-Assisted Build

---

**Document Version:** 2.0  
**Target Platform:** Android (Native Kotlin)  
**Minimum SDK:** API 26 (Android 8.0)  
**Target SDK:** API 34 (Android 14)  
**Architecture:** MVVM + Repository Pattern  
**Database:** Room (SQLite)  
**Build System:** Gradle with Kotlin DSL  

---

## 📑 TABLE OF CONTENTS

1. [Project Overview](#1-project-overview)
2. [Complete Tech Stack](#2-complete-tech-stack)
3. [Database Schema](#3-database-schema)
4. [Application Architecture](#4-application-architecture)
5. [Feature Implementation Guide](#5-feature-implementation-guide)
6. [Screen-by-Screen Implementation](#6-screen-by-screen-implementation)
7. [Background Work & Notifications](#7-background-work--notifications)
8. [Localization Implementation](#8-localization-implementation)
9. [Testing Requirements](#9-testing-requirements)
10. [Build & Deployment](#10-build--deployment)

---

## 1. PROJECT OVERVIEW

### 1.1 Application Purpose
Grama-Vaxi is a livestock vaccination management app for rural Indian farmers, designed to:
- Track animal health records offline
- Send timely vaccination reminders
- Alert farmers about government veterinary camps
- Maintain digital health cards for each animal

### 1.2 Core Problem Being Solved
Rural farmers miss vaccination camps announced only via loudspeaker, leading to preventable livestock deaths. This app creates a persistent, personalized alert system.

### 1.3 Target Users
- Small-holder farmers in Karnataka
- Low digital literacy
- Limited or intermittent internet connectivity
- Primarily Kannada-speaking

### 1.4 Key Success Metrics
- App works 100% offline after installation
- Notifications fire reliably even when app is closed
- UI is navigable with icons (minimal text dependency)
- Full Kannada language support

---

## 2. COMPLETE TECH STACK

### 2.1 Core Android Components

```kotlin
// build.gradle.kts (Project level)
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
}
```

```kotlin
// build.gradle.kts (App level)
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
    id("kotlin-parcelize")
}

android {
    namespace = "com.rural.gramavaxi"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.rural.gramavaxi"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
        
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        
        // Room schema export
        ksp {
            arg("room.schemaLocation", "$projectDir/schemas")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Lifecycle & ViewModel
    val lifecycleVersion = "2.7.0"
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:$lifecycleVersion")

    // Navigation Component
    val navVersion = "2.7.6"
    implementation("androidx.navigation:navigation-fragment-ktx:$navVersion")
    implementation("androidx.navigation:navigation-ui-ktx:$navVersion")

    // Room Database
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // WorkManager (Background tasks)
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // Image Loading
    implementation("io.coil-kt:coil:2.5.0")

    // CameraX
    val cameraxVersion = "1.3.1"
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    implementation("androidx.camera:camera-view:$cameraxVersion")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Date/Time
    implementation("com.jakewharton.threetenabp:threetenabp:1.4.6")

    // Preferences DataStore
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Gemini AI (Optional - for symptom checker)
    implementation("com.google.ai.client.generativeai:generativeai:0.1.2")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.room:room-testing:$roomVersion")
}
```

---

## 3. DATABASE SCHEMA

### 3.1 Room Entities

```kotlin
// Entity 1: Farmer Profile
@Entity(tableName = "farmer_profile")
data class FarmerProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val village: String,
    val taluk: String,
    val registrationDate: Long = System.currentTimeMillis()
)

// Entity 2: Animal
@Entity(
    tableName = "animals",
    foreignKeys = [
        ForeignKey(
            entity = FarmerProfile::class,
            parentColumns = ["id"],
            childColumns = ["farmerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("farmerId")]
)
data class Animal(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val farmerId: Long,
    val name: String,
    val species: AnimalSpecies, // CATTLE, GOAT, SHEEP
    val breed: String,
    val dateOfBirth: Long,
    val photoPath: String?,
    val registrationDate: Long = System.currentTimeMillis(),
    val uniqueId: String = "GV-${System.currentTimeMillis().toString().takeLast(6)}"
)

enum class AnimalSpecies {
    CATTLE, // ಹಸು
    GOAT,   // ಮೇಕೆ
    SHEEP   // ಕುರಿ
}

// Entity 3: Vaccination Record
@Entity(
    tableName = "vaccination_records",
    foreignKeys = [
        ForeignKey(
            entity = Animal::class,
            parentColumns = ["id"],
            childColumns = ["animalId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("animalId"), Index("nextDueDate")]
)
data class VaccinationRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val animalId: Long,
    val vaccineType: VaccineType,
    val dateAdministered: Long,
    val nextDueDate: Long,
    val batchNumber: String? = null,
    val administeredBy: String = "Govt. Veterinary Camp",
    val notes: String? = null,
    val notificationScheduled: Boolean = true,
    val workRequestId: String? = null // Track WorkManager job
)

enum class VaccineType(val intervalMonths: Int) {
    FMD(6),  // Foot & Mouth Disease - 6 months
    PPR(12), // Peste des Petits Ruminants - 12 months
    HS(12),  // Haemorrhagic Septicaemia - 12 months
    BQ(12),  // Blackleg - 12 months
    OTHER(6)
}

// Entity 4: Camp Event
@Entity(tableName = "camp_events")
data class CampEvent(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val location: String,
    val campDate: Long,
    val campTime: String? = null,
    val taluk: String,
    val notes: String? = null,
    val createdDate: Long = System.currentTimeMillis(),
    val notificationWorkIds: String? = null // Comma-separated IDs
)

// Entity 5: Disease Report (Simulated)
@Entity(
    tableName = "disease_reports",
    foreignKeys = [
        ForeignKey(
            entity = Animal::class,
            parentColumns = ["id"],
            childColumns = ["animalId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DiseaseReport(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val animalId: Long,
    val symptoms: String, // JSON string of selected symptoms
    val severity: Severity,
    val durationDays: Int,
    val photoPath: String? = null,
    val reportDate: Long = System.currentTimeMillis(),
    val referenceNumber: String = "REF-${System.currentTimeMillis()}",
    val aiSuggestion: String? = null
)

enum class Severity {
    MILD,     // ಸಣ್ಣದು
    MODERATE, // ಮಧ್ಯಮ
    SEVERE    // ಗಂಭೀರ
}
```

### 3.2 DAOs (Data Access Objects)

```kotlin
@Dao
interface FarmerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFarmer(farmer: FarmerProfile): Long

    @Query("SELECT * FROM farmer_profile LIMIT 1")
    fun getFarmerProfile(): Flow<FarmerProfile?>

    @Update
    suspend fun updateFarmer(farmer: FarmerProfile)
}

@Dao
interface AnimalDao {
    @Insert
    suspend fun insertAnimal(animal: Animal): Long

    @Update
    suspend fun updateAnimal(animal: Animal)

    @Delete
    suspend fun deleteAnimal(animal: Animal)

    @Query("SELECT * FROM animals ORDER BY name ASC")
    fun getAllAnimals(): Flow<List<Animal>>

    @Query("SELECT * FROM animals WHERE id = :animalId")
    fun getAnimalById(animalId: Long): Flow<Animal?>

    @Query("SELECT COUNT(*) FROM animals")
    fun getAnimalCount(): Flow<Int>
}

@Dao
interface VaccinationDao {
    @Insert
    suspend fun insertVaccination(record: VaccinationRecord): Long

    @Update
    suspend fun updateVaccination(record: VaccinationRecord)

    @Delete
    suspend fun deleteVaccination(record: VaccinationRecord)

    @Query("SELECT * FROM vaccination_records WHERE animalId = :animalId ORDER BY dateAdministered DESC")
    fun getVaccinationsForAnimal(animalId: Long): Flow<List<VaccinationRecord>>

    @Query("SELECT * FROM vaccination_records WHERE nextDueDate BETWEEN :startDate AND :endDate")
    fun getUpcomingVaccinations(startDate: Long, endDate: Long): Flow<List<VaccinationRecord>>

    @Query("SELECT * FROM vaccination_records WHERE nextDueDate < :currentDate")
    fun getOverdueVaccinations(currentDate: Long): Flow<List<VaccinationRecord>>

    @Transaction
    @Query("""
        SELECT a.*, v.nextDueDate 
        FROM animals a 
        INNER JOIN vaccination_records v ON a.id = v.animalId 
        WHERE v.nextDueDate <= :campDate 
        ORDER BY v.nextDueDate
    """)
    fun getAnimalsDueForCamp(campDate: Long): Flow<List<Animal>>
}

@Dao
interface CampDao {
    @Insert
    suspend fun insertCamp(camp: CampEvent): Long

    @Update
    suspend fun updateCamp(camp: CampEvent)

    @Delete
    suspend fun deleteCamp(camp: CampEvent)

    @Query("SELECT * FROM camp_events WHERE campDate >= :currentDate ORDER BY campDate ASC")
    fun getUpcomingCamps(currentDate: Long): Flow<List<CampEvent>>

    @Query("SELECT * FROM camp_events WHERE campDate < :currentDate ORDER BY campDate DESC")
    fun getPastCamps(currentDate: Long): Flow<List<CampEvent>>
}

@Dao
interface DiseaseReportDao {
    @Insert
    suspend fun insertReport(report: DiseaseReport): Long

    @Query("SELECT * FROM disease_reports WHERE animalId = :animalId ORDER BY reportDate DESC")
    fun getReportsForAnimal(animalId: Long): Flow<List<DiseaseReport>>

    @Query("SELECT * FROM disease_reports ORDER BY reportDate DESC LIMIT 20")
    fun getRecentReports(): Flow<List<DiseaseReport>>
}
```

### 3.3 Database Class

```kotlin
@Database(
    entities = [
        FarmerProfile::class,
        Animal::class,
        VaccinationRecord::class,
        CampEvent::class,
        DiseaseReport::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class GramaVaxiDatabase : RoomDatabase() {
    abstract fun farmerDao(): FarmerDao
    abstract fun animalDao(): AnimalDao
    abstract fun vaccinationDao(): VaccinationDao
    abstract fun campDao(): CampDao
    abstract fun diseaseReportDao(): DiseaseReportDao

    companion object {
        @Volatile
        private var INSTANCE: GramaVaxiDatabase? = null

        fun getDatabase(context: Context): GramaVaxiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GramaVaxiDatabase::class.java,
                    "grama_vaxi_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// Type Converters
class Converters {
    @TypeConverter
    fun fromAnimalSpecies(value: AnimalSpecies): String = value.name

    @TypeConverter
    fun toAnimalSpecies(value: String): AnimalSpecies = AnimalSpecies.valueOf(value)

    @TypeConverter
    fun fromVaccineType(value: VaccineType): String = value.name

    @TypeConverter
    fun toVaccineType(value: String): VaccineType = VaccineType.valueOf(value)

    @TypeConverter
    fun fromSeverity(value: Severity): String = value.name

    @TypeConverter
    fun toSeverity(value: String): Severity = Severity.valueOf(value)
}
```

---

## 4. APPLICATION ARCHITECTURE

### 4.1 MVVM Pattern Structure

```
app/
├── data/
│   ├── database/
│   │   ├── entities/      (Animal, VaccinationRecord, etc.)
│   │   ├── dao/           (AnimalDao, VaccinationDao, etc.)
│   │   └── GramaVaxiDatabase.kt
│   ├── repository/
│   │   ├── AnimalRepository.kt
│   │   ├── VaccinationRepository.kt
│   │   └── CampRepository.kt
│   └── preferences/
│       └── UserPreferences.kt
├── domain/
│   ├── models/            (UI models if needed)
│   └── usecases/
│       ├── VaccineScheduler.kt
│       └── NotificationScheduler.kt
├── ui/
│   ├── onboarding/
│   │   ├── OnboardingFragment.kt
│   │   └── OnboardingViewModel.kt
│   ├── home/
│   │   ├── HomeFragment.kt
│   │   ├── HomeViewModel.kt
│   │   └── AnimalAdapter.kt
│   ├── animal/
│   │   ├── AddAnimalFragment.kt
│   │   ├── AnimalDetailFragment.kt
│   │   └── AnimalViewModel.kt
│   ├── calendar/
│   │   ├── CalendarFragment.kt
│   │   └── CalendarViewModel.kt
│   ├── notifications/
│   │   └── NotificationsFragment.kt
│   └── settings/
│       └── SettingsFragment.kt
├── workers/
│   ├── VaccinationReminderWorker.kt
│   └── CampAlertWorker.kt
├── utils/
│   ├── Constants.kt
│   ├── DateUtils.kt
│   ├── ImageUtils.kt
│   └── Extensions.kt
└── MainActivity.kt
```

### 4.2 Repository Pattern Example

```kotlin
class AnimalRepository(
    private val animalDao: AnimalDao,
    private val vaccinationDao: VaccinationDao
) {
    // Flow automatically updates UI when data changes
    val allAnimals: Flow<List<Animal>> = animalDao.getAllAnimals()

    suspend fun insertAnimal(animal: Animal): Long {
        return animalDao.insertAnimal(animal)
    }

    suspend fun updateAnimal(animal: Animal) {
        animalDao.updateAnimal(animal)
    }

    suspend fun deleteAnimal(animal: Animal) {
        animalDao.deleteAnimal(animal)
    }

    fun getAnimalById(id: Long): Flow<Animal?> {
        return animalDao.getAnimalById(id)
    }

    fun getVaccinationHistory(animalId: Long): Flow<List<VaccinationRecord>> {
        return vaccinationDao.getVaccinationsForAnimal(animalId)
    }

    suspend fun addVaccination(record: VaccinationRecord): Long {
        return vaccinationDao.insertVaccination(record)
    }
}
```

### 4.3 ViewModel Example

```kotlin
class AnimalViewModel(
    private val repository: AnimalRepository,
    private val vaccineScheduler: VaccineScheduler
) : ViewModel() {

    val allAnimals: LiveData<List<Animal>> = 
        repository.allAnimals.asLiveData()

    private val _selectedAnimal = MutableLiveData<Animal?>()
    val selectedAnimal: LiveData<Animal?> = _selectedAnimal

    fun selectAnimal(id: Long) {
        viewModelScope.launch {
            repository.getAnimalById(id).collect {
                _selectedAnimal.value = it
            }
        }
    }

    fun addAnimal(
        name: String,
        species: AnimalSpecies,
        breed: String,
        dateOfBirth: Long,
        photoPath: String?,
        farmerId: Long
    ) {
        viewModelScope.launch {
            val animal = Animal(
                farmerId = farmerId,
                name = name,
                species = species,
                breed = breed,
                dateOfBirth = dateOfBirth,
                photoPath = photoPath
            )
            val animalId = repository.insertAnimal(animal)
            
            // Schedule initial vaccination reminders
            vaccineScheduler.scheduleInitialVaccines(animalId, species, dateOfBirth)
        }
    }

    fun deleteAnimal(animal: Animal) {
        viewModelScope.launch {
            repository.deleteAnimal(animal)
            // Cancel associated notifications
            NotificationScheduler.cancelAnimalNotifications(animal.id)
        }
    }
}

// ViewModelFactory
class AnimalViewModelFactory(
    private val repository: AnimalRepository,
    private val vaccineScheduler: VaccineScheduler
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimalViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AnimalViewModel(repository, vaccineScheduler) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
```

---

## 5. FEATURE IMPLEMENTATION GUIDE

### 5.1 Vaccine Schedule Calculator

```kotlin
class VaccineScheduler(private val context: Context) {

    /**
     * Calculate next due date based on vaccine type
     */
    fun calculateNextDueDate(
        lastVaccinatedDate: Long,
        vaccineType: VaccineType
    ): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = lastVaccinatedDate
        calendar.add(Calendar.MONTH, vaccineType.intervalMonths)
        return calendar.timeInMillis
    }

    /**
     * Get recommended vaccines for species
     */
    fun getRecommendedVaccines(species: AnimalSpecies): List<VaccineType> {
        return when (species) {
            AnimalSpecies.CATTLE -> listOf(
                VaccineType.FMD,  // Every 6 months
                VaccineType.HS,   // Annually
                VaccineType.BQ    // Annually
            )
            AnimalSpecies.GOAT, AnimalSpecies.SHEEP -> listOf(
                VaccineType.PPR,  // Annually
                VaccineType.HS    // Annually
            )
        }
    }

    /**
     * Schedule initial vaccination reminders when animal is registered
     */
    suspend fun scheduleInitialVaccines(
        animalId: Long,
        species: AnimalSpecies,
        dateOfBirth: Long
    ) {
        val recommendedVaccines = getRecommendedVaccines(species)
        val vaccinationDao = GramaVaxiDatabase.getDatabase(context).vaccinationDao()

        recommendedVaccines.forEach { vaccineType ->
            val firstDueDate = calculateFirstDoseDate(dateOfBirth, vaccineType)
            
            val record = VaccinationRecord(
                animalId = animalId,
                vaccineType = vaccineType,
                dateAdministered = 0, // Not yet administered
                nextDueDate = firstDueDate,
                notificationScheduled = false
            )
            
            val recordId = vaccinationDao.insertVaccination(record)
            
            // Schedule notification
            NotificationScheduler.scheduleVaccinationReminder(
                context,
                recordId,
                animalId,
                vaccineType,
                firstDueDate
            )
        }
    }

    private fun calculateFirstDoseDate(dateOfBirth: Long, vaccineType: VaccineType): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = dateOfBirth
        
        // FMD: 4 months after birth
        // PPR: 3 months after birth
        // Others: 6 months after birth
        val monthsToAdd = when (vaccineType) {
            VaccineType.FMD -> 4
            VaccineType.PPR -> 3
            else -> 6
        }
        
        calendar.add(Calendar.MONTH, monthsToAdd)
        return calendar.timeInMillis
    }

    /**
     * Check if vaccination is overdue
     */
    fun isOverdue(nextDueDate: Long): Boolean {
        return nextDueDate < System.currentTimeMillis()
    }

    /**
     * Get status (Up to Date, Due Soon, Overdue)
     */
    fun getVaccinationStatus(nextDueDate: Long): VaccinationStatus {
        val now = System.currentTimeMillis()
        val daysUntilDue = TimeUnit.MILLISECONDS.toDays(nextDueDate - now)

        return when {
            daysUntilDue < 0 -> VaccinationStatus.OVERDUE
            daysUntilDue <= 7 -> VaccinationStatus.DUE_SOON
            else -> VaccinationStatus.UP_TO_DATE
        }
    }
}

enum class VaccinationStatus {
    UP_TO_DATE,   // ಅಪ್-ಟು-ಡೇಟ್
    DUE_SOON,     // ಶೀಘ್ರದಲ್ಲಿ ಬೇಕು
    OVERDUE       // ತಪ್ಪಿದೆ
}
```

### 5.2 Image Handling

```kotlin
object ImageUtils {

    /**
     * Capture photo using CameraX
     */
    fun capturePhoto(
        context: Context,
        imageCapture: ImageCapture,
        onSuccess: (File) -> Unit,
        onError: (Exception) -> Unit
    ) {
        val photoFile = createImageFile(context)
        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    val savedFile = compressImage(photoFile)
                    onSuccess(savedFile)
                }

                override fun onError(exception: ImageCaptureException) {
                    onError(exception)
                }
            }
        )
    }

    /**
     * Create temporary image file
     */
    private fun createImageFile(context: Context): File {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            .format(Date())
        val storageDir = context.getFilesDir()
        return File(storageDir, "ANIMAL_$timestamp.jpg")
    }

    /**
     * Compress image to max 500KB
     */
    fun compressImage(file: File, maxSizeKB: Int = 500): File {
        val bitmap = BitmapFactory.decodeFile(file.absolutePath)
        var quality = 90
        var streamLength: Int

        do {
            val bmpStream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, bmpStream)
            streamLength = bmpStream.size() / 1024 // in KB
            quality -= 5
        } while (streamLength > maxSizeKB && quality > 0)

        val fos = FileOutputStream(file)
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, fos)
        fos.close()

        return file
    }

    /**
     * Delete image file
     */
    fun deleteImage(path: String): Boolean {
        val file = File(path)
        return if (file.exists()) file.delete() else false
    }

    /**
     * Load image with Coil
     */
    fun loadImage(imageView: ImageView, path: String?) {
        if (path != null) {
            imageView.load(File(path)) {
                crossfade(true)
                placeholder(R.drawable.ic_animal_placeholder)
                error(R.drawable.ic_animal_placeholder)
                transformations(RoundedCornersTransformation(16f))
            }
        } else {
            imageView.setImageResource(R.drawable.ic_animal_placeholder)
        }
    }
}
```

---

## 6. SCREEN-BY-SCREEN IMPLEMENTATION

### 6.1 Onboarding Fragment

```kotlin
class OnboardingFragment : Fragment() {
    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var userPreferences: UserPreferences

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        userPreferences = UserPreferences(requireContext())
        
        setupTalukSpinner()
        setupSubmitButton()
    }

    private fun setupTalukSpinner() {
        val taluks = resources.getStringArray(R.array.karnataka_taluks)
        val adapter = ArrayAdapter(
            requireContext(),
            R.layout.spinner_item,
            taluks
        )
        binding.spinnerTaluk.adapter = adapter
    }

    private fun setupSubmitButton() {
        binding.btnStart.setOnClickListener {
            val name = binding.etFarmerName.text.toString().trim()
            val village = binding.etVillage.text.toString().trim()
            val taluk = binding.spinnerTaluk.selectedItem.toString()

            if (validateInputs(name, village)) {
                lifecycleScope.launch {
                    saveFarmerProfile(name, village, taluk)
                    userPreferences.setOnboardingComplete(true)
                    navigateToHome()
                }
            }
        }
    }

    private fun validateInputs(name: String, village: String): Boolean {
        return when {
            name.isEmpty() -> {
                binding.tilFarmerName.error = getString(R.string.error_name_required)
                false
            }
            village.isEmpty() -> {
                binding.tilVillage.error = getString(R.string.error_village_required)
                false
            }
            else -> true
        }
    }

    private suspend fun saveFarmerProfile(name: String, village: String, taluk: String) {
        val database = GramaVaxiDatabase.getDatabase(requireContext())
        val profile = FarmerProfile(
            name = name,
            village = village,
            taluk = taluk
        )
        database.farmerDao().insertFarmer(profile)
    }

    private fun navigateToHome() {
        findNavController().navigate(R.id.action_onboarding_to_home)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

### 6.2 Home Fragment (Animal Ledger)

```kotlin
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AnimalViewModel by viewModels {
        val repository = (requireActivity().application as GramaVaxiApp).animalRepository
        val scheduler = VaccineScheduler(requireContext())
        AnimalViewModelFactory(repository, scheduler)
    }
    
    private lateinit var animalAdapter: AnimalAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupFab()
        observeAnimals()
        loadFarmerInfo()
    }

    private fun setupRecyclerView() {
        animalAdapter = AnimalAdapter(
            onItemClick = { animal ->
                navigateToAnimalDetail(animal.id)
            }
        )
        
        binding.rvAnimals.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = animalAdapter
            addItemDecoration(GridSpacingItemDecoration(2, 16, true))
        }
    }

    private fun setupFab() {
        binding.fabAddAnimal.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_addAnimal)
        }
    }

    private fun observeAnimals() {
        viewModel.allAnimals.observe(viewLifecycleOwner) { animals ->
            if (animals.isEmpty()) {
                binding.emptyState.visibility = View.VISIBLE
                binding.rvAnimals.visibility = View.GONE
            } else {
                binding.emptyState.visibility = View.GONE
                binding.rvAnimals.visibility = View.VISIBLE
                animalAdapter.submitList(animals)
            }
            binding.tvAnimalCount.text = getString(R.string.total_animals, animals.size)
        }
    }

    private fun loadFarmerInfo() {
        lifecycleScope.launch {
            val database = GramaVaxiDatabase.getDatabase(requireContext())
            database.farmerDao().getFarmerProfile().collect { farmer ->
                farmer?.let {
                    binding.tvFarmerName.text = it.name
                    binding.tvVillage.text = "${it.village}, ${it.taluk}"
                }
            }
        }
    }

    private fun navigateToAnimalDetail(animalId: Long) {
        val action = HomeFragmentDirections.actionHomeToAnimalDetail(animalId)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

// Adapter
class AnimalAdapter(
    private val onItemClick: (Animal) -> Unit
) : ListAdapter<Animal, AnimalAdapter.AnimalViewHolder>(AnimalDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val binding = ItemAnimalCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnimalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClick)
    }

    class AnimalViewHolder(
        private val binding: ItemAnimalCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(animal: Animal, onItemClick: (Animal) -> Unit) {
            binding.apply {
                tvAnimalName.text = animal.name
                tvBreed.text = animal.breed
                ivSpeciesIcon.setImageResource(getSpeciesIcon(animal.species))
                
                ImageUtils.loadImage(ivAnimalPhoto, animal.photoPath)
                
                // Load vaccination status
                loadVaccinationStatus(animal.id)
                
                root.setOnClickListener { onItemClick(animal) }
            }
        }

        private fun loadVaccinationStatus(animalId: Long) {
            // This would be better done in ViewModel with combined data
            val database = GramaVaxiDatabase.getDatabase(binding.root.context)
            CoroutineScope(Dispatchers.Main).launch {
                database.vaccinationDao()
                    .getVaccinationsForAnimal(animalId)
                    .collect { vaccinations ->
                        if (vaccinations.isNotEmpty()) {
                            val nextDue = vaccinations.minByOrNull { it.nextDueDate }
                            nextDue?.let { updateStatusBadge(it.nextDueDate) }
                        }
                    }
            }
        }

        private fun updateStatusBadge(nextDueDate: Long) {
            val scheduler = VaccineScheduler(binding.root.context)
            val status = scheduler.getVaccinationStatus(nextDueDate)
            
            binding.apply {
                when (status) {
                    VaccinationStatus.UP_TO_DATE -> {
                        statusBadge.setBackgroundResource(R.drawable.bg_status_green)
                        statusBadge.text = "✅"
                    }
                    VaccinationStatus.DUE_SOON -> {
                        statusBadge.setBackgroundResource(R.drawable.bg_status_yellow)
                        statusBadge.text = "⚠️"
                    }
                    VaccinationStatus.OVERDUE -> {
                        statusBadge.setBackgroundResource(R.drawable.bg_status_red)
                        statusBadge.text = "🔴"
                    }
                }
                
                val daysUntil = TimeUnit.MILLISECONDS.toDays(
                    nextDueDate - System.currentTimeMillis()
                )
                tvNextVaccine.text = if (daysUntil < 0) {
                    binding.root.context.getString(R.string.overdue)
                } else {
                    binding.root.context.getString(R.string.due_in_days, daysUntil)
                }
            }
        }

        private fun getSpeciesIcon(species: AnimalSpecies): Int {
            return when (species) {
                AnimalSpecies.CATTLE -> R.drawable.ic_cow
                AnimalSpecies.GOAT -> R.drawable.ic_goat
                AnimalSpecies.SHEEP -> R.drawable.ic_sheep
            }
        }
    }

    class AnimalDiffCallback : DiffUtil.ItemCallback<Animal>() {
        override fun areItemsTheSame(oldItem: Animal, newItem: Animal) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Animal, newItem: Animal) =
            oldItem == newItem
    }
}
```

### 6.3 Add Animal Fragment

```kotlin
class AddAnimalFragment : Fragment() {
    private var _binding: FragmentAddAnimalBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AnimalViewModel by viewModels()
    
    private var selectedSpecies: AnimalSpecies? = null
    private var selectedPhotoPath: String? = null
    private var farmerId: Long = 0
    
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            binding.ivAnimalPhoto.setImageURI(photoUri)
            selectedPhotoPath = photoUri?.path
        }
    }
    
    private val galleryLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            binding.ivAnimalPhoto.setImageURI(it)
            selectedPhotoPath = copyImageToInternalStorage(it)
        }
    }
    
    private var photoUri: Uri? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddAnimalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadFarmerId()
        setupPhotoButtons()
        setupSpeciesSelection()
        setupBreedSpinner()
        setupDatePicker()
        setupSaveButton()
    }

    private fun loadFarmerId() {
        lifecycleScope.launch {
            val database = GramaVaxiDatabase.getDatabase(requireContext())
            database.farmerDao().getFarmerProfile().collect { farmer ->
                farmerId = farmer?.id ?: 0
            }
        }
    }

    private fun setupPhotoButtons() {
        binding.btnCamera.setOnClickListener {
            if (checkCameraPermission()) {
                launchCamera()
            }
        }
        
        binding.btnGallery.setOnClickListener {
            galleryLauncher.launch("image/*")
        }
    }

    private fun launchCamera() {
        photoUri = createImageUri()
        cameraLauncher.launch(photoUri)
    }

    private fun createImageUri(): Uri {
        val image = File(requireContext().filesDir, "animal_${System.currentTimeMillis()}.jpg")
        return FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            image
        )
    }

    private fun setupSpeciesSelection() {
        binding.btnCattle.setOnClickListener {
            selectSpecies(AnimalSpecies.CATTLE, binding.btnCattle)
        }
        binding.btnGoat.setOnClickListener {
            selectSpecies(AnimalSpecies.GOAT, binding.btnGoat)
        }
        binding.btnSheep.setOnClickListener {
            selectSpecies(AnimalSpecies.SHEEP, binding.btnSheep)
        }
    }

    private fun selectSpecies(species: AnimalSpecies, button: MaterialCardView) {
        selectedSpecies = species
        
        // Reset all buttons
        listOf(binding.btnCattle, binding.btnGoat, binding.btnSheep).forEach {
            it.strokeWidth = 0
            it.setCardBackgroundColor(
                ContextCompat.getColor(requireContext(), R.color.white)
            )
        }
        
        // Highlight selected
        button.strokeWidth = 4
        button.setCardBackgroundColor(
            ContextCompat.getColor(requireContext(), R.color.primary_light)
        )
        
        // Update breed options
        updateBreedOptions(species)
    }

    private fun updateBreedOptions(species: AnimalSpecies) {
        val breedsArray = when (species) {
            AnimalSpecies.CATTLE -> R.array.cattle_breeds
            AnimalSpecies.GOAT -> R.array.goat_breeds
            AnimalSpecies.SHEEP -> R.array.sheep_breeds
        }
        
        val breeds = resources.getStringArray(breedsArray)
        val adapter = ArrayAdapter(requireContext(), R.layout.spinner_item, breeds)
        binding.spinnerBreed.adapter = adapter
    }

    private fun setupDatePicker() {
        binding.btnDatePicker.setOnClickListener {
            val calendar = Calendar.getInstance()
            
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    binding.tvSelectedDate.text = dateFormat.format(calendar.time)
                    binding.tvSelectedDate.tag = calendar.timeInMillis
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupSaveButton() {
        binding.btnSave.setOnClickListener {
            saveAnimal()
        }
    }

    private fun saveAnimal() {
        val name = binding.etAnimalName.text.toString().trim()
        val species = selectedSpecies
        val breed = binding.spinnerBreed.selectedItem?.toString() ?: ""
        val dateOfBirth = binding.tvSelectedDate.tag as? Long
        
        // Validation
        when {
            name.isEmpty() -> {
                binding.tilAnimalName.error = getString(R.string.error_name_required)
                return
            }
            species == null -> {
                Toast.makeText(requireContext(), R.string.error_select_species, Toast.LENGTH_SHORT).show()
                return
            }
            dateOfBirth == null -> {
                Toast.makeText(requireContext(), R.string.error_select_date, Toast.LENGTH_SHORT).show()
                return
            }
        }
        
        // Save
        viewModel.addAnimal(
            name = name,
            species = species,
            breed = breed,
            dateOfBirth = dateOfBirth,
            photoPath = selectedPhotoPath,
            farmerId = farmerId
        )
        
        // Show success and navigate back
        Toast.makeText(requireContext(), R.string.animal_added_success, Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }

    private fun copyImageToInternalStorage(uri: Uri): String {
        val inputStream = requireContext().contentResolver.openInputStream(uri)
        val file = File(requireContext().filesDir, "animal_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        
        inputStream?.copyTo(outputStream)
        inputStream?.close()
        outputStream.close()
        
        // Compress
        ImageUtils.compressImage(file)
        
        return file.absolutePath
    }

    private fun checkCameraPermission(): Boolean {
        return if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.CAMERA), CAMERA_PERMISSION_CODE)
            false
        } else {
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val CAMERA_PERMISSION_CODE = 100
    }
}
```

---

## 7. BACKGROUND WORK & NOTIFICATIONS

### 7.1 Notification Scheduler

```kotlin
object NotificationScheduler {

    private const val CHANNEL_ID = "vaccination_alerts"
    private const val CHANNEL_NAME = "Vaccination Reminders"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = "Notifications for vaccination reminders and camp alerts"
                enableVibration(true)
                enableLights(true)
            }
            
            val notificationManager = context.getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Schedule vaccination reminder
     */
    fun scheduleVaccinationReminder(
        context: Context,
        recordId: Long,
        animalId: Long,
        vaccineType: VaccineType,
        dueDate: Long
    ): String {
        // Calculate delay (notify 3 days before due date at 9 AM)
        val reminderTime = dueDate - TimeUnit.DAYS.toMillis(3)
        val delay = reminderTime - System.currentTimeMillis()
        
        if (delay < 0) return "" // Past due, don't schedule
        
        val data = workDataOf(
            "record_id" to recordId,
            "animal_id" to animalId,
            "vaccine_type" to vaccineType.name,
            "due_date" to dueDate
        )
        
        val workRequest = OneTimeWorkRequestBuilder<VaccinationReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .addTag("vaccination_$animalId")
            .build()
        
        WorkManager.getInstance(context).enqueue(workRequest)
        
        return workRequest.id.toString()
    }

    /**
     * Schedule camp alerts (3 days before, 1 day before, day-of)
     */
    fun scheduleCampAlerts(
        context: Context,
        campEvent: CampEvent
    ): List<String> {
        val workIds = mutableListOf<String>()
        val campDate = campEvent.campDate
        
        // Alert 3 days before at 3 PM
        val alert3Days = campDate - TimeUnit.DAYS.toMillis(3)
        workIds.add(scheduleCampAlert(context, campEvent, alert3Days, "3_days"))
        
        // Alert 1 day before at 9 AM
        val alert1Day = campDate - TimeUnit.DAYS.toMillis(1)
        workIds.add(scheduleCampAlert(context, campEvent, alert1Day, "1_day"))
        
        // Alert on camp day at 7 AM
        workIds.add(scheduleCampAlert(context, campEvent, campDate, "today"))
        
        return workIds
    }

    private fun scheduleCampAlert(
        context: Context,
        campEvent: CampEvent,
        alertTime: Long,
        tag: String
    ): String {
        val delay = alertTime - System.currentTimeMillis()
        
        if (delay < 0) return ""
        
        val data = workDataOf(
            "camp_id" to campEvent.id,
            "location" to campEvent.location,
            "camp_date" to campEvent.campDate,
            "alert_type" to tag
        )
        
        val workRequest = OneTimeWorkRequestBuilder<CampAlertWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .addTag("camp_${campEvent.id}_$tag")
            .build()
        
        WorkManager.getInstance(context).enqueue(workRequest)
        
        return workRequest.id.toString()
    }

    /**
     * Cancel all notifications for an animal
     */
    fun cancelAnimalNotifications(animalId: Long) {
        // WorkManager.getInstance(context).cancelAllWorkByTag("vaccination_$animalId")
    }

    /**
     * Show immediate notification
     */
    fun showNotification(
        context: Context,
        title: String,
        message: String,
        notificationId: Int,
        pendingIntent: PendingIntent? = null
    ) {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
        
        pendingIntent?.let {
            builder.setContentIntent(it)
        }
        
        val notificationManager = NotificationManagerCompat.from(context)
        notificationManager.notify(notificationId, builder.build())
    }
}
```

### 7.2 Workers

```kotlin
class VaccinationReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val recordId = inputData.getLong("record_id", 0)
        val animalId = inputData.getLong("animal_id", 0)
        val vaccineType = inputData.getString("vaccine_type") ?: return Result.failure()
        val dueDate = inputData.getLong("due_date", 0)
        
        // Fetch animal details
        val database = GramaVaxiDatabase.getDatabase(applicationContext)
        val animal = database.animalDao().getAnimalById(animalId).first()
        
        animal?.let {
            val title = applicationContext.getString(R.string.notification_title_vaccination)
            val daysUntil = TimeUnit.MILLISECONDS.toDays(dueDate - System.currentTimeMillis())
            val message = applicationContext.getString(
                R.string.notification_message_vaccination,
                it.name,
                vaccineType,
                daysUntil
            )
            
            // Create intent to open animal detail
            val intent = Intent(applicationContext, MainActivity::class.java).apply {
                putExtra("navigate_to", "animal_detail")
                putExtra("animal_id", animalId)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            
            val pendingIntent = PendingIntent.getActivity(
                applicationContext,
                animalId.toInt(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            
            NotificationScheduler.showNotification(
                applicationContext,
                title,
                message,
                animalId.toInt(),
                pendingIntent
            )
        }
        
        return Result.success()
    }
}

class CampAlertWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val campId = inputData.getLong("camp_id", 0)
        val location = inputData.getString("location") ?: return Result.failure()
        val campDate = inputData.getLong("camp_date", 0)
        val alertType = inputData.getString("alert_type") ?: ""
        
        // Fetch animals due for vaccination around camp date
        val database = GramaVaxiDatabase.getDatabase(applicationContext)
        val animalsDue = database.vaccinationDao()
            .getAnimalsDueForCamp(campDate)
            .first()
        
        if (animalsDue.isNotEmpty()) {
            val title = when (alertType) {
                "3_days" -> applicationContext.getString(R.string.notification_title_camp_3days)
                "1_day" -> applicationContext.getString(R.string.notification_title_camp_1day)
                else -> applicationContext.getString(R.string.notification_title_camp_today)
            }
            
            val animalNames = animalsDue.joinToString(", ") { it.name }
            val message = applicationContext.getString(
                R.string.notification_message_camp,
                location,
                animalNames
            )
            
            val intent = Intent(applicationContext, MainActivity::class.java).apply {
                putExtra("navigate_to", "camp_details")
                putExtra("camp_id", campId)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            
            val pendingIntent = PendingIntent.getActivity(
                applicationContext,
                campId.toInt(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            
            NotificationScheduler.showNotification(
                applicationContext,
                title,
                message,
                campId.toInt(),
                pendingIntent
            )
        }
        
        return Result.success()
    }
}
```

---

## 8. LOCALIZATION IMPLEMENTATION

### 8.1 String Resources

**res/values/strings.xml (English)**
```xml
<resources>
    <string name="app_name">Grama-Vaxi</string>
    <string name="tagline">Your Livestock Health Guardian</string>
    
    <!-- Onboarding -->
    <string name="welcome">Welcome</string>
    <string name="farmer_name">Farmer Name</string>
    <string name="village_name">Village Name</string>
    <string name="taluk">Taluk</string>
    <string name="btn_start">Start</string>
    
    <!-- Home -->
    <string name="total_animals">Total Animals: %d</string>
    <string name="add_animal">Add Animal</string>
    <string name="empty_state_message">Add your first animal to get started</string>
    
    <!-- Animal Form -->
    <string name="register_animal">Register Animal</string>
    <string name="animal_name">Animal Name</string>
    <string name="select_species">Select Species</string>
    <string name="cattle">Cattle</string>
    <string name="goat">Goat</string>
    <string name="sheep">Sheep</string>
    <string name="breed">Breed</string>
    <string name="date_of_birth">Date of Birth</string>
    <string name="btn_camera">Camera</string>
    <string name="btn_gallery">Gallery</string>
    <string name="btn_save">Save</string>
    
    <!-- Vaccination -->
    <string name="vaccination_status">Vaccination Status</string>
    <string name="up_to_date">Up to Date</string>
    <string name="due_soon">Due Soon</string>
    <string name="overdue">Overdue</string>
    <string name="due_in_days">Due in %d days</string>
    <string name="last_vaccine">Last Vaccine</string>
    <string name="next_vaccine">Next Vaccine</string>
    <string name="vaccinated_today">Vaccinated Today</string>
    
    <!-- Notifications -->
    <string name="notification_title_vaccination">Vaccination Reminder</string>
    <string name="notification_message_vaccination">%s is due for %s vaccine in %d days</string>
    <string name="notification_title_camp_3days">Veterinary Camp in 3 Days!</string>
    <string name="notification_title_camp_1day">Camp Tomorrow!</string>
    <string name="notification_title_camp_today">Camp Today!</string>
    <string name="notification_message_camp">Camp at %s. Bring: %s</string>
    
    <!-- Errors -->
    <string name="error_name_required">Name is required</string>
    <string name="error_village_required">Village is required</string>
    <string name="error_select_species">Please select animal species</string>
    <string name="error_select_date">Please select date of birth</string>
    
    <!-- Success Messages -->
    <string name="animal_added_success">Animal registered successfully!</string>
    <string name="vaccination_updated">Vaccination record updated</string>
</resources>
```

**res/values-kn/strings.xml (Kannada)**
```xml
<resources>
    <string name="app_name">ಗ್ರಾಮ-ವ್ಯಾಕ್ಸಿ</string>
    <string name="tagline">ನಿಮ್ಮ ಪಶುಗಳ ಆರೋಗ್ಯ ರಕ್ಷಕ</string>
    
    <!-- Onboarding -->
    <string name="welcome">ಸ್ವಾಗತ</string>
    <string name="farmer_name">ರೈತರ ಹೆಸರು</string>
    <string name="village_name">ಗ್ರಾಮದ ಹೆಸರು</string>
    <string name="taluk">ತಾಲ್ಲೂಕು</string>
    <string name="btn_start">ಪ್ರಾರಂಭಿಸಿ</string>
    
    <!-- Home -->
    <string name="total_animals">ಒಟ್ಟು ಪ್ರಾಣಿಗಳು: %d</string>
    <string name="add_animal">ಪ್ರಾಣಿ ಸೇರಿಸಿ</string>
    <string name="empty_state_message">ನಿಮ್ಮ ಮೊದಲ ಪ್ರಾಣಿಯನ್ನು ಸೇರಿಸಿ</string>
    
    <!-- Animal Form -->
    <string name="register_animal">ಪ್ರಾಣಿ ನೋಂದಣಿ</string>
    <string name="animal_name">ಪ್ರಾಣಿ ಹೆಸರು</string>
    <string name="select_species">ಪ್ರಾಣಿ ಪ್ರಕಾರ ಆಯ್ಕೆಮಾಡಿ</string>
    <string name="cattle">ಹಸು</string>
    <string name="goat">ಮೇಕೆ</string>
    <string name="sheep">ಕುರಿ</string>
    <string name="breed">ತಳಿ</string>
    <string name="date_of_birth">ಹುಟ್ಟಿದ ದಿನಾಂಕ</string>
    <string name="btn_camera">ಕ್ಯಾಮೆರಾ</string>
    <string name="btn_gallery">ಗ್ಯಾಲರಿ</string>
    <string name="btn_save">ಉಳಿಸಿ</string>
    
    <!-- Vaccination -->
    <string name="vaccination_status">ಲಸಿಕೆ ಸ್ಥಿತಿ</string>
    <string name="up_to_date">ಅಪ್-ಟು-ಡೇಟ್</string>
    <string name="due_soon">ಶೀಘ್ರದಲ್ಲಿ ಬೇಕು</string>
    <string name="overdue">ತಪ್ಪಿದೆ</string>
    <string name="due_in_days">%d ದಿನಗಳಲ್ಲಿ</string>
    <string name="last_vaccine">ಕೊನೆಯ ಲಸಿಕೆ</string>
    <string name="next_vaccine">ಮುಂದಿನ ಲಸಿಕೆ</string>
    <string name="vaccinated_today">ಇಂದು ಲಸಿಕೆ ಹಾಕಿದೆ</string>
    
    <!-- Notifications -->
    <string name="notification_title_vaccination">ಲಸಿಕೆ ಜ್ಞಾಪನೆ</string>
    <string name="notification_message_vaccination">%s ಗೆ %s ಲಸಿಕೆ %d ದಿನಗಳಲ್ಲಿ ಬೇಕು</string>
    <string name="notification_title_camp_3days">3 ದಿನಗಳಲ್ಲಿ ಶಿಬಿರ!</string>
    <string name="notification_title_camp_1day">ನಾಳೆ ಶಿಬಿರ!</string>
    <string name="notification_title_camp_today">ಇಂದು ಶಿಬಿರ!</string>
    <string name="notification_message_camp">%s ದಲ್ಲಿ ಶಿಬಿರ. ತನ್ನಿ: %s</string>
    
    <!-- Errors -->
    <string name="error_name_required">ಹೆಸರು ಅಗತ್ಯವಿದೆ</string>
    <string name="error_village_required">ಗ್ರಾಮದ ಹೆಸರು ಅಗತ್ಯವಿದೆ</string>
    <string name="error_select_species">ದಯವಿಟ್ಟು ಪ್ರಾಣಿ ಪ್ರಕಾರ ಆಯ್ಕೆಮಾಡಿ</string>
    <string name="error_select_date">ದಯವಿಟ್ಟು ಹುಟ್ಟಿದ ದಿನಾಂಕ ಆಯ್ಕೆಮಾಡಿ</string>
    
    <!-- Success Messages -->
    <string name="animal_added_success">ಪ್ರಾಣಿ ಯಶಸ್ವಿಯಾಗಿ ನೋಂದಾಯಿಸಲಾಗಿದೆ!</string>
    <string name="vaccination_updated">ಲಸಿಕೆ ದಾಖಲೆ ನವೀಕರಿಸಲಾಗಿದೆ</string>
</resources>
```

### 8.2 Breeds Arrays

**res/values/arrays.xml**
```xml
<resources>
    <string-array name="karnataka_taluks">
        <item>Bangalore Urban</item>
        <item>Bangalore Rural</item>
        <item>Doddaballapur</item>
        <item>Devanahalli</item>
        <item>Mysore</item>
        <item>Mandya</item>
        <item>Hassan</item>
        <!-- Add all taluks -->
    </string-array>

    <string-array name="cattle_breeds">
        <item>Malnad Gidda</item>
        <item>Amrit Mahal</item>
        <item>Hallikar</item>
        <item>Krishna Valley</item>
        <item>Khillari</item>
        <item>Jersey Cross</item>
        <item>HF Cross</item>
        <item>Other</item>
    </string-array>

    <string-array name="goat_breeds">
        <item>Osmanabadi</item>
        <item>Kanni Aadu</item>
        <item>Malabari</item>
        <item>Boer</item>
        <item>Black Bengal</item>
        <item>Other</item>
    </string-array>

    <string-array name="sheep_breeds">
        <item>Bannur</item>
        <item>Mandya</item>
        <item>Hassan</item>
        <item>Deccani</item>
        <item>Other</item>
    </string-array>
</resources>
```

---

## 9. TESTING REQUIREMENTS

### 9.1 Unit Tests

```kotlin
@RunWith(JUnit4::class)
class VaccineSchedulerTest {

    private lateinit var scheduler: VaccineScheduler

    @Before
    fun setup() {
        scheduler = VaccineScheduler(ApplicationProvider.getApplicationContext())
    }

    @Test
    fun `calculate next due date for FMD adds 6 months`() {
        val lastDate = Calendar.getInstance().apply {
            set(2026, 0, 1) // Jan 1, 2026
        }.timeInMillis

        val nextDate = scheduler.calculateNextDueDate(lastDate, VaccineType.FMD)

        val expected = Calendar.getInstance().apply {
            set(2026, 6, 1) // July 1, 2026
        }.timeInMillis

        assertEquals(expected, nextDate)
    }

    @Test
    fun `get recommended vaccines for cattle includes FMD, HS, BQ`() {
        val vaccines = scheduler.getRecommendedVaccines(AnimalSpecies.CATTLE)
        
        assertTrue(vaccines.contains(VaccineType.FMD))
        assertTrue(vaccines.contains(VaccineType.HS))
        assertTrue(vaccines.contains(VaccineType.BQ))
    }

    @Test
    fun `overdue status when next due date is in past`() {
        val pastDate = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(10)
        val status = scheduler.getVaccinationStatus(pastDate)
        
        assertEquals(VaccinationStatus.OVERDUE, status)
    }

    @Test
    fun `due soon status when next due date is within 7 days`() {
        val futureDate = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(5)
        val status = scheduler.getVaccinationStatus(futureDate)
        
        assertEquals(VaccinationStatus.DUE_SOON, status)
    }
}
```

### 9.2 Instrumented Tests

```kotlin
@RunWith(AndroidJUnit4::class)
class DatabaseTest {

    private lateinit var database: GramaVaxiDatabase
    private lateinit var animalDao: AnimalDao

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, GramaVaxiDatabase::class.java).build()
        animalDao = database.animalDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndRetrieveAnimal() = runBlocking {
        val animal = Animal(
            farmerId = 1,
            name = "Lakshmi",
            species = AnimalSpecies.CATTLE,
            breed = "Malnad Gidda",
            dateOfBirth = System.currentTimeMillis(),
            photoPath = null
        )

        val id = animalDao.insertAnimal(animal)
        val retrieved = animalDao.getAnimalById(id).first()

        assertNotNull(retrieved)
        assertEquals("Lakshmi", retrieved?.name)
        assertEquals(AnimalSpecies.CATTLE, retrieved?.species)
    }

    @Test
    fun deleteAnimalRemovesFromDatabase() = runBlocking {
        val animal = Animal(
            farmerId = 1,
            name = "Test Animal",
            species = AnimalSpecies.GOAT,
            breed = "Osmanabadi",
            dateOfBirth = System.currentTimeMillis(),
            photoPath = null
        )

        val id = animalDao.insertAnimal(animal)
        var retrieved = animalDao.getAnimalById(id).first()
        assertNotNull(retrieved)

        animalDao.deleteAnimal(retrieved!!)
        retrieved = animalDao.getAnimalById(id).first()
        assertNull(retrieved)
    }
}
```

---

## 10. BUILD & DEPLOYMENT

### 10.1 Gradle Configuration

**proguard-rules.pro**
```proguard
# Keep Room entities
-keep class com.rural.gramavaxi.data.database.entities.** { *; }

# Keep Gson classes for JSON parsing
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }

# Keep WorkManager
-keep class androidx.work.** { *; }

# Keep Coil image loading
-keep class coil.** { *; }
```

### 10.2 Build Variants

```kotlin
// In build.gradle.kts
android {
    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-DEBUG"
            isDebuggable = true
        }
        
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    
    flavorDimensions += "version"
    productFlavors {
        create("free") {
            dimension = "version"
            applicationIdSuffix = ".free"
        }
        create("premium") {
            dimension = "version"
            applicationIdSuffix = ".premium"
        }
    }
}
```

### 10.3 APK Signing

```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("release-keystore.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = "grama-vaxi-key"
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }
}
```

### 10.4 Testing Checklist

**Before Release:**
- [ ] All unit tests pass
- [ ] All instrumented tests pass
- [ ] Test on Android 8.0 (min SDK)
- [ ] Test on Android 14 (target SDK)
- [ ] Test notification delivery when app is:
  - [ ] In foreground
  - [ ] In background
  - [ ] Completely closed
  - [ ] After device reboot
- [ ] Test offline functionality (airplane mode)
- [ ] Test Kannada language UI
- [ ] Test camera permissions
- [ ] Test notification permissions (Android 13+)
- [ ] Test with 0 animals
- [ ] Test with 50+ animals
- [ ] Test image compression (<500KB)
- [ ] Verify WorkManager jobs persist after:
  - [ ] App force-stop
  - [ ] Device reboot
  - [ ] System battery optimization

---

## 11. DEPLOYMENT STEPS FOR AI

### 11.1 Project Initialization

```bash
# Create new Android project
# Package name: com.rural.gramavaxi
# Minimum SDK: 26
# Language: Kotlin
# Build system: Gradle (Kotlin DSL)

# Initialize Git
git init
git add .
git commit -m "Initial commit: Grama-Vaxi project structure"
```

### 11.2 Implementation Order

**Phase 1: Foundation (Week 1)**
1. Set up database (Room) - All entities and DAOs
2. Create repositories
3. Build onboarding screen
4. Implement home screen with empty state

**Phase 2: Core Features (Week 2)**
5. Add animal registration screen
6. Implement animal detail screen (health card)
7. Build vaccination history display
8. Create vaccine calculator logic

**Phase 3: Notifications (Week 3)**
9. Implement WorkManager setup
10. Create notification workers
11. Test notification scheduling
12. Build camp alert entry screen

**Phase 4: Polish (Week 4)**
13. Implement calendar view
14. Add Kannada localization
15. Create settings screen
16. Implement disease report (simulated)
17. Add tutorial overlay

**Phase 5: Testing & Release**
18. Write all unit tests
19. Perform UI testing
20. Fix bugs
21. Optimize performance
22. Generate signed APK

---

## 12. CRITICAL SUCCESS FACTORS

### 12.1 Must-Have Features

✅ **Offline First**
- ALL data stored in Room DB
- No internet required for core functions
- WorkManager persists notifications

✅ **Reliable Notifications**
- Test on multiple Android versions
- Handle doze mode correctly
- Persist across reboots

✅ **Kannada Language**
- All UI strings in both languages
- Auto-detect system language
- Test with Kannada emulator

✅ **Simple UI**
- Icon-first navigation
- Large buttons (56dp+)
- Minimal text dependency

✅ **MVVM Architecture**
- ViewModels for all screens
- Repository pattern
- No direct DB access from UI

---

## 13. FINAL NOTES FOR AI DEVELOPER

### What This App Does:
- Tracks livestock vaccination schedules
- Sends reminders before vaccines are due
- Alerts farmers about government camps
- Maintains digital health cards per animal
- Works completely offline

### Core Technical Challenges:
1. **WorkManager reliability** - Ensure notifications fire even when app is killed
2. **Image storage** - Compress and store efficiently
3. **Date calculations** - Handle vaccine schedules correctly
4. **Localization** - Full Kannada support without breaking layouts

### Key Files to Generate:
- 15 Kotlin files (Entities, DAOs, Repositories, ViewModels, Fragments)
- 12 XML layouts
- 2 Worker classes
- Navigation graph
- Localized strings (English + Kannada)
- Gradle dependencies

### Testing Priority:
1. Notification delivery (highest priority)
2. Database operations
3. Vaccine date calculations
4. UI responsiveness

---

**END OF SOP**

---

This complete SOP provides every technical detail needed to build the Grama-Vaxi app. You can now:

1. **Use the screen prompts** (Part 1) with AI image generators to create UI mockups
2. **Give this entire SOP document** to an AI code generator (like Cursor, GitHub Copilot, or Claude) to implement the full Android app

The SOP includes:
- Complete database schema
- All architecture patterns
- Full code examples
- Localization setup
- Testing requirements
- Build configuration
- Implementation timeline

Would you like me to:
1. Create additional screen mockup prompts?
2. Generate specific code files?
3. Create a visual architecture diagram?
4. Add more detailed notification flow charts?