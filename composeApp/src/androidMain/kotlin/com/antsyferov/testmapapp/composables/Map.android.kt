package com.antsyferov.testmapapp.composables

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.antsyferov.testmapapp.models.Coordinates
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
actual fun Map(
    modifier: Modifier,
    markers: List<Coordinates>,
    selected: Int,
    onMarkerSelected: (Coordinates) -> Unit,
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        MapsInitializer.initialize(context)
    }

    val cameraState = rememberCameraPositionState()

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraState,
        uiSettings = MapUiSettings(
            myLocationButtonEnabled = false,
            zoomControlsEnabled = false,
            mapToolbarEnabled = false,
        )
    ) {
        markers.forEach { coords ->
            Marker(
                state = MarkerState(
                    position = LatLng(coords.lat, coords.lng)
                ),
                onClick = {
                    onMarkerSelected(coords)
                    false
                }
            )
        }
    }

    LaunchedEffect(selected) {
        val coord = markers.getOrNull(selected) ?: return@LaunchedEffect
        val position = LatLng(coord.lat, coord.lng)

        cameraState.animate(
            update = CameraUpdateFactory.newCameraPosition(
                CameraPosition.fromLatLngZoom(position, 6f)
            )
        )
    }
}