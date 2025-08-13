package com.truonganim.test.widget.simple

import android.appwidget.AppWidgetManager
import android.content.Context
import android.view.View
import android.widget.RemoteViews
import com.truonganim.test.widget.R
import com.truonganim.test.widget.base.BaseCustomWidget
import com.truonganim.test.widget.base.CustomWidgetInfo
import com.truonganim.test.widget.categories.WidgetCategory
import com.truonganim.test.widget.service.AnalogClockUpdateService

/**
 * Base class for all analog clock widgets
 * Subclasses only need to provide clockConfig and widgetInfo
 */
abstract class BaseAnalogClockWidget : BaseCustomWidget() {

    /**
     * Clock configuration defining the appearance
     */
    abstract val clockConfig: AnalogClockConfig

    /**
     * Layout for system widgets (RemoteViews compatible)
     */
    override val layoutResourceId = R.layout.remote_analog_clock_widget

    /**
     * Layout for in-app usage
     */
    protected val inAppLayoutResourceId = R.layout.configurable_analog_clock_widget

    /**
     * Override to use in-app layout for custom widget views
     */
    override fun createWidgetView(context: Context): View {
        return android.view.LayoutInflater.from(context).inflate(inAppLayoutResourceId, null)
    }

    override fun onWidgetCreated(context: Context, view: View) {
        super.onWidgetCreated(context, view)
        setupClockView(view)
        startClockUpdates(view)
    }

    override fun onWidgetUpdate(context: Context, view: View) {
        super.onWidgetUpdate(context, view)
        setupClockView(view)
        startClockUpdates(view)
    }

    /**
     * Setup the clock view with the configuration
     * This is for in-app usage only, system widgets use onUpdate()
     */
    private fun setupClockView(view: View) {
        if (view is ConfigurableAnalogClockView) {
            view.setClockConfig(clockConfig)
        } else {
            // For system widgets, we need to manually set up the ImageViews
            setupRemoteClockView(view)
        }
    }

    /**
     * Setup remote clock view for system widgets
     */
    private fun setupRemoteClockView(view: View) {
        try {
            val backgroundView = view.findViewById<android.widget.ImageView>(R.id.clock_background)
            val hourHandView = view.findViewById<android.widget.ImageView>(R.id.hour_hand)
            val minuteHandView = view.findViewById<android.widget.ImageView>(R.id.minute_hand)
            val secondHandView = view.findViewById<android.widget.ImageView>(R.id.second_hand)
            val centerDotView = view.findViewById<android.widget.ImageView>(R.id.center_dot)

            backgroundView?.setImageResource(clockConfig.backgroundResId)
            hourHandView?.setImageResource(clockConfig.hourHandResId)
            minuteHandView?.setImageResource(clockConfig.minuteHandResId)
            secondHandView?.setImageResource(clockConfig.secondHandResId)

            clockConfig.centerDotResId?.let { centerDotRes ->
                centerDotView?.setImageResource(centerDotRes)
                centerDotView?.visibility = View.VISIBLE
            } ?: run {
                centerDotView?.visibility = View.GONE
            }
        } catch (e: Exception) {
            android.util.Log.e("BaseAnalogClockWidget", "Error setting up remote clock view", e)
        }
    }

    /**
     * Start clock updates for in-app views
     */
    private fun startClockUpdates(view: View) {
        if (view !is ConfigurableAnalogClockView) {
            // For regular ImageViews, we need to handle updates manually
            val handler = android.os.Handler(android.os.Looper.getMainLooper())
            val updateRunnable = object : Runnable {
                override fun run() {
                    updateInAppClockHands(view)
                    handler.postDelayed(this, 1000)
                }
            }
            handler.post(updateRunnable)
        }
    }

    /**
     * Update clock hands for in-app ImageViews
     */
    private fun updateInAppClockHands(view: View) {
        try {
            val calendar = java.util.Calendar.getInstance()
            val hour = calendar.get(java.util.Calendar.HOUR)
            val minute = calendar.get(java.util.Calendar.MINUTE)
            val second = calendar.get(java.util.Calendar.SECOND)

            val hourAngle = (hour + minute / 60f) * 30f
            val minuteAngle = minute * 6f
            val secondAngle = second * 6f

            view.findViewById<android.widget.ImageView>(R.id.hour_hand)?.rotation = hourAngle
            view.findViewById<android.widget.ImageView>(R.id.minute_hand)?.rotation = minuteAngle
            view.findViewById<android.widget.ImageView>(R.id.second_hand)?.rotation = secondAngle
        } catch (e: Exception) {
            android.util.Log.e("BaseAnalogClockWidget", "Error updating in-app clock hands", e)
        }
    }

    /**
     * Override for AppWidget support - update widget using RemoteViews
     */
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    /**
     * Update app widget using RemoteViews
     */
    private fun updateAppWidget(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int
    ) {
        try {
            // Create RemoteViews for the widget layout
            val views = RemoteViews(context.packageName, layoutResourceId)

            // Set the clock configuration resources
            views.setImageViewResource(R.id.clock_background, clockConfig.backgroundResId)
            views.setImageViewResource(R.id.hour_hand, clockConfig.hourHandResId)
            views.setImageViewResource(R.id.minute_hand, clockConfig.minuteHandResId)
            views.setImageViewResource(R.id.second_hand, clockConfig.secondHandResId)

            clockConfig.centerDotResId?.let { centerDotRes ->
                views.setImageViewResource(R.id.center_dot, centerDotRes)
                views.setViewVisibility(R.id.center_dot, View.VISIBLE)
            } ?: run {
                views.setViewVisibility(R.id.center_dot, View.GONE)
            }

            // Update clock hands rotation
            updateClockHandsRotation(views)

            // Update the widget
            appWidgetManager.updateAppWidget(appWidgetId, views)

            android.util.Log.d("BaseAnalogClockWidget", "Updated widget $appWidgetId with config: ${clockConfig.styleName}")

        } catch (e: Exception) {
            android.util.Log.e("BaseAnalogClockWidget", "Error updating widget $appWidgetId", e)
        }
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        // Start the update service when first widget is added
        AnalogClockUpdateService.start(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        // Stop the update service when last widget is removed
        AnalogClockUpdateService.stop(context)
    }

    /**
     * Update clock hands rotation in RemoteViews
     */
    private fun updateClockHandsRotation(views: RemoteViews) {
        val calendar = java.util.Calendar.getInstance()
        val hour = calendar.get(java.util.Calendar.HOUR)
        val minute = calendar.get(java.util.Calendar.MINUTE)
        val second = calendar.get(java.util.Calendar.SECOND)

        // Calculate rotation angles
        val hourAngle = (hour + minute / 60f) * 30f
        val minuteAngle = minute * 6f
        val secondAngle = second * 6f

        // Apply rotations to RemoteViews
        views.setFloat(R.id.hour_hand, "setRotation", hourAngle)
        views.setFloat(R.id.minute_hand, "setRotation", minuteAngle)
        views.setFloat(R.id.second_hand, "setRotation", secondAngle)
    }

    /**
     * Helper method to create widget info for analog clocks
     */
    protected fun createAnalogClockWidgetInfo(
        id: String,
        name: String,
        description: String,
        spanX: Int = 2,
        spanY: Int = 2
    ) = CustomWidgetInfo(
        id = id,
        name = name,
        description = description,
        category = WidgetCategory.ANALOG_CLOCK,
        iconResId = R.drawable.dummy_widget_icon,
        previewImageResId = R.drawable.dummy_widget_icon,
        spanX = spanX,
        spanY = spanY,
        minSpanX = 2,
        minSpanY = 2,
    )
}
