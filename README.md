# GameIO App

This is a simple Android app for browsing video games, using the [RAWG Video Games Database API](https://rawg.io/apidocs). It's built using modern Android tools, with a focus on working offline and having a smooth, responsive UI.

## Build Instructions

1.  **Clone Repository**
    ```bash
    git clone https://github.com/mohamedshemees/GameIo
    ```

2.  **Create API Credentials File**
    In the project's root directory, create a file named `secrets.properties`.

3.  **Add API Key**
    Add your RAWG API key and the base URL to the `secrets.properties` file:
    ```properties
    RAWG_API_KEY="YOUR_RAWG_API_KEY"
    BASE_URL="https://api.rawg.io/api/"
    ```

4.  **Build in Android Studio**
    Open the project in Android Studio, allow Gradle to sync, and then build and run the application.

## Demo Videos



https://github.com/user-attachments/assets/70707156-74ea-49b5-822f-6438aa7717e2



https://github.com/user-attachments/assets/3fedcfe9-90f2-465e-929a-11de3420086e




## Tech Stack

*   **UI**: The UI is built entirely with **Jetpack Compose**, using **Material 3** for styling.
*   **Language & Concurrency**: The application is written in 100% **Kotlin**, utilizing **Coroutines and Flows** for asynchronous operations.
*   **Dependency Injection**: **Koin** is used for managing dependencies throughout the application.
*   **Networking**: **Ktor** serves as the HTTP client for communicating with the RAWG API.
*   **Offline Storage**: **Room** provides a local database for offline caching, enabling an offline-first experience.
*   **Image Loading**: **Coil** is used for loading and caching images efficiently.
*   **Navigation**: **Navigation Compose** is used to handle all in-app navigation.

## Architecture

The project is architected using the **MVI (Model-View-Intent)** pattern.

*   **Model**: Represents the state of the UI, encapsulated in a single, immutable state object within the ViewModel.
*   **View**: Composable functions that observe the state and render the UI. The View is responsible for translating user interactions into Intents.
*   **Intent**: Represents a user's intention to perform an action, which is then processed by the ViewModel.

**Rationale**: MVI was chosen for its unidirectional data flow and emphasis on a single source of truth. This pattern creates a predictable state management system that is easier to debug and maintain. It aligns well with the reactive programming model of Jetpack Compose and Kotlin Flow, resulting in a more stable and scalable application.

## Assumptions & Shortcuts

To meet project deadlines, some pragmatic decisions and trade-offs were made:

*   **API Key Storage**: The API key is stored in a `secrets.properties` file. While this keeps the key out of version control, a production environment would require a more secure solution, such as using the Android Keystore system or fetching the key from a secure backend.
*   **Error Handling**: The current error handling is designed to prioritize content availability. If a network call fails, the app serves cached data without displaying a specific network error message. A more comprehensive implementation could provide granular error feedback to the user (e.g., "No Internet Connection").
*   **Local Search**: The genre filter operates on the currently cached data. It does not trigger a new network request, which is a trade-off for performance over showing the absolute latest data when filtering.
*   **Coupled Data Loading**: The initial loading of game genres and games is coupled. A more resilient implementation would decouple these requests, allowing the game list to be displayed even if the genre data fails to load.

## Project Features Checklist

- [x] Games list screen displays name, image, and rating for each game.
- [x] Pagination loads additional results on scroll.
- [x] Local search filters loaded results without additional API calls.
- [x] Loading, error, and empty states are implemented and visible.
- [x] Game details screen displays name, image, release date, rating, and description.
- [x] Project builds successfully from documented instructions.
- [x] README includes tech stack, architecture choice, and assumptions/shortcuts.
