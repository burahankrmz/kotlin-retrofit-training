package com.task.asyncactivity.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.task.asyncactivity.constants.NetworkConstants
import com.task.asyncactivity.models.Post
import com.task.asyncactivity.repositories.PostRepositoryImpl
import com.task.asyncactivity.services.ApiClient
import com.task.asyncactivity.services.PostsApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.getValue
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

sealed interface UiState{
    data class Success(val name: String, val surname: String, val posts: List<Post> = emptyList()) : UiState
    data class Error(val message: String) : UiState
    data object Loading : UiState
}

class AsyncViewModel : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    private val apiClient = ApiClient(NetworkConstants.BASE_URL)
    private val postApi = apiClient.createService<PostsApi>(PostsApi::class.java)
    private val postRepository = PostRepositoryImpl(postApi)

    init {
        loadUser()
    }

    fun loadUser() {
        viewModelScope.launch {
            _state.value = UiState.Loading

            delay(5000)

            _state.value = UiState.Success(
                name = "Bugrahan",
                surname = "Kirmizi"
            )

            delay(1000)

            val posts = postRepository.getPosts()

            _state.update { currentState->
                when (currentState) {
                    is UiState.Success -> {
                        currentState.copy(
                            posts = posts
                        )
                    }

                    else -> currentState
                }
            }

            updateSurname("Kirmizi2")
        }
    }

    fun updateSurname(newSurname: String) {
        _state.update { currentState ->
            when (currentState) {
                is UiState.Success -> {
                    currentState.copy(
                        surname = newSurname
                    )
                }

                else -> currentState
            }
        }
    }
}