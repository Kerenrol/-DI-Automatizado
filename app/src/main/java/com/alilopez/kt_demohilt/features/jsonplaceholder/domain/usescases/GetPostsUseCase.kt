package com.alilopez.kt_demohilt.features.jsonplaceholder.domain.usescases

import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.repositories.PostsRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
        private val repository: PostsRepository
    ) {

        suspend operator fun invoke(): List<Posts> {
            return repository.getPosts()
        }
    }