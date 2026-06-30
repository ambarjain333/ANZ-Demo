# ANZ Demo Android Application

This is a small Android application demonstrating Clean Architecture and modern Android development practices, all within a single module setup.

## Technologies Used
- **Kotlin**: Primary programming language.
- **Jetpack Compose**: For building declarative UI.
- **Clean Architecture**: Separation of concerns into Domain, Data, and Feature layers (within packages).
- **KOIN**: Lightweight dependency injection framework.
- **Retrofit & GSON**: For network requests and JSON parsing.
- **Kotlin Coroutines & Flows**: For asynchronous programming and reactive data streams.
- **Navigation Compose**: For screen navigation.
- **JUnit & MockK**: For unit testing business logic.
- **Coil**: For image loading.

## Project Structure
All source code is located in the `app` module, organized by layer:
- `com.anz.anzdemo.domain`: Contains Domain models, Repository interfaces, and Use Cases.
- `com.anz.anzdemo.data`: Contains Repository implementations, DTOs, and Network services.
- `com.anz.anzdemo.feature.users`: Contains UI logic, ViewModels, and Compose screens.
- `com.anz.anzdemo.di`: (Implicit via layer modules) Dependency injection setup.

## Architecture
The project follows **Clean Architecture** principles within the package structure:
1. **Domain Layer**: Independent of any other layers. Contains the business logic.
2. **Data Layer**: Depends on the Domain layer. Implements repository interfaces.
3. **UI Layer**: Depends on the Domain layer to use cases. Uses ViewModels to manage state.

## Assumptions & Improvements
- **Assumptions**: 
    - The API endpoint `https://fake-json-api.mock.beeceptor.com/users` is available and returns a JSON array of users.
    - Since no Detail API was provided, the app passes the User object via Navigation as a JSON string
- **Improvements**:
    - Add offline caching using Room.
    - Use of pagination for large datasets in the user list.
    - Improve error handling with a Resource wrapper (Loading/Success/Error).
    - Add UI tests using Compose Test library.
    - Implement a more robust Theme system with Dark Mode support.

## Screenshots
- ![User List](assets/ss_user_list.png)
- ![User Detail](assets/ss_user_detail.png)
- ![App Video](assets/screen_rec.webm)

## How to Run
1. Sync the project with Gradle.
2. Run the `app` module on an emulator or physical device.
