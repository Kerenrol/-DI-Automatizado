package com.alilopez.kt_demohilt.features.jsonplaceholder.data.repositories

import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.repositories.PostsRepository
import javax.inject.Inject

class PostsRepositoryImpl @Inject constructor(
    private val api: JsonPlaceHolderApi
) : PostsRepository {

    override suspend fun getPosts(): List<Posts> {
        return api.getPosts().map { it.toDomain() }
    }
}