# 📊 MobildevSDK – Android Analytics SDK

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.8%2B-blue.svg)](https://kotlinlang.org)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![API](https://img.shields.io/badge/API-21%2B-brightgreen.svg)](https://android-arsenal.com/api?level=21)

A lightweight, production-ready analytics SDK for Android with **offline event queue**, **retry logic**, and **thread-safe design**.

---

## ✨ Features

- 📍 **Event Tracking** – Track screen views & click events with ease
- 🔑 **Configurable** – Flexible API key and endpoint configuration
- 📦 **Offline Storage** – Persist events locally until successfully sent
- 🔄 **Retry Mechanism** – Smart exponential backoff for failed network requests
- 🧵 **Thread-safe** – Safe for concurrent event tracking across multiple threads
- ⚡ **Background Processing** – Non-blocking operations that won't freeze your UI
- 🚀 **Auto-flush** – Configurable automatic event sending on app launch

---

## 📋 Requirements

- **Minimum SDK**: 21 (Android 5.0 Lollipop)
- **Target SDK**: 34 (Android 14)
- **Kotlin**: 1.8+
- **Gradle**: 7.0+

### Dependencies
- [OkHttp](https://square.github.io/okhttp/) - HTTP client for network requests
- [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization) - JSON serialization

---

## 🚀 Installation

### 1️⃣ Add module to your project

In your root `settings.gradle.kts`:
```kotlin
include(":mobildev-sdk")
```

In your app's `build.gradle.kts`:
```kotlin
dependencies {
    implementation(project(":mobildev-sdk"))
}
```

### 2️⃣ Add required permissions

In your `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

---

## 🛠️ Usage

### Initialize SDK

Call once in `Application.onCreate()` or before tracking any events:

```kotlin
val config = MobildevSDKConfig(
    apiKey = "your-api-key-here",
    endpoint = "https://api.example.com/track",
    flushAtLaunch = true,
    maxRetryCount = 3
)

MobildevSDKClient.shared.initialize(config)
```

### Track Events

#### Screen View Tracking
```kotlin
// Track a screen view
MobildevSDKClient.shared.trackScreen("HomeScreen")
MobildevSDKClient.shared.trackScreen("ProductDetails")
MobildevSDKClient.shared.trackScreen("Checkout")
```

#### Click Event Tracking
```kotlin
// Track button clicks
MobildevSDKClient.shared.trackClick("purchaseButton")
MobildevSDKClient.shared.trackClick("shareButton")
MobildevSDKClient.shared.trackClick("loginButton")
```

### Integration Example

```kotlin
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Track screen view
        MobildevSDKClient.shared.trackScreen("MainActivity")
        
        // Track button clicks
        findViewById<Button>(R.id.buyButton).setOnClickListener {
            MobildevSDKClient.shared.trackClick("BuyButton")
            // Your existing click logic here
        }
        
        findViewById<Button>(R.id.shareButton).setOnClickListener {
            MobildevSDKClient.shared.trackClick("ShareButton")
            // Your existing click logic here
        }
    }
}
```

### Configuration Options

```kotlin
data class MobildevSDKConfig(
    val apiKey: String,              // Your analytics API key
    val endpoint: String,            // Analytics endpoint URL
    val flushAtLaunch: Boolean = true,   // Send queued events on app start
    val maxRetryCount: Int = 3,          // Maximum retry attempts for failed events
    val flushInterval: Long = 30000L,    // Auto-flush interval in milliseconds
    val maxQueueSize: Int = 1000         // Maximum events to queue offline
)
```

---

## 📂 Project Structure

```
mobildev-sdk/
├── src/main/java/com/mobildev/sdk/
│   ├── MobildevSDKClient.kt         # 🎯 Public API & main entry point
│   ├── MobildevSDKConfig.kt         # ⚙️ Configuration data class
│   ├── MobildevSDKEvent.kt          # 📝 Serializable event model
│   ├── queue/
│   │   └── EventQueueManager.kt     # 📋 Event queue management
│   ├── storage/
│   │   └── EventStorage.kt          # 💾 Persistent event storage
│   ├── network/
│   │   └── NetworkDispatcher.kt     # 🌐 HTTP network layer
│   └── retry/
│       └── RetryPolicy.kt           # 🔄 Exponential backoff logic
├── build.gradle.kts
└── proguard-rules.pro
```

---

## 🔧 Advanced Configuration

### Custom Retry Policy
```kotlin
val config = MobildevSDKConfig(
    apiKey = "your-api-key",
    endpoint = "https://api.example.com/track",
    maxRetryCount = 5,           // Retry up to 5 times
    retryDelayMs = 1000L,        // Initial delay: 1 second
    retryMultiplier = 2.0        // Exponential backoff multiplier
)
```

### Manual Event Flushing
```kotlin
// Force send all queued events immediately
MobildevSDKClient.shared.flush()
```

---

## 🧪 Testing

### Running Tests
```bash
./gradlew :mobildev-sdk:test
./gradlew :mobildev-sdk:connectedAndroidTest
```

### Example App
You can run the included example app in the `:app` module to test SDK features locally:

```bash
./gradlew :app:installDebug
```

The demo app includes:
- SDK initialization examples
- Screen tracking samples  
- Click event demonstrations
- Network connectivity testing

---

## 🐛 Troubleshooting

### Common Issues

**Events not being sent?**
- Check your internet connection
- Verify your API key and endpoint URL
- Enable debug logging to see network requests

**App crashes on initialization?**
- Ensure you're calling `initialize()` before any tracking methods
- Check that all required permissions are added to your manifest

**High battery usage?**
- Consider increasing the `flushInterval` to reduce network frequency
- Implement proper lifecycle management to pause tracking when appropriate

---

## 📈 Performance

- **Memory footprint**: ~50KB when idle
- **CPU usage**: Minimal background processing
- **Battery impact**: Optimized for low power consumption
- **Network efficiency**: Batched requests with compression

---

## 🔒 Privacy & Security

- **No PII collection**: SDK only tracks events you explicitly send
- **HTTPS only**: All network requests use secure connections
- **Local storage**: Events stored locally are not accessible to other apps
- **GDPR compliant**: Easy to disable/clear tracking data

---

## 🤝 Contributing

We welcome contributions! Please see our [Contributing Guidelines](CONTRIBUTING.md) for details.

### Development Setup
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run tests to verify setup

---

## 📄 Changelog

### v1.0.0 (Latest)
- ✅ Initial release
- ✅ Event tracking (screen views, clicks)
- ✅ Offline storage with SQLite
- ✅ Retry mechanism with exponential backoff  
- ✅ Thread-safe implementation
- ✅ Background processing

---

## 📜 License

```
MIT License

Copyright (c) 2025 MobildevSDK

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
```

---

## 📞 Support

- 📧 **Email**: support@mobildev.com
- 🐛 **Issues**: [GitHub Issues](https://github.com/mobildev/mobildev-sdk-android/issues)
- 📚 **Documentation**: [Wiki](https://github.com/mobildev/mobildev-sdk-android/wiki)
- 💬 **Discussions**: [GitHub Discussions](https://github.com/mobildev/mobildev-sdk-android/discussions)

---

<p align="center">
  <strong>Built with ❤️ by the MobildevSDK Team</strong>
</p>
