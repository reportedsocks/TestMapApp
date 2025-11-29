import SwiftUI
import GoogleMaps

@main
struct iOSApp: App {

    init() {
        GMSServices.provideAPIKey("AIzaSyDWNi83yrGIttJgBMrF6KmRHYKcBUFPu-I")
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
