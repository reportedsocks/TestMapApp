package com.antsyferov.testmapapp.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.antsyferov.testmapapp.models.Coordinates

@Composable
expect fun Map(
    modifier: Modifier = Modifier,
    markers: List<Coordinates>,
    selected: Int,
    onMarkerSelected: (Coordinates) -> Unit,
)