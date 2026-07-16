package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.layout.AvatarBadge
import com.composecraft.ui.theme.ComposeCraftTheme

data class FeedPost(val author: String, val handle: String, val body: String, val likes: Int)

fun defaultFeedPosts() = listOf(
    FeedPost("Alex Morgan", "@alex", "ComposeCraft v3 is live — 180 utilities and counting.", 128),
    FeedPost("Dev Studio", "@devstudio", "New social feed template dropped.", 42),
    FeedPost("UI Weekly", "@uiweekly", "100 theme presets in one library. Wild.", 89),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SocialFeedScreen(
    posts: List<FeedPost> = defaultFeedPosts(),
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Feed") }) },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(posts) { post ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            AvatarBadge(initials = post.author.take(2), size = 40.dp)
                            Column {
                                Text(post.author, fontWeight = FontWeight.SemiBold)
                                Text(post.handle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text(post.body, style = MaterialTheme.typography.bodyLarge)
                        Row {
                            IconButton(onClick = {}) { Icon(Icons.Rounded.FavoriteBorder, "${post.likes} likes") }
                            Text("${post.likes}", modifier = Modifier.align(Alignment.CenterVertically))
                            IconButton(onClick = {}) { Icon(Icons.Rounded.Share, "Share") }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun SocialFeedScreenPreview() = ComposeCraftTheme { SocialFeedScreen() }
