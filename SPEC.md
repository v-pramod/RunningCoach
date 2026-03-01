# Strava Coach - Specification Document

## 1. Project Overview

**Project Name:** StravaCoach  
**Type:** Android Mobile Application  
**Core Functionality:** A Strava clone that allows users to upload .FIT workout files, stores them locally, and provides AI-powered running coach analysis and feedback.

## 2. Technology Stack & Choices

| Component | Choice |
|-----------|--------|
| Language | Kotlin 1.9.x |
| Min SDK | 26 (Android 8.0) |
| Target SDK | 34 |
| Architecture | MVVM + Clean Architecture |
| Database | Room (SQLite) |
| DI | Hilt |
| Async | Kotlin Coroutines + Flow |
| UI | Jetpack Compose + Material 3 |
| Navigation | Jetpack Navigation Compose |
| File Picker | Android Storage Access Framework |
| FIT Parsing | FitSDK (Garmin FIT protocol) |
| AI Coach | Local rules-based analysis engine |

## 3. Feature List

### F1: .FIT File Upload
- User selects .fit file from device storage
- Parse FIT file to extract workout data
- Extract: timestamp, position, distance, speed, heart rate, cadence

### F2: Run Data Storage
- Store parsed workout in local SQLite via Room
- Store: date, duration, distance, avg pace, avg HR, max HR, elevation gain
- List all stored workouts

### F3: Run Detail View
- Display detailed stats for a single run
- Show: map (if GPS data), pace chart, heart rate zones

### F4: AI Running Coach Analysis
- Analyze run metrics (pace, HR, distance)
- Provide feedback based on:
  - Pace consistency
  - Heart rate zone distribution
  - Training load assessment
  - Recovery recommendations
  - Improvement suggestions

### F5: Run History
- List all past runs
- Sort by date (newest first)
- Show summary stats per run

## 4. UI/UX Design Direction

- **Visual Style:** Material Design 3 with dynamic theming
- **Color Scheme:** Orange/Red primary (athletic feel), dark mode support
- **Layout:** Bottom navigation with 3 tabs:
  1. **Home** - Recent runs + quick upload
  2. **History** - All runs list
  3. **Coach** - AI insights and tips
- **Upload Flow:** FAB (floating action button) for quick .fit upload

## 5. Data Models

### RunEntity
- id (Long, PK)
- startTime (Long - epoch millis)
- duration (Long - seconds)
- distance (Double - meters)
- avgPace (Double - sec/km)
- maxPace (Double - sec/km)
- avgHeartRate (Int)
- maxHeartRate (Int)
- elevationGain (Double - meters)
- coachFeedback (String)
- fileName (String)

### RunDetailEntity
- id (Long, PK)
- runId (Long, FK)
- timestamp (Long)
- latitude (Double)
- longitude (Double)
- altitude (Double)
- heartRate (Int)
- speed (Double)

## 6. AI Coach Analysis Rules

| Metric | Condition | Feedback |
|--------|-----------|----------|
| Pace | CV < 10% | "Great pace consistency!" |
| Pace | CV > 20% | "Try to maintain steadier pace" |
| HR Zone 1-2 | > 70% | "Good aerobic base building" |
| HR Zone 4-5 | > 30% | "High intensity - ensure proper recovery" |
| Distance | > 10km | "Long run - remember to taper" |
| Recovery | Last 3 hard days | "Consider rest day - accumulated fatigue" |
