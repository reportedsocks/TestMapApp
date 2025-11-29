package com.antsyferov.testmapapp.composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    TopAppBar(
        modifier = modifier,
        title = { Text("Map Viewer") },
        actions = {
            IconButton(
                onClick = onClick
            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = "Add marker",
                )
            }
        }
    )
}