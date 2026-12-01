# StudyPrio2.0
StudyPrio is a native Android app that tells a student which study task to start first and how many hours to spend on it each day.

• Problem: Students often face several deadlines at once and misjudge how urgent a task is, so work is left until the last day.

• Target user: University students managing assignments, quizzes and project deadlines.

• Usage context: Used on a phone at the start of a study session or when a new task is given, taking under a minute per task.
# StudyPrio (Study Task Priority Helper)

- **Course:** ICT602 Mobile Technology and Development, Individual Assignment (Open Theme Mobile Utility Application)
- **Theme:** Personal productivity
- **Student:** Muhammad Hazrul Hanif Bin Hanapi
- **Student number:** 2025479072
- **Group / programme code:** CS2703B2
- **Platform:** native Android, Kotlin, XML layouts, Material 3

## The problem

Students often face several deadlines at once and misjudge how urgent a task is, so work is left until the last day. StudyPrio takes four simple inputs and returns a clear priority and a daily workload.

## Features

- Four inputs using four widget types: text box (task name), number field (days until deadline), slider (estimated hours) and radio buttons (difficulty).
- Rule-based processing with three outputs: priority level, recommended hours per day and an advice message.
- Input validation with specific messages. Invalid input is never calculated or saved.
- Latest valid result saved with SharedPreferences and shown on the Saved screen.
- Android share intent that shares one line of result text. No personal data is shared.
- Material theme, custom launcher icon and layouts checked on two emulator screen sizes.
- About screen with student details, copyright and a clickable GitHub link.
<!-- Keep the next block ONLY if you implemented Step 10 -->
- Navigation drawer with Planner, Saved, Settings and About, a dark mode switch, reminder notifications and a local sign in and sign out.

## How the rules work

| Rule | Description |
| --- | --- |
| Workload | Hours per day = estimated hours x difficulty factor / days left. Factors: Easy 1.0, Medium 1.25, Hard 1.5. If days left is 0, it counts as 1. |
| Priority | By days left: 0 to 1 = Urgent, 2 to 3 = High, 4 to 7 = Medium, 8 or more = Low. If hours per day is 3 or more, the level is raised one step (maximum Urgent). |
| Risk | If hours per day is above 6, an "At risk" warning is shown with advice to reduce scope or ask for more time. |

| Input | Widget | Valid range |
| --- | --- | --- |
| Task name | Text box | 1 to 40 characters |
| Days until deadline | Number field | Whole number, 0 to 90 |
| Estimated hours | Slider | 1 to 40 hours |
| Difficulty | Radio buttons | Easy, Medium or Hard |

## Screenshots

<!-- Create a folder named screenshots in the project, copy your PNG files into it, and keep the names below (or change them). -->

| Planner | Result | Saved | About |
| --- | --- | --- | --- |
| ![Planner](screenshots/planner.png) | ![Result](screenshots/result.png) | ![Saved](screenshots/saved.png) | ![About](screenshots/about.png) |

Invalid input and two screen sizes:

| Invalid input | Small phone | Large phone or tablet |
| --- | --- | --- |
| ![Invalid](screenshots/invalid.png) | ![Small](screenshots/small_screen.png) | ![Large](screenshots/large_screen.png) |

## Setup

1. Install [Android Studio](https://developer.android.com/studio) (its bundled JDK is enough).
2. Clone the repository:
   ```
   git clone https://github.com/2025479072-art/StudyPrio2.0.git
   ```
3. In Android Studio choose **File > Open** and select the `StudyPrio2.0` folder.
4. Wait for the Gradle sync to finish.
5. Create an emulator in **Device Manager** (Android 7.0 / API 24 or higher) or connect an Android phone with USB debugging.
6. Press **Run**.

To build the APK: **Build > Generate App Bundles or APKs > Generate APKs**. The file is in `app/build/outputs/apk/debug/`.

## Project structure

```
app/src/main/java/com/example/studyprio/
    MainActivity.kt        navigation host
    MainFragment.kt        input form and result
    SavedFragment.kt       latest saved result
    AboutFragment.kt       student details and GitHub link
    PriorityCalculator.kt  the three rules (no Android code)
    InputValidator.kt      validation messages
    Prefs.kt               SharedPreferences storage
app/src/test/java/...      unit tests
app/src/main/res/          layouts, menu, navigation, strings, colors, theme
```

## Testing

Eight test cases (4 normal, 2 boundary, 2 invalid) were run. Full evidence with screenshots is in the test evidence file submitted with this project.

| No. | Type | Input | Expected | Actual | Status |
| --- | --- | --- | --- | --- | --- |
| 1 | Normal | Essay, 5 days, 10 h, Medium | Medium, 2.5 h/day | [fill in] | [Pass/Fail] |
| 2 | Normal | Quiz revision, 10 days, 6 h, Easy | Low, 0.6 h/day | [fill in] | [Pass/Fail] |
| 3 | Normal | Lab report, 3 days, 6 h, Medium | High, 2.5 h/day | [fill in] | [Pass/Fail] |
| 4 | Normal | Project, 6 days, 12 h, Hard | High, 3.0 h/day | [fill in] | [Pass/Fail] |
| 5 | Boundary | Project, 2 days, 8 h, Hard | Urgent, 6.0 h/day, no warning | [fill in] | [Pass/Fail] |
| 6 | Boundary | Assignment, 0 days, 7 h, Easy | Urgent, 7.0 h/day, "At risk" | [fill in] | [Pass/Fail] |
| 7 | Invalid | Essay, days below 0 or above 90 | Days error message, nothing saved | [fill in] | [Pass/Fail] |
| 8 | Invalid | Blank task name | "Enter a task name.", nothing saved | [fill in] | [Pass/Fail] |

Run the unit tests in Android Studio by right-clicking `PriorityCalculatorTest.kt` and choosing **Run**.

## Known limitations

- Only the latest valid result is saved, not a full history.
- Days are entered by hand (0 to 90) instead of picking a calendar date.
- Difficulty factors (1.0, 1.25, 1.5) and the priority thresholds are fixed assumptions, not scientific values.
- The app is English only.
- Tested on emulators [and on a real phone: edit this line to match what you did].
<!-- Keep these two ONLY if you implemented Step 10 -->
- Sign in is a local simulation. It stores only a display name on the phone, with no password and no server.
- Notifications appear only after a High or Urgent calculation. There are no scheduled reminders.

## Use of AI

Claude (Anthropic) was used for planning, drafting the concept, and writing guidance and code. The AI Use Declaration is submitted with this project. All code was checked and tested by the student.
<!-- Only keep the last sentence if it is true for you. -->

## Copyright

Copyright (c) 2026 Muhammad Hazrul Hanif Bin Hanapi. All rights reserved.
