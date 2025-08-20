# WebEngage Kotlin Multiplatform Demo

A demo application showcasing WebEngage SDK integration with Kotlin Multiplatform.

## Features

- User login/logout functionality
- Profile management (email and phone number)
- Event tracking
- WebEngage SDK integration

## Setup

1. Replace `YOUR_WEBENGAGE_LICENSE_CODE` in `MainApplication.kt` with your actual WebEngage license code
2. Set `setDebugMode(false)` in production builds
3. Build and run the application

## Usage

### Login Flow
- Enter username and tap "Login"
- Once logged in, update profile with email and phone number
- Use "Update Profile" to save changes to WebEngage
- Tap "Logout" to sign out

### Event Tracking
- Enter event name in the tracking textbox
- Tap "Track" to send the event to WebEngage

## Architecture

- **Shared Module**: Contains common business logic (`LoginManager`)
- **Android App**: UI implementation using Jetpack Compose
- **WebEngage Integration**: User management and analytics tracking