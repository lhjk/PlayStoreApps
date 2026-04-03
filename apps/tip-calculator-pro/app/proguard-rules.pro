# ProGuard rules for Tip Calculator Pro

# Keep data classes for serialization
-keep class com.tipcalculator.pro.data.local.entity.** { *; }
-keep class com.tipcalculator.pro.domain.model.** { *; }

# Keep Room entities
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers @androidx.room.Entity class * {
    @androidx.room.PrimaryKey <fields>;
    @androidx.room.ColumnInfo <fields>;
}

# Keep Hilt components
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.internal.GeneratedComponent

# Keep Compose
-keep class androidx.compose.** { *; }

# Keep DataStore
-keep class androidx.datastore.** { *; }