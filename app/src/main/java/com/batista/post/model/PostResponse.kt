package com.batista.post.model

data class PostResponse(
    val posts: List<PostApi>
)

data class PostApi(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)