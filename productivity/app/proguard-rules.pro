-keepattributes SourceFile,LineNumberTable,*Annotation*,Signature,InnerClasses,EnclosingMethod
# Backup DTOs are (de)serialized by kotlinx.serialization
-keep class com.rithik.productivity.core.backup.** { *; }
-keepclassmembers class com.rithik.productivity.core.backup.** { *** Companion; kotlinx.serialization.KSerializer serializer(...); }
-dontwarn javax.annotation.**
