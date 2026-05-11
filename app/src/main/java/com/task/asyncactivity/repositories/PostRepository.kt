package com.task.asyncactivity.repositories

import com.task.asyncactivity.models.Post
import com.task.asyncactivity.services.PostsApi

interface PostRepository {
    suspend fun getPosts() : List<Post>
}