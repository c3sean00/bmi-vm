# BMI Calculator

This is a simple Android application that calculates Body Mass Index (BMI) and provides health classification based on the result. The app is built using Jetpack Compose, Kotlin, and follows the MVVM architecture pattern.

## 📱 Description

BMI Calculator allows users to enter their height and weight to calculate their Body Mass Index. The app then categorizes the BMI result into health classifications ranging from Severe Thinness to Obese Class III, helping users understand their health status.

## ✨ Features

- **Height Input:** Text field for entering height in centimeters.
- **Weight Input:** Text field for entering weight in kilograms.
- **BMI Calculation:** Automatically calculates BMI using the standard formula: `weight / (height in meters)²`
- **Health Classification:** Provides detailed categorization:
  - Severe Thinness (BMI < 16)
  - Moderate Thinness (BMI < 17)
  - Mild Thinness (BMI < 18.5)
  - Normal (BMI < 25)
  - Overweight (BMI < 30)
  - Obese Class I (BMI < 35)
  - Obese Class II (BMI < 40)
  - Obese Class III (BMI ≥ 40)
- **Clean UI:** Simple and intuitive interface with centered layout.
- **Real-time Results:** Displays BMI value with two decimal precision and health category.

## 🏗️ Architecture

This app follows **MVVM (Model-View-ViewModel)** architecture pattern:

- **View:** Composable functions in `MainActivity.kt`
- **ViewModel:** `BmiViewModel.kt` handles state management and business logic
- **State Management:** Uses `mutableStateOf` with `ViewModel` for proper state handling

## 🛠️ Built With

- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI toolkit for building native user interfaces
- **Material 3** - Google's latest design system with dynamic color support
- **ViewModel** - Architecture component for managing UI-related data
- **Android Studio** - Official development environment for Android applications

## 🚀 Installation

1. Clone this repository:
   ```sh
   git clone https://github.com/c3sean00/bmi-vm.git
Open the project in Android Studio.

Build and run the application on an emulator or physical device.

📋 Requirements
Android Studio (latest version recommended)
Minimum SDK: API level specified in build.gradle
Kotlin support enabled
💻 Code Structure
app/src/main/java/com/example/bmi_vm/
├── MainActivity.kt          # Main activity with UI composables
├── BmiViewModel.kt          # ViewModel for state and logic
└── ui/theme/
    ├── Color.kt            # Color definitions
    ├── Theme.kt            # App theming
    └── Type.kt             # Typography settings
🎨 Theming
The app uses Material 3 design with:

Dynamic color support (Android 12+)
Light and dark theme support 
Purple, pink, and grey color palette
📱 Usage
Enter your height in centimeters (e.g., 175)
Enter your weight in kilograms (e.g., 70)
Tap "Calculate BMI" button
View your BMI value and health classification

📄 License
This project is available for educational purposes.

👤 Author
c3sean00

🙏 Acknowledgments
Built with Android Jetpack Compose
Follows Android development best practices
Uses MVVM architecture pattern for clean code structure
