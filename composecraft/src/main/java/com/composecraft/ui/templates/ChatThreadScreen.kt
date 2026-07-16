package com.composecraft.ui.templates

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.composecraft.ui.chat.ChatBubble
import com.composecraft.ui.chat.DateSeparator
import com.composecraft.ui.chat.MessageInputBar
import com.composecraft.ui.chat.TypingIndicator
import com.composecraft.ui.theme.ComposeCraftTheme

data class ChatMessage(val text: String, val isMine: Boolean, val time: String)

fun defaultChatMessages() = listOf(
    ChatMessage("Hey! Did you see the new templates?", false, "10:02 AM"),
    ChatMessage("Yes — ChatThreadScreen is perfect.", true, "10:03 AM"),
    ChatMessage("Finance dashboard looks great too.", false, "10:04 AM"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatThreadScreen(
    contactName: String = "Alex Morgan",
    messages: List<ChatMessage> = defaultChatMessages(),
    modifier: Modifier = Modifier,
) {
    var showTyping by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(contactName) },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back")
                    }
                },
            )
        },
        bottomBar = {
            MessageInputBar(onSend = { showTyping = false })
        },
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            item { DateSeparator("Today") }
            items(messages) { msg ->
                ChatBubble(message = msg.text, isSent = msg.isMine, timestamp = msg.time)
            }
            if (showTyping) item { TypingIndicator() }
        }
    }
}

@Preview
@Composable
private fun ChatThreadScreenPreview() = ComposeCraftTheme { ChatThreadScreen() }
