# ToDoList Android App

A modern and responsive native Android application for managing a To-Do list, built with Kotlin and Jetpack Compose.

## Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
    - [Prerequisites](#prerequisites)
    - [Installation & Running](#installation--running)
- [Architecture](#architecture)
    - [Clean Architecture](#clean-architecture)
    - [MVVM Pattern](#mvvm-pattern)
- [App Screens](#app-screens)
    - [Task Management UI](#task-management-ui)

---

## Features

- **Task Management (CRUD)**: Create, read, update, and delete tasks directly from the UI.
- **Smart Search (Debounce)**: Network-optimized search functionality using a 500ms Debounce technique to reduce unnecessary API calls.
- **Dynamic Filtering**: Easily filter tasks by their completion status (All, Completed, Pending) using filter chips.
- **Real-time Sync**: Displays accurate creation (`Tạo lúc`) and modification (`Sửa lúc`) timestamps synced from the Spring Boot backend.
- **Modern UI/UX**: Fully declarative UI built with Jetpack Compose, adhering strictly to Material Design 3 guidelines.
- **Responsive Feedback**: Interactive elements including Toast notifications, Snackbars, and custom Material Dialogs.

---

## Technologies Used

- **Kotlin**: 100% Kotlin for core application logic.
- **Jetpack Compose**: Modern toolkit for building native UI declaratively.
- **Retrofit2 & OkHttp3**: Type-safe HTTP client for API communication, integrated with `HttpLoggingInterceptor` for debugging.
- **Coroutines & StateFlow**: For efficient asynchronous programming and reactive state management.
- **ViewModel**: To store and manage UI-related data in a lifecycle conscious way.

---

## Getting Started

### Prerequisites

- **Android Studio** (Latest version supporting Jetpack Compose).
- An Android Emulator or physical device running **Android 8.0 (API Level 26)** or higher.
- The **[ToDoList Backend API](https://github.com/NcP185204/todo-app-backend.git)** must be running locally (default port `8080`).

### Installation & Running

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/NcP185204/todo-app-frontend.git
    cd todo-app-android
    ```

2.  **Configure Network IP (Crucial):**
    Open `RetrofitInstance.kt` (or your network configuration file) and set the Base URL based on your testing environment:
    - If using an **Android Emulator**: `http://10.0.2.2:8080/api/`
    - If using a **Physical Device**: `http://<YOUR_COMPUTER_IPv4_ADDRESS>:8080/api/`

3.  **Build and Run:**
    Open the project in Android Studio, let Gradle sync, and press **Run (Shift + F10)**.

---

## Architecture

The application strictly follows the **Clean Architecture** principles to ensure separation of concerns, scalability, and testability.

### Clean Architecture Layers

- **Presentation Layer**: Contains the Jetpack Compose UI (Screens, Components) and ViewModels. It only knows how to display data and handle user intents.
- **Domain Layer**: The core of the app. It contains the business logic, pure Kotlin Models (Entities), and Repository Interfaces.
- **Data Layer**: Handles data retrieval. It contains Data Transfer Objects (DTOs), Retrofit API definitions, and the actual Repository Implementations.

### MVVM Pattern

The UI interacts with the Domain layer through the **Model-View-ViewModel (MVVM)** pattern, utilizing `StateFlow` to observe data changes reactively without tightly coupling the UI to the data sources.

---

## App Screens

### Task Management UI

| Screen / Component | Description |
| :--- | :--- |
| **Home Screen** | The main dashboard displaying the list of tasks. Includes the search bar, status filter chips, and a Floating Action Button (FAB) to add a new task. |
| **Task Item Card** | A reusable Compose component displaying the task title, description, completion checkbox, formatted timestamps, and Edit/Delete action buttons. |
| **Create Task Dialog** | A Material 3 modal dialog allowing users to input a title and description for a new task. Includes validation. |
| **Edit Task Dialog** | Similar to the Create Dialog, but pre-filled with the selected task's existing data for quick modifications. |

---

