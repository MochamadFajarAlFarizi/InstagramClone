package com.fajar.instagramclone.data.model

data class BaseResponse(
    val response_code: String,
    val response_desc: String,
    val data: DataContent
)

data class DataContent(
    val contents: List<InstagramPost>
)

data class InstagramPost(
    val user: String,
    val deskripsi: String,

    val localMedia: List<LocalMedia> = emptyList()
)

data class LocalMedia(
    val type: String,
    val resName: String
)