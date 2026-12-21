package top.xing2387.mihotier.core.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import top.xing2387.mihotier.core.config.NetworkSettings

data class WifiStatus(
    val isWifiConnected: Boolean = false,
    val ssid: String? = null,
    val hasLocationPermission: Boolean = false,
    val hasBackgroundLocationPermission: Boolean = false,
    val isLocationServiceEnabled: Boolean = true
)

/**
 * Helper to inspect the active Wi-Fi connection and match configured direct-bypass SSIDs.
 */
object WifiNetworkDetector {

    fun hasLocationPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun hasBackgroundLocationPermission(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return true
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_BACKGROUND_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun isLocationEnabled(context: Context): Boolean {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager ?: return false
        return LocationManagerCompat.isLocationEnabled(lm)
    }

    fun normalizeSsid(raw: String?): String? {
        if (raw.isNullOrBlank()) return null
        val unquoted = if (raw.length >= 2 && raw.startsWith("\"") && raw.endsWith("\"")) {
            raw.substring(1, raw.length - 1)
        } else {
            raw
        }
        val trimmed = unquoted.trim()
        if (trimmed.isEmpty()) return null
        if (trimmed.equals("<unknown ssid>", ignoreCase = true)) return null
        if (trimmed.equals("0x", ignoreCase = true)) return null
        return trimmed
    }

    @Suppress("DEPRECATION")
    fun getCurrentWifiStatus(context: Context, callbackWifiInfo: WifiInfo? = null): WifiStatus {
        val hasFine = hasLocationPermission(context)
        val hasBg = hasBackgroundLocationPermission(context)
        val locEnabled = isLocationEnabled(context)

        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        var wifiConnected = false
        var detectedSsid: String? = null

        if (cm != null) {
            val wifiCapsList = cm.allNetworks.mapNotNull { network ->
                val caps = cm.getNetworkCapabilities(network) ?: return@mapNotNull null
                if (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) caps else null
            }
            if (wifiCapsList.isNotEmpty()) {
                wifiConnected = true
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    for (caps in wifiCapsList) {
                        val info = caps.transportInfo as? WifiInfo
                        val candidate = normalizeSsid(info?.ssid)
                        if (candidate != null) {
                            detectedSsid = candidate
                            break
                        }
                    }
                }
            }
        }

        if (detectedSsid == null && callbackWifiInfo != null) {
            detectedSsid = normalizeSsid(callbackWifiInfo.ssid)
            if (detectedSsid != null) {
                wifiConnected = true
            }
        }

        if (detectedSsid == null) {
            try {
                val wm = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
                val info = wm?.connectionInfo
                if (info != null && (wifiConnected || info.networkId != -1)) {
                    wifiConnected = true
                    detectedSsid = normalizeSsid(info.ssid)
                }
            } catch (_: Exception) {
            }
        }

        return WifiStatus(
            isWifiConnected = wifiConnected,
            ssid = detectedSsid,
            hasLocationPermission = hasFine,
            hasBackgroundLocationPermission = hasBg,
            isLocationServiceEnabled = locEnabled
        )
    }

    fun matchesBypassRule(ssid: String?, settings: NetworkSettings): Boolean {
        if (!settings.wifiDirectBypassEnabled) return false
        val current = ssid?.trim() ?: return false
        if (current.isEmpty() || settings.wifiDirectSsids.isEmpty()) return false
        return settings.wifiDirectSsids.any { it.trim() == current }
    }
}
