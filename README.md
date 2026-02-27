# MindFlow (Android)

MindFlow is a mental health app built with **Kotlin + Jetpack Compose**, following **MVVM + Clean Architecture**.

## Setup (important)

- **Firebase**:
  - Create a Firebase project, add an Android app with package name **`com.mindflow`**
  - Enable **Authentication → Email/Password**
  - Enable **Firestore Database**
  - Download `google-services.json` and place it here:
    - `app/google-services.json`

- **Gradle wrapper (optional but recommended)**:
  - This repo was scaffolded without a committed Gradle wrapper.
  - When you open in Android Studio, it can generate it; alternatively install Gradle and run:

```bash
gradle wrapper
```

## Permissions

`AndroidManifest.xml` includes:
- `INTERNET`
- `CALL_PHONE`
- `POST_NOTIFICATIONS`

