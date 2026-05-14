package com.mindmatrix.arogyaNidhi.di

import android.content.Context
import androidx.room.Room
import com.google.ai.client.generativeai.GenerativeModel
import com.mindmatrix.arogyaNidhi.BuildConfig
import com.mindmatrix.arogyaNidhi.data.local.ArogyaDatabase
import com.mindmatrix.arogyaNidhi.data.local.HospitalDao
import com.mindmatrix.arogyaNidhi.data.local.SchemeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ArogyaDatabase =
        Room.databaseBuilder(context, ArogyaDatabase::class.java, "arogya_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideSchemeDao(db: ArogyaDatabase): SchemeDao = db.schemeDao()

    @Provides
    fun provideHospitalDao(db: ArogyaDatabase): HospitalDao = db.hospitalDao()

    @Provides
    @Singleton
    fun provideGeminiModel(): GenerativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY
    )
}
