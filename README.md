# My Task App (Todo SQLite)

A simple and efficient Android application to manage your daily tasks. This app uses an SQLite database for persistent storage and supports multi-language (English and Hindi) features.

## 🚀 Features

- **CRUD Operations**: Add, View, Update, and Delete tasks easily.
- **SQLite Database**: All your tasks are saved locally on your device.
- **Multi-language Support**: Switch between **English** and **Hindi** seamlessly via the app settings.
- **Language Persistence**: The app remembers your language choice even after closing it.
- **Date Picker**: Use a graphical calendar to select start and end dates for your tasks.
- **Modern UI**: Clean design with a custom Toolbar, Status Bar, and Material Design components.
- **Splash Screen**: Beautifully animated entry into the app.
- **Loading Indicators**: Smooth transitions and loading states for a better user experience.

## 🛠️ Built With

- **Java**: Primary programming language.
- **SQLite**: Local database for data storage.
- **Material Components**: For high-quality UI design.
- **SharedPreferences**: To store user preferences like language choice.
- **AppCompatDelegate**: To handle on-the-fly language switching.

## 📁 Project Structure

- `MainActivity.java`: The main hub for managing tasks.
- `Dbhelper.java`: Handles all database-related operations (Insert, Update, Delete, Query).
- `LanguageManager.java`: Manages language switching and persistence.
- `DatePickerManager.java`: Provides a clean interface for selecting dates.
- `TodoAdapter.java`: Manages the display of tasks in a RecyclerView.
- `TodoApplication.java`: Sets the app's language configuration on startup.

## ⚙️ Installation

1. Clone the repository.
2. Open the project in **Android Studio**.
3. Sync Gradle and run the app on an emulator or a physical device.

## 📝 Usage

1. **Add Task**: Enter the task name, select start and end dates using the calendar, and click "Add Task".
2. **Edit Task**: Click the edit icon on any task to update its details.
3. **Delete Task**: Long-press on any task to delete it.
4. **Change Language**: Click the language icon in the toolbar to switch between English and Hindi.

---
Developed by **Aarpan Dey** © 2026
