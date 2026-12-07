# FieldOps Android

 Field service work orders. A portfolio prototype built with Java, XML, LiveData, ViewModel, SQLite.

 ## Build
 JDK 17, Android SDK 35, Gradle 8.9, AGP 8.7.3. Copy `gradlew`, `gradlew.bat` and `gradle/wrapper/gradle-wrapper.jar` from a trusted Gradle 8.9 project (such as your working FinTrack), or run `gradle wrapper --gradle-version 8.9` using installed Gradle. Then run `./gradlew testDebugUnitTest assembleDebug`. Open in Android Studio and run on API 26+.

 ## Verification
 Generated AI-assisted source; compilation and device tests are pending. CI builds and runs lint and tests on push. Add actual screenshots after running.

 ## Architecture
 Java, XML, LiveData, ViewModel, SQLite. See source files and the feature notes below. No employer code or secrets are included.

 ## Portfolio practice
 Explain the state flow, add a feature and test it before publishing. Use real commits and document limitations.

## Feature notes and limitations
Create and toggle persisted work orders using Java and XML. SQLite operations are synchronous for this tiny demo; move them to an executor and add a repository next.
