-keep class com.burakturhan.analytics.** { *; }

-keepclassmembers class **$$serializer { *; }
-keep class kotlinx.serialization.** { *; }
-keepclassmembers class ** implements kotlinx.serialization.KSerializer { *; }