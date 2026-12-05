<div align="center">

# 📚 BookCMPApp

**A modern Kotlin Multiplatform (KMP) & Compose Multiplatform book discovery app targeting Android and iOS.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.7.0-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Android](https://img.shields.io/badge/Android-Min%20SDK%2024-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![iOS](https://img.shields.io/badge/iOS-Arm64%20%7C%20Simulator-000000?style=for-the-badge&logo=apple&logoColor=white)](https://www.apple.com/ios/)

Search books, explore rich details, and save your favorites offline — powered by the [Open Library API](https://openlibrary.org/developers/api), **Ktor**, **Koin**, **Coil 3**, and **Room**.

</div>

---

## ✨ Features

- **🔍 Book Search** — Search books in real time via the Open Library API with a custom debounced search bar and loading pulse animation.
- **📑 Tabbed Browsing** — Seamlessly switch between **Search Results** and **Favorites** tabs.
- **📖 Book Details** — View high-resolution book covers with a blurred backdrop header, average rating, page count, available languages, and full synopsis.
- **❤️ Offline Favorites** — Bookmark and persist your favorite books locally across app restarts using **Room** with **SQLite Bundled**.
- **🎨 Material 3 UI** — Clean, responsive cross-platform UI built 100% with Compose Multiplatform.
- **🧩 Shared Business Logic** — Single codebase for networking, caching, dependency injection, ViewModels, and UI across Android and iOS.

---

## 📸 Screenshots

> _Replace the placeholders below with actual app screenshots._

| Search Screen | Favorites Tab | Book Detail |
| :---: | :---: | :---: |
| ![Search Screen](https://via.placeholder.com/240x500?text=Search+Screen) | ![Favorites Tab](https://via.placeholder.com/240x500?text=Favorites+Tab) | ![Book Detail](https://via.placeholder.com/240x500?text=Book+Detail) |

---

## 🛠️ Tech Stack

| Category | Library / Tool | Version |
| :--- | :--- | :--- |
| **Language** | Kotlin Multiplatform | `2.0.21` |
| **UI Framework** | Compose Multiplatform (Material 3) | `1.7.0` |
| **Navigation** | JetBrains Compose Navigation | `2.8.0-alpha10` |
| **Networking** | Ktor Client (OkHttp on Android, Darwin on iOS) | `3.0.0` |
| **Serialization** | Kotlinx Serialization JSON | `1.7.3` |
| **Local Database** | Room Multiplatform + SQLite Bundled | `2.7.0-alpha11` / `2.5.0-alpha11` |
| **Dependency Injection** | Koin (Core, Compose, ViewModel, Android) | `4.0.0` |
| **Image Loading** | Coil 3 (Compose + Ktor3 Network) | `3.0.0-rc02` |
| **Concurrency** | Kotlinx Coroutines | `1.9.0` |
| **Annotation Processing** | KSP | `2.0.21-1.0.28` |

---

## 🏗️ Architecture

**BookCMPApp** follows **Clean Architecture** combined with **MVI / MVVM** state management in `commonMain`, with platform-specific implementations injected via Koin (`expect` / `actual`).

```mermaid
flowchart LR
    UI["Presentation Layer\n(Compose Screens & ViewModels)"] --> Domain["Domain Layer\n(Book Model & Repository Interface)"]
    Domain --> Data["Data Layer\n(DefaultBookRepository & Mappers)"]
    Data --> Remote["Remote Source\n(Ktor + Open Library API)"]
    Data --> Local["Local Source\n(Room DB + FavoriteBookDao)"]
```

---

## 📂 Project Structure

```text
BookCMPApp/
├── composeApp/
│   └── src/
│       ├── commonMain/
│       │   ├── composeResources/          # Shared drawables & string resources
│       │   └── kotlin/org/riezki/bookcmpapp/
│       │       ├── app/                   # App entry point & Navigation Routes
│       │       ├── book/
│       │       │   ├── data/              # Room DB, DTOs, Mappers, Ktor DataSource, Repository
│       │       │   ├── domain/            # Book model & BookRepository interface
│       │       │   └── presentation/      # BookList, BookDetail, ViewModels, UI components
│       │       ├── core/                  # HttpClient factory, ResultApp, DataError, Theme/Colors
│       │       └── di/                    # Koin shared modules
│       ├── androidMain/                   # Android Activity, Application, OkHttp & Room factory
│       └── iosMain/                       # MainViewController, Darwin & Room factory
├── iosApp/                                # Xcode iOS entry point (SwiftUI wrapper)
├── gradle/libs.versions.toml              # Centralized version catalog
└── build.gradle.kts
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** (Ladybug or newer) with the **Kotlin Multiplatform** plugin
- **JDK 11** or higher
- **Xcode** (latest stable, required for building/running the iOS target on macOS)

### 1. Clone the Repository

```bash
git clone https://github.com/IkkyKun10/BookCMPApp.git
cd BookCMPApp
```

### 2. Run on Android

Open the project in Android Studio and select the **`composeApp`** run configuration, or build from the terminal:

```bash
./gradlew :composeApp:assembleDebug
```

### 3. Run on iOS (macOS only)

1. Open `iosApp/iosApp.xcodeproj` in **Xcode** (or use Android Studio's iOS run configuration).
2. Select an iOS Simulator or connected device.
3. Build and run (`Cmd + R`).

---

## 🌐 API Reference

This app uses the free, public [Open Library API](https://openlibrary.org/developers/api):

- **Search Books:** `GET https://openlibrary.org/search.json?q={query}&language=eng`
- **Book Work Details:** `GET https://openlibrary.org/works/{bookWorkId}.json`
- **Cover Images:** `https://covers.openlibrary.org/b/olid/{coverEditionKey}-L.jpg`

---

## 👤 Author

**Riezky Maisyar** ([@IkkyKun10](https://github.com/IkkyKun10))

---

<div align="center">
Made with ❤️ using Kotlin Multiplatform & Compose Multiplatform
</div>