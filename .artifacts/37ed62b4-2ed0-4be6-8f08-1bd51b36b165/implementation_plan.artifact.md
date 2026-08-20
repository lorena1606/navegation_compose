# Implementation Plan - Fruit List with Refresh

Implement a UI to display a list of fruits with their name, type, and color, including a refresh button.

## User Review Required

> [!IMPORTANT]
> The refresh functionality will reset the list to its initial full state. If there's a specific "refresh" logic (like fetching from an API or shuffling), please let me know.

## Proposed Changes

### Data Model

#### [NEW] [Fruit.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/model/Fruit.kt)
Create a data class `Fruit` with properties: `name`, `type`, and `color`.

### Business Logic

#### [MODIFY] [MainViewModel.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/viewModel/MainViewModel.kt)
- Add a `fruitList` state (e.g., `mutableStateListOf`).
- Add a function `refreshFruits()` to populate/reset the list.

### UI Layer

#### [MODIFY] [profileScreen.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/screen/profileScreen.kt)
- Replace the current content with a `LazyColumn` to display the fruit list.
- Create a `FruitItem` composable for individual list items (displaying name, type, and color).
- Add a "Refresh" button that calls `MainViewModel.refreshFruits()`.
- Ensure the Composable parameters match the `MainViewModel` usage.

#### [MODIFY] [navegation.kt](file:///C:/Users/57300/AndroidStudioProjects/navegation_compose/app/src/main/java/com/example/navegation_compose/ui/navHost/navegation.kt)
- Correct the `ProfileScreen` call to include `MainViewModel` and match the parameter order.
- Fix the `startDestination` to "home".

## Verification Plan

### Manual Verification
- Deploy the app and navigate to the Profile screen.
- Verify the list of fruits is displayed correctly with name, type, and color.
- Click the "Refresh" button and ensure the list updates/reloads.
