package com.mindflow.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.mindflow.data.local.datastore.PreferencesRepositoryImpl
import com.mindflow.data.local.db.MindFlowDatabase
import com.mindflow.data.repository.AuthRepositoryImpl
import com.mindflow.data.repository.JournalRepositoryImpl
import com.mindflow.data.repository.MoodRepositoryImpl
import com.mindflow.data.repository.UserProfileRepositoryImpl
import com.mindflow.domain.repository.AuthRepository
import com.mindflow.domain.repository.JournalRepository
import com.mindflow.domain.repository.MoodRepository
import com.mindflow.domain.repository.PreferencesRepository
import com.mindflow.domain.repository.UserProfileRepository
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
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun providePreferencesDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile("mindflow_prefs") },
        )
    }

    @Provides
    @Singleton
    fun providePreferencesRepository(
        dataStore: DataStore<Preferences>,
    ): PreferencesRepository = PreferencesRepositoryImpl(dataStore)

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
    ): MindFlowDatabase {
        return Room.databaseBuilder(context, MindFlowDatabase::class.java, "mindflow.db")
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideJournalDao(db: MindFlowDatabase) = db.journalDao()

    @Provides
    fun provideMoodDao(db: MindFlowDatabase) = db.moodDao()

    @Provides
    fun provideFavoriteAffirmationDao(db: MindFlowDatabase) = db.favoriteAffirmationDao()

    @Provides
    @Singleton
    fun provideAuthRepository(
        auth: FirebaseAuth,
        firestore: FirebaseFirestore,
    ): AuthRepository = AuthRepositoryImpl(auth, firestore)

    @Provides
    @Singleton
    fun provideMoodRepository(
        authRepository: AuthRepository,
        firestore: FirebaseFirestore,
        moodDao: com.mindflow.data.local.db.dao.MoodDao,
    ): MoodRepository = MoodRepositoryImpl(authRepository, firestore, moodDao)

    @Provides
    @Singleton
    fun provideJournalRepository(
        journalDao: com.mindflow.data.local.db.dao.JournalDao,
    ): JournalRepository = JournalRepositoryImpl(journalDao)

    @Provides
    @Singleton
    fun provideUserProfileRepository(
        authRepository: AuthRepository,
        auth: FirebaseAuth,
        firestore: FirebaseFirestore,
    ): UserProfileRepository = UserProfileRepositoryImpl(authRepository, auth, firestore)
}

