# Kotlin Android Java migration example

A small Android app that moves from Java to Kotlin one file at a time. It accompanies the article "Developing native Android apps in Kotlin".

The app prints a task list as plain text. Both projects use Android Gradle plugin (AGP) 8.13.2 and compile against API 36, and both pass their two JUnit tests.

## Folders

`before/` is the Java-only starting point.

```
before/app/src/main/java/com/example/tasks/
    MainActivity.java
    Task.java
    TaskFormatter.java
before/app/src/test/java/com/example/tasks/
    TaskFormatterTest.java
```

- `MainActivity.java` creates two tasks and prints each one through `TaskFormatter.summary`.
- `Task.java` is a plain Java class with four fields, getters, setters, `equals`, `hashCode` and `toString`.
- `TaskFormatter.java` is a static utility class that turns a task into one line of text.
- `TaskFormatterTest.java` checks the formatter with two JUnit tests.

`after/` is the same app after the migration steps in the article.

- `TaskStats.kt` is the first Kotlin file. It counts open tasks, and `MainActivity.java` calls it.
- `Task.kt` replaces `Task.java` with a data class.
- `TaskFormatter.kt` replaces `TaskFormatter.java` with an extension function and keeps the Java call `TaskFormatter.summary(task)` through `@file:JvmName`.
- `app/build.gradle.kts`, `build.gradle.kts` and `gradle/libs.versions.toml` add the Kotlin Gradle plugin and a `jvmTarget` setting. `gradle/wrapper/gradle-wrapper.properties` moves to Gradle 8.14.9, which Kotlin plugin 2.5.0 requires.

`before/` shows two lines of tasks. `after/` shows the same two lines plus `1 open`.

## Run it

You need Android Studio and JDK 21. Open `before/` in Android Studio, choose Use JVM 21 when Studio offers it, and follow the article from there.

From the command line, use JDK 21 as `JAVA_HOME` (Gradle 8.13 can't run on JDK 25), point Gradle at your Android SDK and run the unit tests:

```sh
git clone https://github.com/krharsh17/kotlin-android-java-migration.git
cd kotlin-android-java-migration/before
echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties
./gradlew testDebugUnitTest
```

Replace the `sdk.dir` path with your SDK location if it differs. Run the same commands in `after/` to check the migrated project.
