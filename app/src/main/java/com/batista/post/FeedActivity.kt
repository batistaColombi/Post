package com.batista.post

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.batista.post.adapter.PostAdapter
import com.batista.post.viewmodel.PostViewModel

class FeedActivity : AppCompatActivity() {
    private val viewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        val rvPosts = findViewById<RecyclerView>(R.id.rvPosts)
        rvPosts.layoutManager = LinearLayoutManager(this)

        viewModel.posts.observe(this) { listaRecebida ->
            rvPosts.adapter = PostAdapter(listaRecebida)
        }

        viewModel.carregarPosts()
    }
}