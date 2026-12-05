# Project specific R8 rules.
# They are appended to the defaults from getDefaultProguardFile("proguard-android-optimize.txt");
# see the beta and release build types in build.gradle.kts.

-keepattributes EnclosingMethod

# Firebase Crashlytics
-keepattributes SourceFile,LineNumberTable
-keep public class * extends java.lang.Exception
