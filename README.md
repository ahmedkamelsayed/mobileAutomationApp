AppiumAndroidTest
=================

Small Appium + TestNG test project that demonstrates a basic Page Object pattern for the Android "ApiDemos" sample app.

What this project tests
-----------------------
- The test(s) exercise the ApiDemos sample application (commonly distributed as `ApiDemos-debug.apk`).
- The APK used for development/testing is the ApiDemos app from the official Appium "android-apidemos" releases: https://github.com/appium/android-apidemos/releases

Important note about the APK
---------------------------
- The repository's tests are written against the ApiDemos sample app (ApiDemos-debug.apk). If you don't already have the APK in your environment, download it from the releases page above.
- The provided test (src/test/java/AppTest.java) does not set an `app` capability pointing to a local file; instead it uses `appPackage` and `appActivity` (io.appium.android.apis / io.appium.android.apis.ApiDemos). That means the test expects the ApiDemos app to be installed on the emulator/device under test.

Where to put the APK (recommended)
----------------------------------
- Option A (recommended for local runs): place the APK somewhere on your machine (for example, in a top-level folder named `apks/` in this repository) and install it onto the emulator/device before running tests.
- Option B: install the APK on the emulator/device manually (via adb) and run tests without changing capabilities.

Quick setup and run steps (Windows PowerShell)
---------------------------------------------
1) Prerequisites
   - Java + Maven installed (mvn available on PATH)
   - Node.js + Appium server installed (or Appium Desktop)
   - Android SDK + adb + an emulator or device connected
   - The ApiDemos-debug.apk (download from the link above)

2) Install the APK on the emulator/device (if not already installed)
   - Example (PowerShell):

     adb install -r .\apks\ApiDemos-debug.apk

   - Or if you placed the APK elsewhere:

     adb install -r C:\path\to\ApiDemos-debug.apk

3) Start the Appium server
   - Example (default URL used by tests is http://127.0.0.1:4723/):

     appium

   - If you have Appium Desktop, start the server through the GUI.

4) Run the tests with Maven
   - From the project root (where pom.xml lives):

     mvn test

   - To run only the `AppTest` class with Maven surefire (optional):

     mvn -Dtest=AppTest test

Notes about capabilities and configuration
-----------------------------------------
- The test sets these capabilities in `src/test/java/AppTest.java`:
  - platformName: Android
  - deviceName: emulator-5554
  - automationName: UiAutomator2
  - appium:appPackage: io.appium.android.apis
  - appium:appActivity: io.appium.android.apis.ApiDemos

- If your emulator or device has a different name, either change the `deviceName` in `AppTest` or run your emulator named `emulator-5554`, or better: refactor tests to read device configuration from environment variables or a properties file.

Project structure
-----------------
- src/main/java/AnimationPage.java  — Page object representing the Animation screens.
- src/test/java/AppTest.java       — Test class which initializes Appium and uses `AnimationPage`.

Contributing / Extending
------------------------
- To add more page objects, follow the `*Page` naming convention and keep page object classes under `src/main/java`.
- Consider extracting driver setup and teardown into a `BaseTest` to reuse setup across multiple test classes.

Troubleshooting
---------------
- "App not found" or elements not found: ensure the ApiDemos app is installed on the device/emulator and the package/activity match the ones set in the test.
- Appium connection refused: make sure Appium server is running at http://127.0.0.1:4723/ and there are no port conflicts.
- adb device not listed: verify adb is on PATH and the emulator/device is running and authorized.

License / Attribution
---------------------
This test project targets the ApiDemos sample app which is available from the Appium project (https://github.com/appium/android-apidemos). Please follow the license and distribution terms of that repository when redistributing the APK.
