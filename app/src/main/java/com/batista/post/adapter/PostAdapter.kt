package com.batista.post.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import com.batista.post.R
import com.batista.post.model.Post
class PostAdapter (private val listaPosts: List<Post>) : RecyclerView.Adapter<PostAdapter.PostViewHolder>(){
    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitulo: TextView = itemView.findViewById(R.id.tvItemTitulo)
        val tvAutor: TextView = itemView.findViewById(R.id.tvItemAutor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = listaPosts[position]
        holder.tvTitulo.text = post.titulo
        holder.tvAutor.text = post.autor
    }

    override fun getItemCount(): Int = listaPosts.size
}