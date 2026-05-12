package com.siridhanyahub.di

import android.content.Context
import androidx.room.Room
import com.google.ai.client.generativeai.GenerativeModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.siridhanyahub.data.local.AppDatabase
import com.siridhanyahub.data.local.FavoritesDao
import com.siridhanyahub.data.local.UserDao
import com.siridhanyahub.data.repository.*
import com.siridhanyahub.domain.repository.*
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "siridhanya_db"
        ).fallbackToDestructiveMigration() // Allow migration for dev
         .build()
    }

    @Provides
    fun provideFavoritesDao(db: AppDatabase): FavoritesDao = db.favoritesDao()

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    @Singleton
    fun provideAuthRepository(userDao: UserDao): AuthRepository =
        LocalAuthRepositoryImpl(userDao)

    @Provides
    @Singleton
    fun provideGenerativeModel(): GenerativeModel {
        // Mocking for now to avoid crashes if key is missing
        return GenerativeModel(
            modelName = "gemini-pro",
            apiKey = "MOCK_KEY"
        )
    }

    @Provides
    @Singleton
    fun provideMandiRepository(): MandiRepository =
        MandiRepositoryImpl()

    @Provides
    @Singleton
    fun provideAIRepository(model: GenerativeModel): AIRepository =
        AIRepositoryImpl(model)
}
