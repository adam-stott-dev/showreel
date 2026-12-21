package dev.adamstott.showreel.channels

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * Receives `android.media.tv.action.INITIALIZE_PROGRAMS` after install.
 *
 * Milestone 1 will publish the default channel from here. Test it with:
 * `adb shell am broadcast -a android.media.tv.action.INITIALIZE_PROGRAMS -n <package>/dev.adamstott.showreel.channels.RunOnInstallReceiver`
 */
class RunOnInstallReceiver : BroadcastReceiver() {
    override fun onReceive(
        context: Context,
        intent: Intent,
    ) {
        Log.i(TAG, "Received ${intent.action}; default channel publishing not wired up yet")
    }

    private companion object {
        const val TAG = "RunOnInstallReceiver"
    }
}
