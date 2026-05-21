# Product Explorer

Product Explorer is a Jetpack Compose Android app that fetches product data from a real public API and displays it in a clean, modern UI.

This project was built as a technical interview practice app to demonstrate API integration, clean UI state handling, ViewModel architecture, and Jetpack Compose best practices.

## Screenshots

| Product List                                           |                                              Loading State |                                              Error State |
|--------------------------------------------------------|-----------------------------------------------------------|---------------------------------------------------------|
| <img src="./screenshots/home_screen.png" width="200" /> | <img src="./screenshots/loading_screen.png" width="200" /> | <img src="./screenshots/error_screen.png" width="200" /> |

## Features

- Fetches real product data from DummyJSON API
- Displays products in a polished Jetpack Compose list
- Shows product image, title, category, description, price, and rating
- Handles loading state
- Handles error state
- Supports retry on failure
- Uses clean separation between data, domain, and UI layers

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Retrofit
- Gson Converter
- Coil
- ViewModel
- StateFlow
- Coroutines

## API Used

This app uses the free DummyJSON Products API:

```text
https://dummyjson.com/products
```

No API key is required.

## Project Structure

```text
com.example.productapi

├── data
│   ├── api
│   ├── mapper
│   ├── model
│   └── repository
│
├── domain
│   └── model
│
├── di
│   └── NetworkModule.kt
│
├── ui
│   ├── productlist
│   │   └── components
│   └── theme
│
└── MainActivity.kt
```

## Architecture

The app follows a simple clean architecture-inspired structure:

**API → Repository → ViewModel → UI State → Compose UI**

### Data Layer
Responsible for API calls, DTOs, mapping, and repository implementation.

### Domain Layer
Contains the clean Product model used by the rest of the app.

### UI Layer
Contains the ViewModel, UI state, route, screen, and reusable Compose components.

## Key Concepts Demonstrated

- Separation of concerns
- DTO to domain model mapping
- Unidirectional data flow
- Immutable UI state
- Lifecycle-aware state collection
- LazyColumn with stable keys
- Retry handling
- Async image loading with Coil

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/product-explorer.git
   ```
2. Open the project in Android Studio.
3. Sync Gradle.
4. Run the app on an emulator or physical device.

## Future Improvements

- Add pull-to-refresh
- Add pagination using limit and skip
- Add product detail screen
- Add search and category filters
- Add Room caching
- Add unit tests for ViewModel and Repository
- Add UI tests for loading, success, and error states
