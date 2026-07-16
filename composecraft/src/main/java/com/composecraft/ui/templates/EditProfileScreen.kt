package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.PrimaryGradientButton
import com.composecraft.ui.inputs.MultilineTextField
import com.composecraft.ui.inputs.LabeledTextField
import com.composecraft.ui.layout.AvatarBadge
import com.composecraft.ui.theme.ComposeCraftTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    modifier: Modifier = Modifier,
    onSave: (name: String, bio: String) -> Unit = { _, _ -> },
) {
    var name by remember { mutableStateOf("Alex Morgan") }
    var email by remember { mutableStateOf("alex@example.com") }
    var bio by remember { mutableStateOf("Android developer") }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Edit profile") }) },
        bottomBar = {
            PrimaryGradientButton(
                text = "Save changes",
                onClick = { onSave(name, bio) },
                modifier = Modifier.fillMaxWidth().padding(20.dp),
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
        ) {
            AvatarBadge(initials = "AM", showOnlineBadge = false, modifier = Modifier.padding(bottom = 24.dp))
            LabeledTextField(value = name, onValueChange = { name = it }, label = "Name")
            LabeledTextField(value = email, onValueChange = { email = it }, label = "Email", modifier = Modifier.padding(top = 12.dp))
            MultilineTextField(value = bio, onValueChange = { bio = it }, label = "Bio", modifier = Modifier.padding(top = 12.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EditProfileScreenPreview() {
    ComposeCraftTheme { EditProfileScreen() }
}
