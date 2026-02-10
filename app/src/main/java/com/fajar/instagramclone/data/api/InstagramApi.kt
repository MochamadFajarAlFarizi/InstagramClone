package com.fajar.instagramclone.data.api

import com.fajar.instagramclone.data.model.BaseResponse
import retrofit2.http.GET

interface InstagramApi {
    @GET("contents")
    suspend fun getContents(): BaseResponse
}