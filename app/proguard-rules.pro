# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Uncomment this to preserve the line number information for
# debugging stack traces.
-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
-renamesourcefileattribute SourceFile

# ==============================================================================
# Gourmet Specific Rules
# ==============================================================================

# Keep Local Entities & Domain Models (prevents issues with serialization, Gson, Room & Firestore mapping)
-keep class com.coding.dynasty.pitch.pulse.data.local.entity.** { *; }
-keep class com.coding.dynasty.pitch.pulse.data.remote.model.** { *; }
-keep class com.coding.dynasty.pitch.pulse.domain.model.** { *; }
-keep class com.coding.dynasty.pitch.pulse.ui.notification.GourmetNotification { *; }
-keep class com.coding.dynasty.pitch.pulse.ui.notification.NotificationType { *; }

# ==============================================================================
# Gson & Retrofit
# ==============================================================================
-keepattributes Signature, *Annotation*, EnclosingMethod, InnerClasses
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-dontwarn com.google.gson.**
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# ==============================================================================
# Room Database
# ==============================================================================
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.**

# ==============================================================================
# Firebase & Firestore
# ==============================================================================
-keepattributes *Annotation*,Signature
-keepclassmembers class * {
    @com.google.firebase.firestore.PropertyName <fields>;
    @com.google.firebase.firestore.PropertyName <methods>;
}

# ==============================================================================
# RxJava
# ==============================================================================
-dontwarn io.reactivex.rxjava3.**
-keep class io.reactivex.rxjava3.** { *; }

# ==============================================================================
# Hilt / Dagger
# ==============================================================================
-dontwarn dagger.hilt.internal.**

# ==============================================================================
# Lottie & Coil
# ==============================================================================
-keep class com.airbnb.lottie.** { *; }
-dontwarn com.airbnb.lottie.**
-keep class coil.** { *; }
-dontwarn coil.**