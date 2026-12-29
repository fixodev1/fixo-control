-repackageclasses 'com.fixo.obf'
-allowaccessmodification
-optimizationpasses 5
-adaptclassstrings

-keep class com.fixo.control.net.** { *; }
-keep class com.fixo.control.ui.** { *; }
-keepattributes Signature
-keepattributes *Annotation*

-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}