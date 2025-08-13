package com.truonganim.test.widget.service

import android.app.Service
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.widget.RemoteViews
import com.truonganim.test.widget.R
import com.truonganim.test.widget.simple.ClassicAnalogClockWidget
import com.truonganim.test.widget.simple.MinimalAnalogClockWidget
import com.truonganim.test.widget.simple.ModernAnalogClockWidget
import java.util.*

/**
 * Service to update analog clock widgets every second
 */
class AnalogClockUpdateService : Service() {

    private val handler = Handler(Looper.getMainLooper())
    private var updateRunnable: Runnable? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startUpdatingClocks()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        stopUpdatingClocks()
    }

    private fun startUpdatingClocks() {
        updateRunnable = object : Runnable {
            override fun run() {
                updateAllAnalogClocks()
                handler.postDelayed(this, 1000) // Update every second
            }
        }
        handler.post(updateRunnable!!)
    }

    private fun stopUpdatingClocks() {
        updateRunnable?.let { handler.removeCallbacks(it) }
    }

    private fun updateAllAnalogClocks() {
        val appWidgetManager = AppWidgetManager.getInstance(this)
        
        // Update all analog clock widgets
        updateWidgetType(appWidgetManager, ClassicAnalogClockWidget::class.java)
        updateWidgetType(appWidgetManager, ModernAnalogClockWidget::class.java)
        updateWidgetType(appWidgetManager, MinimalAnalogClockWidget::class.java)
    }

    private fun updateWidgetType(appWidgetManager: AppWidgetManager, widgetClass: Class<*>) {
        val componentName = ComponentName(this, widgetClass)
        val appWidgetIds = appWidgetManager.getAppWidgetIds(componentName)
        
        for (appWidgetId in appWidgetIds) {
            updateClockWidget(appWidgetManager, appWidgetId)
        }
    }

    private fun updateClockWidget(appWidgetManager: AppWidgetManager, appWidgetId: Int) {
        val views = RemoteViews(packageName, R.layout.remote_analog_clock_widget)
        
        // Calculate current time angles
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        val second = calendar.get(Calendar.SECOND)
        
        val hourAngle = (hour + minute / 60f) * 30f
        val minuteAngle = minute * 6f
        val secondAngle = second * 6f
        
        // Apply rotations
        views.setFloat(R.id.hour_hand, "setRotation", hourAngle)
        views.setFloat(R.id.minute_hand, "setRotation", minuteAngle)
        views.setFloat(R.id.second_hand, "setRotation", secondAngle)
        
        appWidgetManager.updateAppWidget(appWidgetId, views)
    }

    companion object {
        fun start(context: Context) {
            val intent = Intent(context, AnalogClockUpdateService::class.java)
            context.startService(intent)
        }

        fun stop(context: Context) {
            val intent = Intent(context, AnalogClockUpdateService::class.java)
            context.stopService(intent)
        }
    }
}
