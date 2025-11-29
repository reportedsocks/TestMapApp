package com.antsyferov.testmapapp.models

sealed class Action {

    data class PageSelected(val page: Int): Action()

    data class MarkerSelected(val coordinates: Coordinates): Action()

    data object MarkerAdded: Action()

    data class NewLatitude(val lat: String): Action()

    data class NewLongitude(val lng: String): Action()
}