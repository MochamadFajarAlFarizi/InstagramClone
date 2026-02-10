package com.fajar.instagramclone.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@Composable
fun ProfileScreen() {
    val context = LocalContext.current


    val profileImgResId = remember {
        context.resources.getIdentifier("img_post_1", "drawable", context.packageName)
    }

    val dummyPosts = remember {
        (1..15).map {
            val num = (it % 2) + 1
            "img_post_$num"
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalArrangement = Arrangement.spacedBy(1.dp),
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {

        item(span = { GridItemSpan(3) }) {
            Column(modifier = Modifier.background(Color.White)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("fajar", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Icon(Icons.Default.Menu, "Menu")
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .border(1.dp, Color.Gray, CircleShape)
                    ) {
                        AsyncImage(
                            model = if (profileImgResId != 0) profileImgResId else null,
                            contentDescription = "Profile",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ProfileStatItem("15", "Posts")
                        ProfileStatItem("1.2k", "Followers")
                        ProfileStatItem("450", "Following")
                    }
                }

                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Fajar", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Informatics Engineering", color = Color.Gray, fontSize = 14.sp)
                    Text("Android Developer", fontSize = 14.sp)
                    Text("Recent Graduate 2025", fontSize = 14.sp, color = Color(0xFF00376B))
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {},
                        modifier = Modifier.weight(1f).height(36.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEFEFEF), contentColor = Color.Black),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("Edit Profile", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = {},
                        modifier = Modifier.weight(1f).height(36.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEFEFEF), contentColor = Color.Black),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("Share Profile", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                var selectedTabIndex by remember { mutableIntStateOf(0) }
                val tabs = listOf(Icons.Default.DateRange, Icons.Outlined.PlayArrow, Icons.Outlined.AccountBox)

                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = Color.White,
                    contentColor = Color.Black,
                    divider = { HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray) }
                ) {
                    tabs.forEachIndexed { index, icon ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            icon = { Icon(icon, null, tint = if (selectedTabIndex == index) Color.Black else Color.Gray) }
                        )
                    }
                }
            }
        }

        items(dummyPosts) { imgName ->
            val resId = remember(imgName) {
                context.resources.getIdentifier(imgName, "drawable", context.packageName)
            }

            Box(
                modifier = Modifier
                    .aspectRatio(1f)
                    .background(Color.LightGray)
            ) {
                AsyncImage(
                    model = if (resId != 0) resId else null,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

@Composable
fun ProfileStatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(text = label, fontSize = 12.sp)
    }
}