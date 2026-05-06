package com.example.retrofit.data.repository

import com.example.retrofit.data.api.RetrofitInstance

class PostRepository {

    suspend fun getPosts() = RetrofitInstance.api.getPosts()
}