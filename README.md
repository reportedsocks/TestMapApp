### This is a Kotlin Multiplatform project targeting Android, iOS.

- Project uses Google Maps SDK configured via CocoaPods for IOS and normal Gradle for Android.

- UI is a very simple MVVM implementation and everything is shared except for map implementation.

- Added a two-way pager to navigate between added locations. Scrolling on new page move camera to map location, 
and tap on the marker on the map also scrolls the pager.

- Also added some parsing to latitude and longitude inputs to prevent invalid data.

- Didn't connect any DI or Navigation library due to very simple architectural requirements.


#### To run the project:

Android:

- Open in Android Studio and sync gradle and run composeApp configuration.

IOS:

- Sync gradle first
- Make sure you have CocoaPods installed
- Open terminal and run  ``` cd iosApp ``` and ```pod install```
- Open iosApp.xcworkspace via Xcode, run build
- DO NOT run from Android studio. Also if preflight complains about Xcode 26.1+ ignore it.
