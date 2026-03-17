package com.droidates.s26ultrawallpapers.utils

/**
 * Cursor Rules for the S26 Ultra Wallpapers Project
 * 
 * This file contains rules and guidelines to help the AI understand the codebase.
 * These rules should be followed when working with the project.
 */

// Note: This is a recommended project structure, but be flexible and adapt to existing project structures.
// Do not enforce these structural patterns if the project follows a different organization.
// Focus on maintaining consistency with the existing project architecture while applying Jetpack Compose best practices.

object CursorRules {

    /**
     * Always build the app after making changes to verify there are no errors.
     * This is especially important when:
     * - Modifying/adding dependencies
     * - Changing Compose UI elements
     * - Working with state management
     * - Implementing navigation
     * - Updating resources
     */
    const val ALWAYS_BUILD_AFTER_CHANGES = true

    val androidJetpackComposeBestPractices = listOf(
        "Adapt to existing project architecture while maintaining clean code principles",
        "Follow Material Design 3 guidelines and components",
        "Implement clean architecture with domain, data, and presentation layers",
        "Use Kotlin coroutines and Flow for asynchronous operations",
        "Use dependency injection with Hilt",
        "Follow unidirectional data flow with ViewModel and UI State",
        "Use Compose navigation for screen management",
        "Implement proper state hoisting and composition",
        "ALWAYS build the app after making changes to verify there are no errors"
    )

    // Folder Structure - reference structure, adapt to the project's existing organization
    val projectStructure = """
    app/
      src/
        main/
          java/com/droidates/s26ultrawallpapers/
            data/
              repository/
              datasource/
              models/
            domain/
              usecases/
              models/
              repository/
            presentation/
              screens/
              components/
              theme/
              viewmodels/
            di/
            utils/
          res/
            values/
            drawable/
            mipmap/
        test/
        androidTest/
    """

    // Compose UI Guidelines
    val composeGuidelines = """
    1. Use remember and derivedStateOf appropriately
    2. Implement proper recomposition optimization 
    3. Use proper Compose modifiers ordering
    4. Follow composable function naming conventions
    5. Implement proper preview annotations
    6. Use proper state management with MutableState
    7. Implement proper error handling and loading states
    8. Use proper theming with MaterialTheme
    9. Follow accessibility guidelines
    10. Implement proper animation patterns
    11. ALWAYS BUILD after making changes to verify functionality
    """

    // Testing Guidelines
    val testingGuidelines = """
    1. Write unit tests for ViewModels and UseCases
    2. Implement UI tests using Compose testing framework
    3. Use fake repositories for testing
    4. Implement proper test coverage
    5. Use proper testing coroutine dispatchers
    """

    // Performance Guidelines
    val performanceGuidelines = """
    1. Minimize recomposition using proper keys
    2. Use proper lazy loading with LazyColumn and LazyRow
    3. Implement efficient image loading
    4. Use proper state management to prevent unnecessary updates
    5. Follow proper lifecycle awareness
    6. Implement proper memory management
    7. Use proper background processing
    """
} 