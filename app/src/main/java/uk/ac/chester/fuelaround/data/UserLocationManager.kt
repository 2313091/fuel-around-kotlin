package uk.ac.chester.fuelaround.data

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import androidx.core.content.ContextCompat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserLocationManager {

    private val _location = MutableStateFlow<Location?>(null)
    val location: StateFlow<Location?> = _location.asStateFlow()

    private lateinit var manager: LocationManager

    private val listener = LocationListener { location -> _location.value = location }

    private fun hasFineLocationPermission(context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    private fun canUseProvider(provider: String, context: Context): Boolean {
        return !(provider == LocationManager.GPS_PROVIDER &&
                !hasFineLocationPermission(context))
    }

    private fun isRecent(location: Location): Boolean {
        return System.currentTimeMillis() - location.time < 5 * 60 * 1000
    }
}
