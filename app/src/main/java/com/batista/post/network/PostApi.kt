package com.batista.post.network

import com.batista.post.model.DummyJsonResponse
import retrofit2.Response
import retrofit2.http.GET

interface PostApi {
    @GET("posts")
    suspend fun getPosts(): Response<DummyJsonResponse>
}
