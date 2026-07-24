package com.example.retrofit.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.data.model.Post
import com.example.retrofit.data.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    val postList = MutableLiveData<List<Post>>()

    private val repository = PostRepository()

    fun fetchPosts() {
        viewModelScope.launch {
            try {
                val response = repository.getPosts()
                if (response.isSuccessful) {
                    postList.postValue(response.body())
                } else {
                    Log.e("PostViewModel", "Fetch posts failed with code: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("PostViewModel", "Exception while fetching posts", e)
            }
        }
    }
}