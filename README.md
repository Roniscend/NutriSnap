# NutriSnap

**Take a picture of your food and get nutritional insights.**

NutriSnap is an Android app concept built with Jetpack Compose and Material 3. This repository currently contains the **UI layer**: four screens, a theme and a navigation shell, all running on sample data.

## Features

| Feature | Status |
|---|---|
| Food image classification | UI only (camera and result screens) |
| Calorie estimation | UI only (result screen with calorie ring and macros) |
| Meal history | UI only (daily summary and meal list) |
| Personalized meal suggestions | UI only (goal filters and suggestion cards) |

The screens use hard-coded sample data. No camera, ML model or database is wired up yet (see [Roadmap](#roadmap)).

## Screens

| Screen | File | What it shows |
|---|---|---|
| Snap | `SnapScreen.kt` | Camera viewfinder with framing guide, shutter, gallery and barcode buttons |
| Result | `ResultScreen.kt` | Match confidence, calorie ring, protein/carbs/fat cards, detected items, save actions |
| History | `HistoryScreen.kt` | Week strip, daily calorie summary, meals grouped by Breakfast, Lunch, Snack and Dinner |
| For you | `ForYouScreen.kt` | Goal filters (high protein, balanced, low carb), calories left today, suggested meals |

`NutriSnapApp.kt` holds `NutriSnapTheme` (green Material 3 color scheme) and `NutriSnapApp()`, the `Scaffold` with the bottom navigation bar that connects the screens. Tapping the shutter opens Result, and "Add to meals" returns to History.

## Tech stack

- Kotlin
- Jetpack Compose
- Material 3 (`androidx.compose.material3`)
- Material Icons Extended

## Getting started

### 1. Create the project

With the [Android CLI](https://developer.android.com/tools/agents/android-cli):

```bash
android create --name="NutriSnap" --application-id=com.example.nutrisnap --output=./nutrisnap
cd nutrisnap
```

To see the available templates first, run `android create --list`. Without a template name, the default empty Compose activity template is used.

### 2. Add dependencies

In your app module's `build.gradle.kts`, make sure these are present (use the Compose BOM that matches your project):

```kotlin
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
}
```

### 3. Add the source files

Copy the five `.kt` files into `app/src/main/java/com/example/nutrisnap/` (or your own package path). If your package name differs, update the `package` line at the top of each file.

```
app/src/main/java/com/example/nutrisnap/
├── NutriSnapApp.kt      # theme + bottom navigation shell
├── SnapScreen.kt        # screen 1
├── ResultScreen.kt      # screen 2
├── HistoryScreen.kt     # screen 3
└── ForYouScreen.kt      # screen 4
```

### 4. Show the app

In `MainActivity.kt`:

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NutriSnapTheme { NutriSnapApp() }
        }
    }
}
```

Then build and run from Android Studio, or with `android run` on a connected device or emulator.

## Design notes

- Material 3 components: `NavigationBar`, `TopAppBar`, `FilterChip`, `AssistChip`, `ListItem`, tonal buttons and cards with large corner radii.
- Color roles (primary, secondary and tertiary containers) come from a green seed palette defined in `NutriSnapApp.kt`.
- Food images are drawn with `Canvas` shapes as placeholders for real photos.
- Interactive elements keep a minimum touch target of about 48dp.

## Roadmap

1. **Camera:** replace the viewfinder placeholder with CameraX preview and capture.
2. **Classification:** run an on-device model (for example TensorFlow Lite) or a food-recognition API on the captured photo.
3. **Calorie estimation:** map detected foods and portion sizes to nutrition data.
4. **Storage:** save meals with Room and expose them through a ViewModel to the History screen.
5. **Suggestions:** generate meal ideas from remaining calories and the user's goal.
6. **Extras:** dark theme, onboarding with goal setup, profile screen.

## Notes

- All numbers shown in the UI (calories, macros, meals, suggestions) are sample data. Calorie figures from any future model would be estimates, not medical or dietary advice.
- The code has not yet been compiled against a specific Compose BOM version, so you may need to adjust dependency versions or minor API usage.

## License

Add a license of your choice (for example MIT or Apache-2.0).
