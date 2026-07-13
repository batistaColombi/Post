package com.batista.post.viewmodel

import androidx.lifecycle.ViewModel
import com.batista.post.repository.PostRepository
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.batista.post.model.Post
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = PostRepository()
    private val _posts = MutableLiveData<List<Post>>()

    val posts: LiveData<List<Post>> = _posts

    fun carregarPosts() {
        viewModelScope.launch {
            val resultado = repository.getPosts()
            _posts.value = resultado
        }
    }
}