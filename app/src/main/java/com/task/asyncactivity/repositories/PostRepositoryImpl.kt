package com.task.asyncactivity.repositories

import com.task.asyncactivity.models.Post
import com.task.asyncactivity.services.PostsApi

class PostRepositoryImpl(
    private val postsApi: PostsApi
) : PostRepository {
    override suspend fun getPosts(): List<Post> {
        return try {
            postsApi.getPosts()
        } catch (e: Exception) {
            print(e)
            emptyList()
        }
    }

}