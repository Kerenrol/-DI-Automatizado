package com.alilopez.kt_demohilt.features.rickandmorty.domain.usecases

import com.alilopez.kt_demohilt.features.rickandmorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke() = repository.getCharacters()
}