# eclipse-list-app

A sample Android project written in **Kotlin**, showcasing a clean architecture-based implementation of an app that connects to the **Eclipse List API** to display a list of eclipses.

## Tech Stack

-   **Language**: [Kotlin](https://kotlinlang.org/)
-   **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
-   **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
-   **Asynchronous Programming**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
-   **Networking**: [Retrofit](https://square.github.io/retrofit/)
-   **Testing**:
    -   [JUnit 5](https://junit.org/junit5/) - Unit testing.
    -   [Mockk](https://mockk.io/) - For mocking in Kotlin tests.
    -   [Turbine](https://github.com/cashapp/turbine) - For testing `Flow` APIs.

## Project Structure (Clean Architecture)

The project is structured into distinct layers, adhering to the principles of **Clean Architecture** for optimal separation of concerns and maintainability. Each feature or core functionality is encapsulated within its own module, which is further divided into the following packages for enhanced clarity and organization:

````
├── module/                     # Modules containing features
│   ├── data/                   # Data Layer
│   	├── api/                # Retrofit interfaces to endpoints
│   	├── repository/         # Repository implementations
│   	└── response/           # Objects related to API responses
│   ├── di/                     # Dependency Injection (Hilt Modules)
│   ├── domain/                 # Business logic
│   	├── mapper/             # Mappers between data and domain layers
│   	├── model/              # Business models/entities
│   	├── repository/         # Repository interfaces for data access
│   	└── usecase/            # Application-specific use cases (business cases)
│   ├── ui/           			# ViewModels, Screens, States, etc.
│   └── util/             		# Helper functions and extensions
````

## Future Improvements

1.  **Offline Mode**: Cache eclipse data locally to support offline functionality.
2.  **Error Tracking**: Integrate error tracking tools such as Firebase Crashlytics.
3.  **Pagination Support**: Add support for paginated lists in the main screen.
4.  **Filter/Search**: Allow filtering eclipses by type or region.

## License

This is a sample project and is licensed under the **MIT License**. Feel free to use it as a reference for your own projects.