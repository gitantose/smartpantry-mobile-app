# SmartPantry Mobile App

<p align="center">
  <img src="docs/screens/screen1.jpeg" width="260" alt="SmartPantry screen 1">
  <img src="docs/screens/screen2.jpeg" width="260" alt="SmartPantry screen 2">
  <img src="docs/screens/screen3.jpeg" width="260" alt="SmartPantry screen 3">
</p>

## Overview

SmartPantry is a full-stack mobile application for food inventory, diet tracking, nutrition monitoring, and shopping-list generation. The project combines a native Android client built with Kotlin and Jetpack Compose with a Python/Flask backend connected to Firebase services.

The app is designed around a practical home-food workflow: users can manage pantry products, scan or search food items, track daily meals, monitor nutritional statistics, and generate shopping lists from diet plans and current pantry availability.

## Main Features

- Native Android UI built with Jetpack Compose.
- Firebase Authentication and Firestore-backed user data.
- Pantry management with product search, barcode lookup, quantity tracking, and nutritional metadata.
- Daily meal tracking with calories and macro-nutrient aggregation.
- Diet planning and generated shopping lists.
- Nearby supermarket lookup through Google Places integration.
- Flask backend exposing REST endpoints consumed by the mobile app through Retrofit.
- Scripts for Firestore data seeding and maintenance.

## Repository Structure

```text
.
+-- android-app/   # Kotlin Android application
+-- backend/       # Flask backend and data services
+-- docs/screens/  # Representative app screenshots
```

## Technology Stack

- Mobile: Kotlin, Android, Jetpack Compose, Material 3, Retrofit, Coroutines, CameraX, Google ML Kit barcode scanning.
- Backend: Python, Flask, Firebase Admin SDK, Firestore, Requests.
- Cloud/data: Firebase Authentication, Cloud Firestore, Firebase Storage, Google Places API.
- Build tools: Gradle Wrapper for Android and pip for Python dependencies.

## Requirements

- Android Studio with Android SDK 35.
- JDK 11 or newer.
- Python 3.10 or newer.
- A Firebase project with Authentication and Firestore enabled.
- A Firebase Android configuration file.
- A Firebase service-account JSON file for the backend.
- Optional: a Google Places API key for nearby-supermarket search.

## Configuration Files Not Included

The following local/private files are intentionally excluded from the public repository:

- `android-app/app/google-services.json`
- `backend/serviceAccountKey.json`
- `backend/mapsApiKey.json`

Use the provided `.example` files as templates:

- `android-app/app/google-services.json.example`
- `backend/serviceAccountKey.json.example`
- `backend/mapsApiKey.json.example`

## Backend Setup

Create a virtual environment and install dependencies:

```powershell
cd backend
python -m venv .venv
.\.venv\Scripts\Activate.ps1
pip install -r requirements.txt
```

Add your Firebase service-account file:

```powershell
Copy-Item serviceAccountKey.json.example serviceAccountKey.json
```

Then replace the example values with your real Firebase credentials, or point the backend to another local path:

```powershell
$env:FIREBASE_SERVICE_ACCOUNT = "C:\path\to\serviceAccountKey.json"
```

If you want to enable nearby-supermarket search, configure Google Places:

```powershell
$env:GOOGLE_PLACES_API_KEY = "your_google_places_api_key"
```

Run the backend:

```powershell
python app.py
```

By default, the Android emulator can reach the local backend through `http://10.0.2.2:5001/`.

## Android Setup

Open `android-app/` in Android Studio.

Add your Firebase Android config:

```powershell
Copy-Item android-app\app\google-services.json.example android-app\app\google-services.json
```

Replace the example values with the `google-services.json` downloaded from your Firebase project.

Build from terminal:

```powershell
cd android-app
.\gradlew.bat assembleDebug
```

Install on a connected device or emulator:

```powershell
.\gradlew.bat installDebug
```

## Notes

The original project source is preserved, while generated artifacts, IDE settings, Gradle caches, local configuration files, compiled Python files, and private API keys are excluded. The repository is structured to be suitable for a public GitHub portfolio while keeping the project reproducible once the required local Firebase and Google configuration files are added.
