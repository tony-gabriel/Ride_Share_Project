# Ride Share Project

Welcome to the Ride Share App! This repository contains the source code for a comprehensive ride-sharing application designed to connect drivers and riders efficiently and securely. The project aims to provide a robust platform with a clean codebase, modular architecture, and a focus on user experience.

## Features

- **User Registration & Authentication:** Secure sign-up and login for both drivers and riders.
- **Ride Booking:** Request, accept, and track rides in real time.
- **Map Integration:** Interactive maps for route visualization and navigation.
- **Payment Processing:** Seamless integration for in-app payments.
- **Rating & Feedback:** Rate rides and provide feedback to improve service quality.
- **Notifications:** Real-time updates through push notifications.

## Technology Stack

- **Primary Language:** Kotlin
- **Frameworks/Libraries:**
  - [Jetpack Compose](https://developer.android.com/jetpack/compose) for UI
  - [Material 3](https://m3.material.io/) design components
  - MVVM (Model-View-ViewModel) architecture
- **Other Tools:**
  - Google Maps SDK
- **Code Quality:** Follows Clean Code principles for maintainability and scalability.

## Getting Started

To set up the Ride Share Project locally, follow these steps:

### Prerequisites

- [Git](https://git-scm.com/)
- [Android Studio](https://developer.android.com/studio)
- Required Android SDKs and tools

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/tony-gabriel/Ride_Share_Project.git
   cd Ride_Share_Project
   ```

2. **API Key Setup:**

   > **Important:**  
   > You must add your API key to a `local.properties` file in the root directory before running the project.  
   > Example:
   > ```
   > API_KEY=your_api_key_here
   > ```
   >  
   > Replace `your_api_key_here` with the API key you received for map services, authentication, or other integrations.

3. **Install dependencies:**
   - Open the project in Android Studio. Required dependencies will sync automatically via Gradle.

4. **Build and run the project:**
   - Connect your Android device or start an emulator.
   - Click **Run** in Android Studio or use:
     ```bash
     ./gradlew assembleDebug
     ```

## Contributing

Contributions are welcome! Please open issues or submit pull requests for any improvements or bug fixes.

## License

This project is licensed under the [MIT License](LICENSE).

---

*Please ensure you do not commit your API key or sensitive information to version control.*
