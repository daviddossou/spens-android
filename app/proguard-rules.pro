# Hotwire Native / WebView
-keep class dev.hotwire.** { *; }
-keep class me.spens.app.nav.** { *; }

# AndroidX Navigation
-keep class androidx.navigation.** { *; }

# Keep the Application and Activity
-keep class me.spens.app.SpensApplication { *; }
-keep class me.spens.app.MainActivity { *; }

# Suppress warnings for optional dependencies
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
