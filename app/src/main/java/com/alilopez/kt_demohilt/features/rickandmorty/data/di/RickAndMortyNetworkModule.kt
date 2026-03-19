package com.alilopez.kt_demohilt.features.rickandmorty.data.di

import com.alilopez.kt_demohilt.core.di.RickAndMortyRetrofit
import com.alilopez.kt_demohilt.features.rickandmorty.data.datasources.remote.api.ApiRickAndMorty
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object RickAndMortyNetworkModule {
    @Provides
    @Singleton
    fun provideRickAndMortyApi(@RickAndMortyRetrofit retrofit: Retrofit): ApiRickAndMorty {
        return retrofit.create(ApiRickAndMorty::class.java)
    }
}