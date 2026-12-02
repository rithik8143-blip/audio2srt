# libtorrent4j: SWIG classes are called from native code
-keep class org.libtorrent4j.** { *; }
-keepclassmembers class org.libtorrent4j.** { *; }
-dontwarn org.libtorrent4j.**
# Room entities / DAOs are generated; keep model names readable in crash logs
-keepattributes SourceFile,LineNumberTable,*Annotation*,Signature,InnerClasses,EnclosingMethod
-keep class com.rithik.openseed.core.model.** { *; }
-dontwarn org.slf4j.**
-dontwarn javax.annotation.**
