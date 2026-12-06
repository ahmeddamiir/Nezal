# Project Idea: Nezal (نزال)

**Student:** Ahmed Abdelrahman Mohamed Hassan
**Course:** Mobile Application Development (Kotlin / Android)

## 1. Summary

**Nezal** (Arabic: *نزال*, "Bout") is an Android app for fighters and athletes. It combines two of my previous projects:

- **Combat Hub**: my REST API (Node.js + Express + MongoDB Atlas) with combat-sports conditioning exercises and sports.
- **Clinched**: my Qt desktop tracker for daily nutrition and training, with a profile, a daily calorie target and a dashboard.

With Nezal, the user can browse and manage the exercises from the Combat Hub API, log meals and workouts on the device, set up a profile with a photo, and see a daily dashboard that compares calories against a personal target.

## 2. Technologies

- Kotlin, Jetpack Compose (Material 3)
- ViewModel + StateFlow, Repository pattern
- Navigation Compose (with arguments)
- Retrofit + Gson + OkHttp (REST API communication)
- Room (local persistent storage)
- Camera (profile photo) with runtime permission

## 3. Data Sources

| Data | Where it lives |
|---|---|
| Exercises and sports | Combat Hub REST API (MongoDB Atlas) |
| User profile (name, weight, height, age, sex, activity, goal, photo) | Room (device) |
| Meals log (food, grams, calories, date) | Room (device) |
| Workouts log (exercise, minutes, date) | Room (device) |

## 4. Requirements Coverage

| # | Requirement | How the app satisfies it |
|---|---|---|
| 1 | Network communication with a REST API | Retrofit calls to the Combat Hub API (`GET/POST/PUT/DELETE /exercises`, `GET /sports`) |
| 2 | At least two screens + Navigation with arguments | Dashboard, Exercises, Exercise Details, Add/Edit Exercise, Diet, Profile. `exerciseId` is passed as a navigation argument |
| 3 | Persistent storage on the device | Room stores the profile, meals and workouts |
| 4 | CRUD operations | Exercises: create / read / update / delete through the REST API. Meals and workouts: create / read / delete in Room. Profile: create / update in Room |
| 5 | Search sent to the database | Search box calls `GET /exercises/search?query=...` (MongoDB text index) |
| 6 | Scrollable lists | `LazyColumn` for exercises, meals and workouts |
| 7 | Resources | Texts in `strings.xml` (English + Arabic), images and icons in `res/drawable`, theme colors |
| 8 | Additional functionality with permissions | **Camera:** runtime `CAMERA` permission to take the profile photo |

## 5. Screens

1. **Dashboard**: daily calorie target, consumed, remaining, and today's training minutes.
2. **Exercises**: scrollable list from the API, search bar, "New exercise" button.
3. **Exercise Details**: exercise data and its related sport, Edit, Delete, and "Log workout".
4. **Add/Edit Exercise**: form with a sport dropdown.
5. **Diet**: choose a food and grams, live calories, "Add meal", and today's meals list.
6. **Profile**: body details, goal, calorie target, and a photo taken with the camera.

## 6. Architecture

```text
Compose UI -> ViewModel -> Repository -> Retrofit -> Combat Hub API -> MongoDB Atlas -> Room DAO -> SQLite (profile, meals, workouts)
```

## 7. Calorie Target (from the Clinched project)

- BMR (Mifflin-St Jeor): `10 x weight(kg) + 6.25 x height(cm) - 5 x age + s` (`s = +5` male, `-161` female)
- TDEE = BMR x activity factor
- Target: Bulk = TDEE + 400, Cut = TDEE - 500, Maintain = TDEE

## 8. Development Plan (incremental)

| Version | Goal |
|---|---|
| v0.1 | Project setup, Retrofit, display the exercise list |
| v0.2 | Search |
| v0.3 | Navigation + Exercise Details |
| v0.4 | Create exercise |
| v0.5 | Update + Delete exercise |
| v0.6 | Room: Profile + calorie target |
| v0.7 | Camera permission + profile photo |
| v0.8 | Diet tracker (Room) |
| v0.9 | Workout log (Room) from Exercise Details |
| v1.0 | Dashboard, resources (English/Arabic), final testing |

## 9. Future Work (after the course)

Authentication, history charts, editable food list, offline cache of exercises, and syncing the logs with the backend.
