# Android Java | ISGC12

Collection of standalone Android Studio projects for the ISGC12 course. Each
folder is an independent Gradle project.

## Projects

| Project | Description |
| --- | --- |
| `Calculator` | Basic integer calculator with addition, subtraction, multiplication, and division. |
| `Lab1` | Minimal Android app demonstrating a button and toast message. |
| `Lab2` | Hangman game with a start screen, guesses, and result screen. |
| `Lab3` | Artist search that displays similar artists using the Last.fm API. |
| `Lab4` | Product browser with categories, pagination, product details, and a persistent cart. |

## Requirements

- Android Studio with Android SDK 37
- JDK 11
- Android device or emulator with API 26+
- Internet access for `Lab3` and `Lab4`

## Run

1. Open the required folder (`Calculator`, `Lab1`, `Lab2`, `Lab3`, or `Lab4`)
   in Android Studio.
2. Let Gradle sync and select an emulator or connected Android device.
3. Run the `app` configuration.

`Lab3` uses Last.fm for artist data. The bundled Last.fm API key is deactivated;
create your own account and API key at
https://www.last.fm/api before running or updating Lab3.

`Lab4` currently uses the Kau WebAPI, which is tied to the university and may
not be available outside the course environment. It can be replaced with the
Last.fm API; use the Last.fm documentation to design the equivalent requests
and response parsing. The main changes belong in:

- `Lab4/app/src/main/java/com/example/lab4/FetchCategories.java` for the
  initial data request and category/model replacement.
- `Lab4/app/src/main/java/com/example/lab4/FetchProducts.java` for API
  requests, pagination, and response parsing.
- `Lab4/app/src/main/java/com/example/lab4/MainActivity.java`,
  `SortedProducts.java`, and `UnsortedProducts.java` if the new data model or
  navigation differs.

Both apps require network permission and connectivity.
