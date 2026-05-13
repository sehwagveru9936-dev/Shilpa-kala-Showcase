# Shilpa-Kala Android Application - Project Report

## 1. Project Overview
**Project Name:** Shilpa-Kala Showcase App
**Package Name:** `com.mindmatrix.shilpakala`
**Platform:** Android
**Architecture:** MVVM (Model-View-ViewModel)
**UI Framework:** Jetpack Compose

The Shilpa-Kala application is a premium Android mobile application designed to showcase heritage sculptures and art. It utilizes modern Android development practices, emphasizing a clean architecture, reactive UI, and robust state management.

## 2. Technical Stack
- **Language:** Kotlin
- **Minimum SDK:** API 24 (Android 7.0)
- **Target/Compile SDK:** API 34 (Android 14)
- **UI Toolkit:** Jetpack Compose
- **Design System:** Material Design 3 (Material3)
- **Image Loading:** Glide Compose (`com.github.bumptech.glide:compose:1.0.0-beta01`)
- **Navigation:** Jetpack Navigation Compose (`androidx.navigation:navigation-compose:2.7.5`)

## 3. Application Architecture
The project strictly follows the **MVVM (Model-View-ViewModel)** architectural pattern to separate concerns, improve testability, and ensure UI logic is decoupled from data processing.

### 3.1 Model Layer
Located in the `com.mindmatrix.shilpakala.model` package.
- `Sculpture.kt`: The primary data class representing the entities (sculptures/artworks) displayed in the application.
- `MockData.kt`: Provides the static/mock data source for the application to populate the UI.

### 3.2 ViewModel Layer
Located in the `com.mindmatrix.shilpakala.viewmodel` package.
- `GalleryViewModel.kt`: Manages the state for the gallery and other screens. It exposes data streams that the UI observes, handling any business logic or data transformations.

### 3.3 View (UI) Layer
Located in the `com.mindmatrix.shilpakala.ui` package. The UI is built entirely using Jetpack Compose, featuring a single-activity architecture (`MainActivity.kt`).

#### Core Screens (`ui.screens`)
1. **GalleryScreen**: The main landing page displaying a grid or list of sculptures.
2. **DetailScreen**: Provides an in-depth view of a selected sculpture, showing high-resolution images and detailed historical context.
3. **TimelineScreen**: Presents artworks or historical events in a chronological timeline format.
4. **HeritageScreen**: Dedicated screen focusing on heritage stories and broader cultural context.

#### Navigation (`ui.navigation`)
- `AppNavigation.kt`: Defines the NavHost and the routing logic between different screens, passing arguments (like sculpture IDs) where necessary.

#### Theming (`ui.theme`)
- Customized Material 3 theming (`ShilpaKalaTheme`) defining colors, typography, and shapes to provide a premium look and feel.

## 4. Key Features
- **Modern Declarative UI**: Smooth animations and responsive layouts using Compose.
- **Dynamic Image Loading**: Efficient asynchronous image fetching and caching using Glide.
- **State Management**: Reactive data flow using Kotlin State/ViewModel.
- **Seamless Navigation**: Type-safe routing using Compose Navigation.

## 5. Build Configuration
The project is configured using Gradle (Kotlin DSL). 
- **Plugins**: `com.android.application`, `org.jetbrains.kotlin.android`
- **Compose Compiler Extension**: `1.5.1`
- **JVM Target**: `1.8`

## 6. Conclusion
The Shilpa-Kala Showcase App represents a robust, maintainable, and scalable Android project. By leveraging Jetpack Compose and MVVM, the application is well-positioned for future feature additions such as network data fetching (e.g., via Retrofit), local database caching (e.g., Room), and more complex animations.
