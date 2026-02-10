package com.fajar.instagramclone.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fajar.instagramclone.data.api.InstagramApi
import com.fajar.instagramclone.data.model.InstagramPost
import com.fajar.instagramclone.data.model.LocalMedia
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor(private val api: InstagramApi) : ViewModel() {
    private val _posts = MutableStateFlow<List<InstagramPost>>(emptyList())
    val posts: StateFlow<List<InstagramPost>> = _posts

    init { fetchPosts() }

    private fun fetchPosts() {
        viewModelScope.launch {
            try {
                val response = api.getContents()
                val mapped = response.data.contents.mapIndexed { index, post ->
                    val mediaList = when (index % 4) {
                        0 -> listOf(LocalMedia("video", "video_post_1"))
                        1 -> listOf(LocalMedia("image", "img_post_1"))
                        2 -> listOf(LocalMedia("video", "video_post_2"))
                        else -> listOf(LocalMedia("image", "img_post_2"))
                    }
                    post.copy(localMedia = mediaList)
                }
                _posts.value = mapped
            } catch (e: Exception) { e.printStackTrace() }
        }
    }
}