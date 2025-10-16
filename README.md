# CustomStopWatchApp
A modern and elegant stopwatch built using **Kotlin**, **MVVM**, and **Material Design 3**, featuring lap tracking, state persistence, and smooth animations.

## Features
 Start / Stop / Lap / Reset functionality  
 Lap history shown in RecyclerView  
 Automatically restores state after rotation or app restart  
 Clean architecture with Use Cases & Repository pattern  
 Fully designed with Material 3 components

## Tech Stack
| Layer | Technologies |
|-------|---------------|
| **Language** | Kotlin |
| **Architecture** | MVVM + Clean Architecture |
| **UI Components** | Material Design 3, RecyclerView, CardView |
| **Async** | Kotlin Coroutines |
| **Persistence** | SharedPreferences |
| **Min SDK** | 24 |
| **Target SDK** | 34 |

Project Structure
app/
├── data/               # Local data source & persistence
├── domain/             # UseCases & Repository interfaces
├── presentation/       # ViewModels, UI, Adapters
├── res/                # Layouts, Drawables, Colors, Fonts
└── MainActivity.kt     # Entry point