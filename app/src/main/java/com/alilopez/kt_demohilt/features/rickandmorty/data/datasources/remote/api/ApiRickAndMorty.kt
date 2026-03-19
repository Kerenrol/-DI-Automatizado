package com.alilopez.kt_demohilt.features.rickandmorty.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.rickandmorty.data.datasources.remote.models.CharacterListDto
import retrofit2.http.GET

interface ApiRickAndMorty {
    @GET("character")
    suspend fun getCharacters(): CharacterListDto
}