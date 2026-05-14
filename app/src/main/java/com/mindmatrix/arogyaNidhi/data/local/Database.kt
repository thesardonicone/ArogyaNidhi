package com.mindmatrix.arogyaNidhi.data.local

import androidx.room.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mindmatrix.arogyaNidhi.data.model.HealthScheme
import com.mindmatrix.arogyaNidhi.data.model.Hospital
import com.mindmatrix.arogyaNidhi.data.model.SchemeCategory
import kotlinx.coroutines.flow.Flow

// ── Type Converters ──────────────────────────────────────────────────────────

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromStringList(value: List<String>): String = gson.toJson(value)

    @TypeConverter
    fun toStringList(value: String): List<String> =
        gson.fromJson(value, object : TypeToken<List<String>>() {}.type)

    @TypeConverter
    fun fromSchemeCategory(value: SchemeCategory): String = value.name

    @TypeConverter
    fun toSchemeCategory(value: String): SchemeCategory = SchemeCategory.valueOf(value)
}

// ── DAOs ─────────────────────────────────────────────────────────────────────

@Dao
interface SchemeDao {
    @Query("SELECT * FROM health_schemes")
    fun getAllSchemes(): Flow<List<HealthScheme>>

    @Query("SELECT * FROM health_schemes WHERE id = :id")
    suspend fun getSchemeById(id: String): HealthScheme?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(schemes: List<HealthScheme>)

    @Query("SELECT COUNT(*) FROM health_schemes")
    suspend fun count(): Int
}

@Dao
interface HospitalDao {
    @Query("SELECT * FROM hospitals WHERE district LIKE '%' || :query || '%' OR name LIKE '%' || :query || '%'")
    fun searchHospitals(query: String): Flow<List<Hospital>>

    @Query("SELECT * FROM hospitals WHERE state = :state")
    fun getHospitalsByState(state: String): Flow<List<Hospital>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(hospitals: List<Hospital>)

    @Query("SELECT COUNT(*) FROM hospitals")
    suspend fun count(): Int

    @Query("SELECT * FROM hospitals")
    fun getAllHospitals(): Flow<List<Hospital>>
}

// ── Database ─────────────────────────────────────────────────────────────────

@Database(
    entities = [HealthScheme::class, Hospital::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ArogyaDatabase : RoomDatabase() {
    abstract fun schemeDao(): SchemeDao
    abstract fun hospitalDao(): HospitalDao
}
