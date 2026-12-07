# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to rules specified
# in /home/user/Projects/Ligeia/app/build.gradle.kts
# You can reference all of the project's classes and their dependencies here.

# Media3 / ExoPlayer
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# Room
-keep class androidx.room.** { *; }
-dontwarn androidx.room.**

# Compose
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**
