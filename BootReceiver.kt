
package az.uniz.ai

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.Manifest
import android.util.Log

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {

        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) {
            return
        }

        if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED) {
            Log.e("UNI-Z-AI", "Mikrofon icazəsi yoxdur")
            return
        }

        val serviceIntent = Intent(
            context,
            WakeWordService::class.java
        ).apply {
            action = WakeWordService.ACTION_START
        }

        try {
            context.startForegroundService(serviceIntent)
        } catch (e: Exception) {
            Log.e("UNI-Z-AI", "Xidmət başladılmadı", e)
        }
    }
}
