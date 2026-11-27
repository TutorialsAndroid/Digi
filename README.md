# Digi --- Everyday Calculator

Digi brings commonly used calculators together in one straightforward
Android app. It is designed to make everyday calculations quick and
accessible, with a clean interface, light and dark themes, and local
calculation history.

## Features

  Tool                                What it does

  Standard calculator                 Basic arithmetic and expression
                                      evaluation

  Scientific calculator               Trigonometric functions,
                                      logarithms, square roots and powers

  Percentage calculator               Calculates a percentage of an
                                      amount

  EMI calculator                      Estimates monthly payments for a
                                      fixed-rate loan

  GST calculator                      Adds GST to an amount or extracts
                                      GST from an inclusive amount

  Discount calculator                 Calculates the discounted price and
                                      savings

  Simple interest                     Calculates simple interest and
                                      total amount

  Compound interest                   Estimates compound growth using
                                      selectable compounding frequency

  Age calculator                      Calculates age in years, months and
                                      days from a date of birth

  Unit converter                      Converts length, weight and
                                      temperature

  Calculation history                 Keeps a limited local history of
                                      calculator expressions

  Appearance                          Light and dark theme options
  -----------------------------------------------------------------------

### Notes on calculations

-   EMI results use a standard fixed-rate monthly amortization formula.
    Actual lender offers can differ because of fees, rate changes,
    taxes, rounding and lender-specific terms.
-   GST results are mathematical estimates. Tax rates and rules depend
    on jurisdiction and transaction type.
-   Interest and conversion results depend on the values and units
    entered.
-   The scientific calculator's trigonometric functions use degrees.

Digi is a calculation utility, not a lender, bank, tax service or
provider of personalized financial advice.

## Technology

-   **Language:** Java
-   **UI:** Android XML layouts with Material Components for Android
-   **AndroidX:** AppCompat
-   **Build system:** Gradle
-   **Java compatibility:** Java 17
-   **Storage:** Android SharedPreferences for theme preference and
    local calculation history
-   **Operating model:** Offline-first; the calculator features do not
    require an internet connection

The current implementation is intentionally lightweight. It does not use
a remote backend, account system, advertising SDK or analytics SDK.

## Project structure

``` text
DigiAndroid/
├── app/
│   ├── build.gradle
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/
│           │   └── com/digi/calculator/
│           │       └── MainActivity.java
│           └── res/
│               └── values/
│                   └── styles.xml
├── build.gradle
├── gradle.properties
├── settings.gradle
└── README.md
```

The Play Store application ID is intended to be:

``` text
com.digi.calculator.suite
```

The Java package and Gradle namespace may remain `com.digi.calculator`;
the **application ID** is the identifier used by Android and Google Play
for the installed app. Confirm that `app/build.gradle` contains the
intended `applicationId` before building a release.

## Requirements

-   Android Studio with a compatible Android Gradle Plugin
-   JDK 17
-   Android SDK platform matching the `compileSdk` configured in
    `app/build.gradle`
-   An Android device or emulator

The app's `minSdk` is currently configured as API 26 (Android 8.0) in
the starter project. Check the Gradle configuration in your checkout if
you have changed SDK settings.

## Build and run

1.  Clone this repository:

    ``` bash
    git clone https://github.com/TutorialsAndroid/Digi.git
    ```

2.  Open the cloned project directory in Android Studio.

3.  Allow Android Studio to sync the Gradle project.

4.  Check `app/build.gradle` and confirm the application ID is
    `com.digi.calculator.suite`.

5.  Select an emulator or connect an Android device with USB debugging
    enabled.

6.  Run the `app` configuration.

You can also build a debug APK from the project root:

``` bash
./gradlew assembleDebug
```

On Windows:

``` bat
gradlew.bat assembleDebug
```

The generated APK is normally placed at:

``` text
app/build/outputs/apk/debug/app-debug.apk
```

## Create a signed release bundle

In Android Studio:

1.  Select **Build → Generate Signed Bundle / APK**.
2.  Choose **Android App Bundle**.
3.  Select or create your upload key.
4.  Choose the `release` build variant.
5.  Generate the `.aab` bundle.
6.  Test the release build before uploading it to Google Play.

Keep your keystore and passwords in a secure backup. **Never commit
signing keys, passwords, API keys or other secrets to GitHub.** The
application ID should remain unchanged for updates to the same Play
Store app.

Google Play's target API requirements change over time. Check the
current Play Console requirements before preparing each release, and
update `compileSdk` and `targetSdk` as needed.

## Privacy

Digi is designed to work offline. In the current implementation:

-   Calculation history and the theme preference are stored locally
    using Android app storage.
-   The history is limited to the latest 30 entries.
-   There is no in-app account registration or developer-operated
    calculation server.
-   The app does not intentionally send calculation inputs to a remote
    service.

Android system backup behavior may affect locally stored app data
depending on device and user settings. Review the app manifest and
backup configuration before release.

Publish a privacy policy at a publicly accessible HTTPS URL and link to
the same policy from both the Google Play listing and inside the app.
Ensure the policy and the Google Play Data safety declaration accurately
describe the exact build being distributed, including any SDKs or
services added later.

## Google Play release checklist

Before publishing an update, verify:

-   [ ] The application ID is `com.digi.calculator.suite`.
-   [ ] `versionCode` is increased for every new Play release.
-   [ ] The release AAB is signed with the correct upload key.
-   [ ] Calculators have been tested with normal, boundary and invalid
    inputs.
-   [ ] The app has been tested on supported Android versions and screen
    sizes.
-   [ ] The privacy policy and Data safety form match the current app
    behavior.
-   [ ] Store screenshots, feature graphic and descriptions accurately
    represent the app.
-   [ ] The current Google Play target API requirement is met.

## Contributing

Bug reports and practical suggestions are welcome. When reporting a
calculation issue, include:

-   The calculator/tool involved
-   The input values and selected options
-   The expected result and the result Digi displayed
-   Android version and device model, if relevant

Please do not include personal, financial or other sensitive information
in issue reports.

## License

MIT License

Copyright (c) 2026 Akshay

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

------------------------------------------------------------------------

**Digi --- Calculate Smarter.**
