# Temperature Converter

A small JavaFX desktop application that converts temperatures between Celsius and Fahrenheit. It provides a simple UI with a ChoiceBox to select the conversion direction, an input field for the temperature, and a Convert button. It also includes a menu with basic File and Help items.

## Features

- Convert from Celsius to Fahrenheit and vice versa
- Input validation with error alerts
- Result displayed in an information alert and printed to console
- Simple menu with About dialog and Quit action

## Project Structure

- src/com/internshala/javafx/MyMain.java — Application entry point, creates UI and menu
- src/com/internshala/javafx/Controller.java — Controller for UI behaviour (conversion logic)
- resources/app_layout.fxml — FXML layout (referenced by MyMain) — ensure this file exists in resources or same package path

> Note: The sample code provided includes `MyMain` and `Controller`. The FXML file `app_layout.fxml` is referenced by `MyMain` and must be present in the same package (or on the classpath) for the app to load the UI.

## Requirements

- JDK 11 or newer (tested with JDK 11+)
- JavaFX SDK matching your JDK, or a build tool (Maven/Gradle) configured with OpenJFX dependencies

## Build & Run

Two common ways to run the application are shown below.

Option A — Run from command line with JavaFX SDK:
1. Download the JavaFX SDK and note its `lib` directory path, e.g. `/path/to/javafx-sdk/lib`.
2. Compile:
   ```bash
   javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml \
     -d out src/com/internshala/javafx/*.java
   ```
3. Run:
   ```bash
   java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml \
     -cp out com.internshala.javafx.MyMain
   ```

Option B — Using Maven (recommended for dependency management)
1. Add OpenJFX dependencies and plugin to your `pom.xml` (example dependencies: `org.openjfx:javafx-controls`, `org.openjfx:javafx-fxml`).
2. Use the `javafx-maven-plugin` or `maven-compiler-plugin` to compile and run:
   ```bash
   mvn clean compile javafx:run
   ```
   (Adjust plugin configuration and JavaFX version in `pom.xml` as appropriate.)

Option C — Using an IDE
- Import the project into IntelliJ IDEA, Eclipse, or other IDE.
- Add the JavaFX SDK to the project's library/module path or add OpenJFX as dependencies via Maven/Gradle.
- Run `com.internshala.javafx.MyMain` as a Java application.

## Usage

1. Launch the application.
2. Select conversion type from the ChoiceBox:
   - "Celsius to Fahrenheit"
   - "Fahrenheit to Celsius"
3. Enter a numeric temperature value in the input field.
4. Click "Convert".
5. The result is shown in an information alert and printed to the console. If the input is invalid, an error alert will appear.

## Example

- Input: `0`, Conversion: `Celsius to Fahrenheit` -> Result: `32.0 F`
- Input: `212`, Conversion: `Fahrenheit to Celsius` -> Result: `100.0 C`

## Troubleshooting

- Exception: javafx.fxml.LoadException or NullPointerException when loading FXML
  - Ensure `app_layout.fxml` is present in the same package path as `MyMain` or on the classpath and the fx:controller attribute matches `com.internshala.javafx.Controller`.
- Error: java.lang.NoClassDefFoundError: javafx/***
  - You're missing JavaFX on the module path. Use `--module-path` and `--add-modules` (or use Maven/Gradle with OpenJFX).
- Invalid input not detected:
  - The controller uses Float.parseFloat; non-numeric input triggers an alert. Ensure the input field contains only numeric values or a valid decimal.

## Testing

- Manual testing: try valid and invalid inputs, both conversion directions, and menu actions (About / Quit).
- Edge cases: extremely large or small floats, negative temperatures, non-numeric input (should show error alert).

## Contributing

Contributions are welcome. Suggested improvements:
- Add unit tests for conversion logic
- Add localization for labels and alerts
- Improve UI layout and styling with CSS
- Add keyboard shortcuts and input trimming/validation

If you'd like me to add a build file (pom.xml or build.gradle), unit tests, or the missing FXML, tell me which you'd prefer and I can generate it.

## License

This project is provided as-is for learning/demo purposes. Add a license file (e.g., MIT) if you plan to publish it.
