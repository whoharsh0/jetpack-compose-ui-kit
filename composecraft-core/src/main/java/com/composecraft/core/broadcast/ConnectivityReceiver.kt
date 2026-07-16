package com.composecraft.core.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.core.content.ContextCompat

/**
 * Connectivity change broadcast receiver template.
 * Register in Activity/Fragment or use [ConnectivityMonitor].
 *
 * Add to AndroidManifest.xml:
 * ```xml
 * <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
 * <receiver android:name=".MyReceiver" android:exported="false">
 *     <intent-filter>
 *         <action android:name="android.net.conn.CONNECTIVITY_CHANGE" />
 *     </intent-filter>
 * </receiver>
 * ```
 */
abstract class ConnectivityReceiver : BroadcastReceiver() {
    abstract fun onConnectivityChanged(isConnected: Boolean)

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != ConnectivityManager.CONNECTIVITY_ACTION) return
        onConnectivityChanged(context.isNetworkAvailable())
    }
}

fun Context.isNetworkAvailable(): Boolean {
    val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = cm.activeNetwork ?: return false
    val caps = cm.getNetworkCapabilities(network) ?: return false
    return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}

/** Programmatic registration helper — no manifest entry needed. */
class ConnectivityMonitor(
    private val context: Context,
    private val onChanged: (Boolean) -> Unit,
) {
    private val receiver = object : ConnectivityReceiver() {
        override fun onConnectivityChanged(isConnected: Boolean) = onChanged(isConnected)
    }

    fun register() {
        val filter = IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION)
        ContextCompat.registerReceiver(context, receiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED)
        onChanged(context.isNetworkAvailable())
    }

    fun unregister() {
        try {
            context.unregisterReceiver(receiver)
        } catch (_: IllegalArgumentException) {
            // Already unregistered
        }
    }
}

/**
 * Boot completed receiver template — reschedule alarms, sync, etc.
 *
 * Manifest:
 * ```xml
 * <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />
 * <receiver android:name=".BootReceiver" android:exported="true">
 *     <intent-filter>
 *         <action android:name="android.intent.action.BOOT_COMPLETED" />
 *     </intent-filter>
 * </receiver>
 * ```
 */
abstract class BootCompletedReceiver : BroadcastReceiver() {
    abstract fun onDeviceBootCompleted(context: Context)

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            onDeviceBootCompleted(context)
        }
    }
}
