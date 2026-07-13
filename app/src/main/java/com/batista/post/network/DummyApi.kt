package com.batista.post.network

import com.batista.post.model.PostResponse
import retrofit2.Response
import retrofit2.http.GET

interface DummyApi {
    @GET("posts")
    suspend fun getPosts(): Response<PostResponse>
}