package com.task.asyncactivity.services

import com.task.asyncactivity.models.Post
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

data class ExampleBodyRequest(
    val postId: String
)

interface PostsApi {
    @GET(value = "posts")
    suspend fun getPosts() : List<Post>

    @POST(value = "post")
    suspend fun getPost(@Body request: ExampleBodyRequest) : Post
}