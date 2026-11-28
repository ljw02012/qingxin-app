package com.qingxin.app.data.db

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.Update
import com.qingxin.app.data.model.MoodEntry
import com.qingxin.app.data.model.RelapseRecord
import kotlinx.coroutines.flow.Flow

class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String = value.joinToString("\u0001")

    @TypeConverter
    fun toStringList(value: String): List<String> =
        if (value.isEmpty()) emptyList() else value.split("\u0001")
}

@Dao
interface RelapseDao {
    @Query("SELECT * FROM relapse_records ORDER BY timestamp DESC")
    fun getAll(): Flow<List<RelapseRecord>>

    @Query("SELECT * FROM relapse_records ORDER BY timestamp DESC")
    suspend fun getAllOnce(): List<RelapseRecord>

    @Insert
    suspend fun insert(record: RelapseRecord): Long

    @Delete
    suspend fun delete(record: RelapseRecord)
}

@Dao
interface MoodDao {
    @Query("SELECT * FROM mood_entries ORDER BY timestamp DESC")
    fun getAll(): Flow<List<MoodEntry>>

    @Query("SELECT * FROM mood_entries ORDER BY timestamp DESC")
    suspend fun getAllOnce(): List<MoodEntry>

    @Query("SELECT * FROM mood_entries WHERE epochDay = :epochDay LIMIT 1")
    suspend fun findByDay(epochDay: Long): MoodEntry?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: MoodEntry): Long

    @Delete
    suspend fun delete(entry: MoodEntry)
}

@Database(
    entities = [RelapseRecord::class, MoodEntry::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun relapseDao(): RelapseDao
    abstract fun moodDao(): MoodDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "qingxin.db",
                ).build().also { INSTANCE = it }
            }
    }
}
