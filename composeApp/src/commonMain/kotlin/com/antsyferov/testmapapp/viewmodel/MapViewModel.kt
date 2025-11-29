package com.antsyferov.testmapapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antsyferov.testmapapp.models.Action
import com.antsyferov.testmapapp.models.Coordinates
import com.antsyferov.testmapapp.models.MapState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MapViewModel: ViewModel() {

    private val _state: MutableStateFlow<MapState> = MutableStateFlow(MapState.initial())
    val state: StateFlow<MapState> = _state.asStateFlow()

    fun onAction(action: Action) {
        viewModelScope.launch {
            when(action) {
                is Action.MarkerAdded -> onMarkerAdded()
                is Action.PageSelected -> onPageSelected(action.page)
                is Action.MarkerSelected -> onMarkerSelected(action.coordinates)
                is Action.NewLatitude -> onNewLatitude(action.lat)
                is Action.NewLongitude -> onNewLongitude(action.lng)
            }
        }
    }

    private fun onMarkerSelected(coordinates: Coordinates) {
        val selected = state.value.markers.indexOf(coordinates).takeIf { it >= 0  } ?: return
        onPageSelected(selected)
    }

    private fun onPageSelected(page: Int) {
        _state.update {
            it.copy(selected = page)
        }
    }

    private fun onNewLatitude(latString: String) {
        val lat = parseDouble(latString)

        _state.update {
            it.copy(
                newLatitude = latString,
                latError = lat == null || lat !in -90.0..90.0
            )
        }
    }

    private fun onNewLongitude(lngString: String) {
        val lng = parseDouble(lngString)

        _state.update {
            it.copy(
                newLongitude = lngString,
                lngError = lng == null || lng !in -180.0..180.0
            )
        }
    }

    private fun onMarkerAdded() {
        val lng = parseDouble(state.value.newLongitude) ?: return
        val lat = parseDouble(state.value.newLatitude) ?: return
        _state.update {
            it.copy(
                markers = it.markers + Coordinates(lat, lng),
                selected = it.markers.size,
                newLongitude = "0",
                newLatitude = "0",
                lngError = false,
                latError = false,
            )
        }
    }

    // try parsing string into double
    // different locales may use ',' or '.' as decimal or grouping separators so need to normalize first
    private fun parseDouble(value: String): Double? {
        val withDots = value.replace(',', '.')

        val lastDotIndex = withDots.lastIndexOf('.')

        val normalized = if (lastDotIndex == -1) {
            withDots
        } else {
            val before = withDots.substring(0, lastDotIndex).replace(".", "")
            val after = withDots.substring(lastDotIndex + 1)
            "$before.$after"
        }

        return normalized.toDoubleOrNull()
    }


}