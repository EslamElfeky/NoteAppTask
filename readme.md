# Note App (Android)

A simple, modern note-taking Android application built with Jetpack Compose and following the MVVM pattern for clean architecture and predictable state management.

## Features

- View, edit, and delete personal notes.
- Add labels/tags to notes for easier organization.
- Search notes by title, content, or label.
- Beautiful Dark / Light theme support with a polished icon button UI.
- MVVM pattern used for better state management and testability.

## External Libraries & Technologies

- **Jetpack Compose** — Declarative UI toolkit for a modern and flexible UI.
- **Room** — Local persistence with entities and DAOs.
- **Jetpack Navigation** — Type-safe in-app navigation.

## Architecture

This app follows the **MVVM (Model–View–ViewModel)** architecture:

- **Model** — Room entities, data sources, and repository layer.
- **ViewModel** — Exposes UI state and business logic to the UI using `StateFlow` / `LiveData`.
- **View** — Composables (Jetpack Compose) observing ViewModel state and rendering UI.

## Getting Started

1. Clone the repository to your local machine.
2. Open the project in Android Studio.
3. Build and run on an Android device or emulator.

## Notes

- The UI is implemented using Jetpack Compose to provide responsive layouts and easy theming.
- Room is used to store notes locally (entities and DAOs).
- Navigation component manages navigation between screens in a type-safe way.

---

If you want, I can add sections for `Installation`, `Screenshots`, `Contributing`, or a sample `LICENSE` — tell me which you'd like next.

