package com.alilopez.kt_demohilt.features.rickandmorty.data.di

import com.alilopez.kt_demohilt.features.rickandmorty.data.repositories.CharacterRepositoryImpl
import com.alilopez.kt_demohilt.features.rickandmorty.domain.repositories.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindCharacterRepository(impl: CharacterRepositoryImpl): CharacterRepository
}