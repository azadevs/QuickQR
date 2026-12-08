# QuickQR

![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=android&logoColor=white)
![CameraX](https://img.shields.io/badge/CameraX-Real--time-0A84FF?logo=camera&logoColor=white)
![MVVM](https://img.shields.io/badge/Architecture-MVVM-FF6F00?logo=dependabot&logoColor=white)
![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)

A modern, lightweight QR code scanner and generator built with **Jetpack Compose** and **CameraX**.

QuickQR focuses on performance, clean architecture, and smooth real-time camera processing while maintaining a minimal and intuitive user experience.

---

## ✨ Features

- Real-time QR code scanning (CameraX + ImageAnalysis)
- Torch (flashlight) support
- QR code generation
- Scan result preview card
- Optional vibration & sound feedback
- Auto-open links
- Scan history management
- Material 3 UI
- Dark / Light theme support

---

## 🛠 Tech Stack

- Kotlin
- Jetpack Compose
- CameraX
- Koin (Dependency Injection)
- StateFlow
- MVVM Architecture
- Material 3

---

## 🏗 Architecture

The project follows a modular MVVM-based architecture:

- UI → ViewModel → StateFlow
- Feature-based package structure
- Lifecycle-aware CameraX binding
- Reactive state management

Clear separation between:
- UI layer
- Domain logic
- Data layer

---

## ⚡ Performance Considerations

- `ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST` for efficient frame processing
- Proper camera lifecycle binding & unbinding
- Torch handled via `CameraControl`
- Minimal unnecessary recompositions in Compose

---

## 🎯 Purpose

This project is part of my Android portfolio and demonstrates:

- Advanced Jetpack Compose usage
- CameraX integration
- Real-time frame analysis
- Clean architecture principles
- Production-ready project structure

---

## 🚀 Getting Started

Clone the repository:

```bash
git clone https://github.com/azadevs/QuickQR.git
```

---

## 📲 Availability

The app will be available on Google Play soon.


