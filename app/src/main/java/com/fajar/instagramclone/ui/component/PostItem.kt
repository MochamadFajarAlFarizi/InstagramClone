package com.fajar.instagramclone.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fajar.instagramclone.data.model.InstagramPost
import kotlin.math.abs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PostItem(post: InstagramPost, isVisible: Boolean) {
    val pagerState = rememberPagerState(pageCount = { post.localMedia.size })
    val context = LocalContext.current

    val avatarResId = remember(post.user) {
        val availableAvatars = listOf("img_post_1", "img_post_2")

        val index = abs(post.user.hashCode()) % availableAvatars.size

        context.resources.getIdentifier(availableAvatars[index], "drawable", context.packageName)
    }

    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = if (avatarResId != 0) avatarResId else null,
                contentDescription = "Avatar",
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
                    .border(1.dp, Color.Gray.copy(alpha = 0.5f), CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = post.user, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().height(400.dp)
        ) { page ->
            val media = post.localMedia[page]

            if (media.type == "video") {
                VideoPlayer(resName = media.resName, isPlaying = isVisible)
            } else {
                val resId = remember(media.resName) {
                    context.resources.getIdentifier(media.resName, "drawable", context.packageName)
                }

                AsyncImage(
                    model = if (resId != 0) resId else com.fajar.instagramclone.R.drawable.ic_launcher_background,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Icon(Icons.Outlined.FavoriteBorder, null, Modifier.size(28.dp))
            Spacer(Modifier.width(16.dp))
            Icon(Icons.Outlined.MailOutline, null, Modifier.size(26.dp))
            Spacer(Modifier.width(16.dp))
            Icon(Icons.Outlined.Send, null, Modifier.size(26.dp))
        }

        Column(modifier = Modifier.padding(horizontal = 12.dp)) {
            Text("1,245 likes", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Row {
                Text(post.user, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Spacer(Modifier.width(6.dp))
                Text(post.deskripsi.ifEmpty { "Enjoying the moment!" }, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}