# Code vs Goal Quiz App

Code vs Goal is an Android quiz application built with Kotlin and Jetpack Compose. The app lets users choose between Android development and football quiz categories, answer 10 randomized multiple-choice questions, review their score, and revisit previous quiz attempts through a Room database history screen.

The project package name is `com.dma.studentapplication`.

## Features

- Welcome screen with a Code vs Goal theme.
- Main category selection for Android and Football quizzes.
- Eight quiz topics:
  - Activity & Intent
  - Jetpack Compose
  - Kotlin
  - ViewModel & Room
  - Premier League
  - Champions League
  - World Cup
  - Haha League
- Questions are loaded from JSON files in `app/src/main/assets`.
- Each quiz uses 10 shuffled questions from the selected topic.
- Progress bar, question counter, answer selection, and quiz timer.
- Result screen showing score, completion time, grade label, and a question-by-question answer review.
- Correct and incorrect answers are color coded.
- Quiz attempts are saved locally with Room.
- History screen lists previous attempts by topic, date, and score.
- History can be filtered by topic.
- History detail screen shows the submitted answers and correct answers.
- Perfect-score trophy overlay for football topics with trophy artwork.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Android Architecture Components
- ViewModel
- Kotlin Coroutines and Flow
- Room Database
- Kotlin Serialization
- Gradle Kotlin DSL
- KSP for Room annotation processing

## Project Requirements

- Android Studio with Kotlin and Compose support
- JDK 21
- Android SDK 35
- Gradle wrapper included in the project

Current Android configuration:

- `compileSdk`: 35
- `targetSdk`: 35
- `minSdk`: 26
- Gradle: 9.2.1
- Android Gradle Plugin: 8.8.1
- Kotlin: 2.0.21

## Getting Started

1. Open the project in Android Studio.
2. Let Android Studio sync the Gradle files.
3. Select an emulator or connected Android device.
4. Run the `app` configuration.

You can also build the debug APK from the command line:

```powershell
.\gradlew.bat assembleDebug
```

Run local unit tests:

```powershell
.\gradlew.bat testDebugUnitTest
```

Run instrumented Android tests with a device or emulator connected:

```powershell
.\gradlew.bat connectedDebugAndroidTest
```

## Project Structure

```text
app/src/main/java/com/dma/studentapplication
|-- MainActivity.kt                 App entry point and screen routing
|-- QuizResult.kt                   In-memory quiz result model
|-- database/                       Room database, DAO, and converters
|-- model/                          Question, quiz history, and answer models
|-- repository/                     QuizRepository data access wrapper
|-- ui/                             Compose screens
|-- ui/theme/                       App colors, typography, and Material theme
|-- viewmodel/                      Quiz and history ViewModels

app/src/main/assets
|-- activity_&_intent.json
|-- jetpack_compose.json
|-- kotlin.json
|-- viewmodel_&_room.json
|-- pl.json
|-- ucl.json
|-- worldcup.json
|-- sarcastic.json
```

## Question Data Format

Each topic is stored as a JSON file in `app/src/main/assets`. Files are decoded into `QuestionList` and `Question` models using Kotlin Serialization.

Example:

```json
{
  "questions": [
    {
      "questionText": "Who developed the Kotlin programming language?",
      "options": ["Google", "JetBrains", "Oracle", "Microsoft"],
      "correctAnswerIndex": 1
    }
  ]
}
```

To add a new topic:

1. Add a new JSON file to `app/src/main/assets`.
2. Follow the same `questions`, `questionText`, `options`, and `correctAnswerIndex` format.
3. Add the topic entry in `TopicSelectionScreen.kt`.
4. Update topic display-name mapping where needed for history labels.

## Data Persistence

Quiz history is stored locally using Room:

- Database name: `quiz_database`
- Table name: `quiz_results`
- Stored fields include topic, timestamp, score, total question count, and serialized answer details.

The history list is exposed with Flow so the UI can update automatically when a new quiz result is saved.

## Main Screens

- `WelcomeScreen`: starting screen and app branding.
- `MainCategoryScreen`: Android vs Football category choice.
- `TopicSelectionScreen`: topic list and history entry point.
- `QuestionScreen`: timed quiz flow.
- `FinishScreen`: score summary and answer review.
- `HistoryScreen`: saved attempts with topic filter.
- `HistoryDetailScreen`: detailed review of a saved attempt.

## Notes

- The app currently uses simple in-memory screen routing inside `MainActivity`.
- Quiz attempts are saved automatically after a quiz is completed.
- Existing tests are the default sample unit and instrumented tests.
