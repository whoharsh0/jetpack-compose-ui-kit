package com.composecraft.core.geo

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

data class GeoPoint(val latitude: Double, val longitude: Double)

object GeoUtilities {
    private const val EARTH_RADIUS_KM = 6371.0

    fun distanceKm(from: GeoPoint, to: GeoPoint): Double {
        val dLat = Math.toRadians(to.latitude - from.latitude)
        val dLon = Math.toRadians(to.longitude - from.longitude)
        val a = sin(dLat / 2).pow(2) +
            cos(Math.toRadians(from.latitude)) * cos(Math.toRadians(to.latitude)) * sin(dLon / 2).pow(2)
        return EARTH_RADIUS_KM * 2 * atan2(sqrt(a), sqrt(1 - a))
    }

    fun isValidLatitude(lat: Double): Boolean = lat in -90.0..90.0
    fun isValidLongitude(lon: Double): Boolean = lon in -180.0..180.0
    fun isValidCoordinate(lat: Double, lon: Double): Boolean = isValidLatitude(lat) && isValidLongitude(lon)

    fun formatCoordinate(lat: Double, lon: Double, decimals: Int = 4): String =
        "%.${decimals}f, %.${decimals}f".format(lat, lon)

    fun bearingDegrees(from: GeoPoint, to: GeoPoint): Double {
        val dLon = Math.toRadians(to.longitude - from.longitude)
        val lat1 = Math.toRadians(from.latitude)
        val lat2 = Math.toRadians(to.latitude)
        val y = sin(dLon) * cos(lat2)
        val x = cos(lat1) * sin(lat2) - sin(lat1) * cos(lat2) * cos(dLon)
        return (Math.toDegrees(atan2(y, x)) + 360) % 360
    }
}
