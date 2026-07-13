package com.batista.post.repository

import com.batista.post.model.Post
import com.batista.post.network.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): List<Post> {
        val response = RetrofitInstance.api.getPosts()

        if (response.isSuccessful && response.body() != null) {
            val listaDaApi = response.body()!!.posts

            return listaDaApi.map { postApi ->
                Post(postApi.title,
                    "ID do Autor: ${postApi.userId}"
                )
            }
        }

        return emptyList()
    }
}