package live.shahin

import android.appwidget.AppWidgetManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import live.shahin.helper.InternetHelper.isInternetAvailable

class InternetReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (context.isInternetAvailable()) {
            updateWidget(context)
        }
    }

    private fun updateWidget(context: Context) {
        val intent = Intent(context, MyWidgetProvider::class.java)
        intent.action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
        context.sendBroadcast(intent)
    }
}
