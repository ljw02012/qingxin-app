# kotlinx.serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**
-keepclassmembers class com.qingxin.app.** {
    *** Companion;
}
-keepclasseswithmembers class com.qingxin.app.** {
    kotlinx.serialization.KSerializer serializer(...);
}
