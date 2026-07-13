package com.batista.post.model

data class DummyJsonResponse(
    val posts: List<DummyPost>
)

data class DummyPost(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)
