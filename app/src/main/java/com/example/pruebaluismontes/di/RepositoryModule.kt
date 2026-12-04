package com.example.pruebaluismontes.di

import com.example.pruebaluismontes.data.repository.AuthRepositoryImpl
import com.example.pruebaluismontes.data.repository.CharacterRepositoryImpl
import com.example.pruebaluismontes.data.repository.FavoritesRepositoryImpl
import com.example.pruebaluismontes.domain.repository.AuthRepository
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import com.example.pruebaluismontes.domain.repository.FavoritesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCharacterRepository(
        impl: CharacterRepositoryImpl
    ): CharacterRepository

    @Binds
    @Singleton
    abstract fun bindFavoritesRepository(
        impl: FavoritesRepositoryImpl
    ): FavoritesRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}