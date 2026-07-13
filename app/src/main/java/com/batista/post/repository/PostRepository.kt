package com.batista.post.repository

import com.batista.post.model.Post
import com.batista.post.network.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): List<Post> {
        val response = RetrofitInstance.api.getPosts()

        if (response.isSuccessful && response.body() != null) {
            return response.body()!!.posts.map {
                Post(it.title, "User ID: ${it.userId}")
            }
        }

        return emptyList()
    }
}
