package com.fajar.instagramclone.ui.screen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.fajar.instagramclone.data.model.InstagramPost
import com.fajar.instagramclone.ui.component.PostItem

@Composable
fun HomeScreen(posts: List<InstagramPost>) {
    val listState = rememberLazyListState()

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Instagram", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Row {
                Icon(Icons.Outlined.FavoriteBorder, null, Modifier.padding(end = 20.dp).size(26.dp))
                Icon(Icons.Outlined.Send, null, Modifier.size(26.dp))
            }
        }

        LazyColumn(state = listState) {
            item {
                LazyRow(
                    modifier = Modifier.padding(bottom = 10.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item { StoryItem("Your Story", isMe = true, avatarResName = "img_post_1") }

                    items(posts) { post ->
                        val randomAvatar = listOf("img_post_1", "img_post_2").random()
                        StoryItem(post.user, isMe = false, avatarResName = randomAvatar)
                    }
                }
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f), thickness = 0.5.dp)
            }

            itemsIndexed(posts) { index, post ->
                val isVisible by remember {
                    derivedStateOf {
                        listState.layoutInfo.visibleItemsInfo.any { it.index == index + 1 }
                    }
                }
                PostItem(post, isVisible)
            }
        }
    }
}

@Composable
fun StoryItem(name: String, isMe: Boolean, avatarResName: String) {
    val context = LocalContext.current
    val resId = remember(avatarResName) {
        context.resources.getIdentifier(avatarResName, "drawable", context.packageName)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .border(2.dp, if (isMe) Color.LightGray else Color(0xFFE1306C), CircleShape)
                .padding(4.dp)
        ) {
            AsyncImage(
                model = if (resId != 0) resId else null,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = name,
            fontSize = 11.sp,
            maxLines = 1,
            modifier = Modifier.width(70.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            lineHeight = 12.sp
        )
    }
}