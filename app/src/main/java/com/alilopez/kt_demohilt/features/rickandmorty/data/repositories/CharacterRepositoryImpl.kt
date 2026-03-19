package com.alilopez.kt_demohilt.features.rickandmorty.data.repositories

import com.alilopez.kt_demohilt.features.rickandmorty.data.datasources.remote.api.ApiRickAndMorty
import com.alilopez.kt_demohilt.features.rickandmorty.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.rickandmorty.domain.entities.Character
import com.alilopez.kt_demohilt.features.rickandmorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: ApiRickAndMorty
) : CharacterRepository {
    override suspend fun getCharacters(): List<Character> {
        return api.getCharacters().results.map { it.toDomain() }
    }
}