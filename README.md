# AcademicWrite
An Academic Writing and Learning Support Application

## 1. Project Overview

AcademicWrite is an Android educational application designed to support university students in developing their academic writing knowledge and learning skills.

The application provides a collection of learning activities, practice exercises, progress tracking features, and an academic vocabulary lookup tool. It aims to help students improve their understanding of academic writing concepts, practise their knowledge, and monitor their learning progress.

The application is developed using Kotlin and Jetpack Compose, following a structured architecture that separates the user interface, business logic, and data management.

## 2. Core Features

### 2.1 Home

The Home screen provides the main entry point to AcademicWrite. It allows users to navigate to the learning and practice sections.

### 2.2 Learn

The Learn screen provides access to academic writing learning content. Course information and learning progress are managed using the local Room database.

### 2.3 Practice

The Practice screen provides learning exercises for users to practise their knowledge. Learning activities and results are stored locally.

### 2.4 Progress Tracking

The Progress screen allows users to review their learning activities and progress.

It retrieves information from the Room database, including activity history, activity counts, scores, and total questions.

### 2.5 Academic Vocabulary Lookup

The Vocabulary screen allows users to search for English words and explore their meanings.

It integrates the Free Dictionary API through Retrofit and displays available information such as:

- Word definitions
- Phonetic information
- Parts of speech
- Example sentences

The application also provides loading indicators and error messages to handle unsuccessful searches and network problems.

### 2.6 Settings

The Settings screen provides application preferences and learning record management.

DataStore is used to persist application settings, while the Clear Learning Records function allows users to reset their learning records and course progress.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Android Studio | Development environment |
| Jetpack Compose | User interface development |
| Material 3 | UI components and styling |
| Navigation Compose | Screen navigation |
| Room Database | Local data persistence |
| DataStore | Application settings persistence |
| ViewModel | UI-related state management |
| Kotlin Coroutines | Asynchronous operations |
| Kotlin Flow | Observing data changes |
| Retrofit | HTTP communication |
| Gson | JSON data conversion |
| Free Dictionary API | English vocabulary lookup |
| JUnit | Unit testing |
| MockK | Mocking dependencies in tests |
| Git and GitHub | Version control |

## 4. Application Architecture

AcademicWrite follows a layered architecture using the MVVM pattern and Repository pattern.

### 4.1 User Interface Layer

The UI layer is implemented using Jetpack Compose and Material 3.

It contains the application's screens and navigation components, including Home, Learn, Practice, Progress, Vocabulary, and Settings.

### 4.2 ViewModel Layer

ViewModels manage UI-related data and application state.

The application includes:

- CourseViewModel
- ActivityViewModel
- SettingsViewModel
- DictionaryViewModel

### 4.3 Repository Layer

The Repository layer separates data access from ViewModel logic.

It includes:

- CourseRepository
- ActivityRepository
- SettingsRepository
- DictionaryRepository

### 4.4 Data Layer

The data layer manages local and remote data sources.

Local data:
- Room Database
- CourseEntity
- ActivityEntity
- CourseDao
- ActivityDao
- DataStore

Remote data:
- Retrofit
- DictionaryApiService
- Free Dictionary API

### 4.5 Dependency Management

The application uses manual dependency injection through MainActivity and ViewModelFactory.

Repositories are created in MainActivity and passed to the corresponding ViewModels through ViewModelFactory.

## 5. Database Design

AcademicWrite uses Room Database for local data persistence.

The database currently contains two main entities:

| Entity | Description |
|---|---|
| CourseEntity | Stores course information and learning progress |
| ActivityEntity | Stores completed learning activities and results |

The DAO interfaces provide database operations such as inserting, retrieving, updating, deleting, and aggregating learning data.

DataStore is used separately to persist application settings.

## 6. External API Integration

AcademicWrite integrates the Free Dictionary API to provide English vocabulary lookup.

API endpoint:
https://api.dictionaryapi.dev/api/v2/entries/en/{word}`

The API integration uses Retrofit and Gson.

The DictionaryRepository handles API responses, while DictionaryViewModel manages search requests and UI states.

No API key is required for this dictionary service.

## 7. Unit Testing

Unit testing is implemented using JUnit, MockK, and Kotlin Coroutines Test.

The current Dictionary module includes two test classes:

DictionaryViewModelTest
- Successful vocabulary search
- Empty input validation
- API request failure handling

DictionaryRepositoryTest
- Successful API response
- Failed API response
- Null response body handling

A total of six unit tests have been implemented and successfully executed.

## 8. Project Structure

```text
AcademicWrite/
│
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/com/example/academicwrite/
│       │   │   ├── data/
│       │   │   │   ├── local/
│       │   │   │   ├── preferences/
│       │   │   │   ├── remote/
│       │   │   │   └── repository/
│       │   │   ├── navigation/
│       │   │   ├── ui/
│       │   │   │   └── screens/
│       │   │   ├── viewmodel/
│       │   │   └── MainActivity.kt
│       │   │
│       │   └── AndroidManifest.xml
│       │
│       └── test/
│           └── java/com/example/academicwrite/
│               ├── viewmodel/
│               │   └── DictionaryViewModelTest.kt
│               └── data/repository/
│                   └── DictionaryRepositoryTest.kt
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md

```
## 9How to Run the Application

1. Clone or download the AcademicWrite repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronise the project dependencies.
4. Start an Android Emulator or connect a compatible Android device.
5. Select the application configuration.
6. Click Run to build and launch AcademicWrite.

An active internet connection is required for the Academic Vocabulary Lookup feature.

10. Running Unit Tests

To execute the local unit tests, open the Android Studio Terminal and run:

```bash
./gradlew testDebugUnitTest
```

On Windows, use:

```bash
.\gradlew testDebugUnitTest
```
11.Version Control

Git and GitHub are used to manage the application's source code and development progress.

GitHub Repository:

https://github.com/Yingxing-star/AcademicWrite

