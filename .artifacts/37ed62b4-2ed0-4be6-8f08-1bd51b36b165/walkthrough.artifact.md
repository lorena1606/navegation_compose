# Walkthrough - Fruit List Implementation

I have implemented the fruit list with refresh functionality and resolved the build errors related to SDK versions.

## Changes Made

### Data Model
- Created [Fruit.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/model/Fruit.kt) to represent a fruit with its name, type, and color.

### Business Logic
- Updated [MainViewModel.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/viewModel/MainViewModel.kt) to include a `fruitList` and a `refreshFruits()` function.

### UI Layer
- Completely revamped [profileScreen.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/screen/profileScreen.kt) to display the fruits in a `LazyColumn` and added a "Refrescar Lista" button in the `topBar`.
- Fixed navigation logic in [navegation.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/navHost/navegation.kt) to correctly pass the ViewModel and handle routes.

### Configuration & Fixes
- Downgraded `core-ktx` and `lifecycle` versions in `libs.versions.toml` to be compatible with SDK 35, as SDK 37 was not available in the environment.
- Updated `compileSdk` and `targetSdk` to 35 in `app/build.gradle.kts`.

## Verification Results

### Automated Tests
- Ran `gradle build` successfully.

### Manual Verification
1. Open the app.
2. Navigate to the Profile screen (click "Ir a profile").
3. You will see a list of fruits: Manzana, Plátano, Uva, Naranja, Pera.
4. Each fruit shows its Name, Type, and Color in a Card.
5. Click the "Refrescar Lista" button at the top to reload the list.
