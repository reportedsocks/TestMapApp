package com.antsyferov.testmapapp.composables

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import cocoapods.GoogleMaps.GMSCameraPosition
import cocoapods.GoogleMaps.GMSMapView
import cocoapods.GoogleMaps.GMSMapViewDelegateProtocol
import cocoapods.GoogleMaps.GMSMarker
import cocoapods.GoogleMaps.animateToCameraPosition
import com.antsyferov.testmapapp.models.Coordinates
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreLocation.CLLocationCoordinate2DMake
import platform.darwin.NSObject


@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun Map(
    modifier: Modifier,
    markers: List<Coordinates>,
    selected: Int,
    onMarkerSelected: (Coordinates) -> Unit,
) {
    val delegate = remember {
        object : NSObject(), GMSMapViewDelegateProtocol {
            override fun mapView(mapView: GMSMapView, didTapMarker: GMSMarker): Boolean {
                val coord = didTapMarker.userData as? Coordinates ?: return false
                onMarkerSelected(coord)
                return false
            }
        }
    }

    UIKitView(
        factory = {
            val mapView =  GMSMapView().apply {
                settings.compassButton = false
                settings.myLocationButton = false
            }

            markers.forEach { coords ->
                GMSMarker().apply {
                    position = CLLocationCoordinate2DMake(coords.lat, coords.lng)
                    map = mapView
                    userData = coords
                }
            }

            mapView.delegate = delegate

            mapView
        },
        modifier = Modifier.fillMaxSize(),
        onRelease = {
            it.clear()
            it.removeFromSuperview()
        },
        update = { mapView ->
            mapView.clear()
            markers.forEach { coord ->
                GMSMarker().apply {
                    position = CLLocationCoordinate2DMake(coord.lat, coord.lng)
                    map = mapView
                    userData = coord
                }
            }

            val selectedCoord = markers.getOrNull(selected)
            selectedCoord?.let {
                val camera = GMSCameraPosition.cameraWithTarget(
                    CLLocationCoordinate2DMake(it.lat, it.lng),
                    6.0f
                )
                mapView.animateToCameraPosition(camera)
            }
        }
    )
}
