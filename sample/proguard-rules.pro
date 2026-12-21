-dontrepackage
-keep class com.crrepa.sdk.sample.examples.** { *; }
# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the Android SDK default optimization rules.
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Add any project specific keep options here:

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

#############################################
#
# General options
#
#############################################
# Optimization passes
-optimizationpasses 5

# Use lowercase names.
-dontusemixedcaseclassnames

# Allow non-public library classes.
-dontskipnonpubliclibraryclasses

# Generate a mapping file
# for retracing obfuscated stack traces.
-verbose

# Allow non-public library members.
-dontskipnonpubliclibraryclassmembers

# Skip preverification.
-dontpreverify

# Keep annotation metadata.
-keepattributes *Annotation*
-keepattributes InnerClasses

# Keep generic signatures.
-keepattributes Signature

# Preserve line numbers for stack traces.
-keepattributes SourceFile,LineNumberTable

# Filter optimization passes.
# Keep the existing optimization filter.
-optimizations !code/simplification/cast,!field/*,!class/merging/*

#############################################
#
# Android components
#
#############################################

# Keep application and component classes
# that the framework can instantiate.
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider
-keep public class * extends android.app.backup.BackupAgentHelper
-keep public class * extends android.preference.Preference
-keep public class * extends android.view.View


# Support library classes
-keep class android.support.** {*;}

# Support library subclasses
-keep public class * extends android.support.v4.**
-keep public class * extends android.support.v7.**
-keep public class * extends android.support.annotation.**

# AndroidX classes
-keep class androidx.** {*;}
-keep public class * extends androidx.**
-keep interface androidx.** {*;}
-keep class com.google.android.material.** {*;}
-dontwarn androidx.**
-dontwarn com.google.android.material.**
-dontnote com.google.android.material.**


# Resource identifiers
-keep class **.R$* {*;}

# JNI methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep view click handlers
# referenced from XML layouts.
-keepclassmembers class * extends android.app.Activity{
    public void *(android.view.View);
}

# Enum methods
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Custom views
-keep public class * extends android.view.View{
    *** get*();
    void set*(***);
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

-keepclasseswithmembers class * {
        public <init>(android.content.Context, android.util.AttributeSet);
        public <init>(android.content.Context, android.util.AttributeSet, int);
}

# Parcelable implementations
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Serializable implementations
-keepnames class * implements java.io.Serializable
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    !static !transient <fields>;
    !private <fields>;
    !private <methods>;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# Event callbacks and listeners
-keepclassmembers class * {
    void *(**On*Event);
    void *(**On*Listener);
}

# Kotlin metadata
-dontwarn kotlin.**
-keep class kotlin.** { *; }
-keep interface kotlin.** { *; }
-keepclassmembers class kotlin.Metadata {
    public <methods>;
}
-keepclasseswithmembers @kotlin.Metadata class * { *; }
-keepclassmembers class **.WhenMappings {
    <fields>;
}
-assumenosideeffects class kotlin.jvm.internal.Intrinsics {
    static void checkParameterIsNotNull(java.lang.Object, java.lang.String);
}

-keep class kotlinx.** { *; }
-keep interface kotlinx.** { *; }
-dontwarn kotlinx.**

-keep class org.jetbrains.** { *; }
-keep interface org.jetbrains.** { *; }
-dontwarn org.jetbrains.**

# WebView interfaces



#---------------------------------------------------------------------------------------------------
