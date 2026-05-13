# Shilpa-Kala Showcase App

A premium Android mobile application built with Jetpack Compose that showcases heritage sculptures and art. The app provides users with a beautiful, responsive, and dynamic interface to explore historical artworks.

## 📱 Features

* **Gallery View**: Browse through a curated collection of heritage sculptures.
* **Detailed View**: View high-resolution images and read detailed historical context about each piece.
* **Interactive Timeline**: Explore artworks chronologically.
* **Heritage Stories**: Dive deeper into the cultural and historical significance of the art.
* **Modern UI**: Smooth animations and a dynamic design system using Material Design 3.

## 🛠️ Tech Stack

* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
* **Architecture:** MVVM (Model-View-ViewModel)
* **Design System:** Material 3
* **Image Loading:** [Glide Compose](https://github.com/bumptech/glide)
* **Navigation:** Jetpack Navigation Compose

## 🏗️ Architecture

This project follows the **MVVM (Model-View-ViewModel)** architectural pattern:

* **Model:** Data classes (`Sculpture`) and mock data sources (`MockData.kt`).
* **ViewModel:** Manages UI state and handles business logic (`GalleryViewModel`).
* **View:** Declarative UI built with Jetpack Compose (`GalleryScreen`, `DetailScreen`, etc.).

## 🚀 Getting Started

### Prerequisites

* Android Studio (Latest version recommended, e.g., Iguana or Jellyfish)
* Java JDK 17 (or newer)
* Android SDK API 34

### Installation & Running

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   ```
2. **Open the project** in Android Studio.
3. Allow Gradle to sync and download all dependencies.
4. **Run the app** on an emulator or a physical device running Android 7.0 (API 24) or higher.

## 📸 Screenshots

| Gallery | Detail View | Timeline |
| :---: | :---: | :---: |
| *(Add Screenshot)* | *(Add Screenshot)* | *(Add Screenshot)* |

## 📄 License

This project is licensed under the MIT License.
