package com.example.pruebaluismontes.di

import android.content.Context
import androidx.room.Room
import com.example.pruebaluismontes.data.local.AppDatabase
import com.example.pruebaluismontes.data.local.dao.FavoriteCharacterDao
import com.example.pruebaluismontes.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "rick_and_morty.db"
        )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    @Provides
    fun provideFavoriteCharacterDao(database: AppDatabase ): FavoriteCharacterDao {
        return database.favoriteCharacterDao()
    }
    @Provides
    fun provideUserDao(database: AppDatabase ): UserDao {
        return database.userDao()
    }
}