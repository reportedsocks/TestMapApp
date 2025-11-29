package com.antsyferov.testmapapp.models

data class MapState(
    val markers: List<Coordinates>,
    val selected: Int,
    val newLatitude: String,
    val newLongitude: String,
    val latError: Boolean = false,
    val lngError: Boolean = false,
) {
    companion object {
        fun initial(): MapState {
            return MapState(
                markers = listOf(
                    Coordinates(lat = 50.0755, lng = 14.4378),
                    Coordinates(lat = 48.8566, lng = 2.3522),
                    Coordinates(lat = 52.5200, lng = 13.4050),
                ),
                selected = 0,
                newLatitude = "0",
                newLongitude = "0",
            )
        }
    }
}
