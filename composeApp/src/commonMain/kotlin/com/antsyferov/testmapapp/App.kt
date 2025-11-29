package com.antsyferov.testmapapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.antsyferov.testmapapp.composables.AddMarkerBottomSheet
import com.antsyferov.testmapapp.composables.AppBar
import com.antsyferov.testmapapp.composables.LocationPage
import com.antsyferov.testmapapp.composables.Map
import com.antsyferov.testmapapp.models.Action
import com.antsyferov.testmapapp.models.MapState
import com.antsyferov.testmapapp.viewmodel.MapViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    MaterialTheme {

        val viewModel: MapViewModel = remember { MapViewModel() }

        val state by viewModel.state.collectAsStateWithLifecycle()

        Body(
            state = state,
            onAction = viewModel::onAction
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Body(
    state: MapState,
    onAction: (Action) -> Unit,
) {
    var showSheet by remember { mutableStateOf(false) }

    if (showSheet) {
        AddMarkerBottomSheet(
            state = state,
            onAction = onAction,
            onHideSheet = { showSheet = false }
        )
    }

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        AppBar(onClick = { showSheet = true })

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Map(
                modifier = Modifier.fillMaxSize(),
                markers = state.markers,
                selected = state.selected,
                onMarkerSelected = { onAction(Action.MarkerSelected(it)) }
            )

            MarkerPager(
                modifier = Modifier.align(Alignment.BottomCenter),
                state = state,
                onAction = onAction
            )
        }
    }
}

@Composable
fun MarkerPager(
    modifier: Modifier = Modifier,
    state: MapState,
    onAction: (Action) -> Unit,
) {
    val pagerState = rememberPagerState(initialPage = state.selected, pageCount = { state.markers.size })

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.targetPage }
            .distinctUntilChanged()
            .collectLatest { onAction(Action.PageSelected(it)) }
    }

    LaunchedEffect(state.selected) {
        pagerState.animateScrollToPage(state.selected)
    }

    HorizontalPager(
        state = pagerState,
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.safeContent)
            .padding(bottom = 16.dp),
        pageContent = { page ->
            val marker = state.markers[page]
            LocationPage(marker)
        },
    )
}