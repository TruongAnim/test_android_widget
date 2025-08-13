package com.truonganim.test.widget.base

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.truonganim.test.widget.BuildConfig

abstract class BaseCustomWidget : AppWidgetProvider(), ICustomWidget {

    override val componentName: ComponentName by lazy {
        ComponentName(BuildConfig.APPLICATION_ID, this::class.java.name)
    }

    /**
     * Create the widget view. Override this to provide custom view creation logic.
     */
    protected open fun createWidgetView(context: Context): View {
        return LayoutInflater.from(context).inflate(layoutResourceId, null)
    }

    /**
     * Default implementation for widget creation
     */
    override fun onWidgetCreated(context: Context, view: View) {
        // Default implementation - can be overridden
    }

    /**
     * Default implementation for widget updates
     */
    override fun onWidgetUpdate(context: Context, view: View) {
        // Default implementation - can be overridden
    }

    /**
     * Default implementation for widget destruction
     */
    override fun onWidgetDestroyed(context: Context, view: View) {
        // Default implementation - can be overridden
    }

    // AppWidgetProvider methods
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        // Handle standard widget updates if needed
        // Most custom widgets won't need this as they use custom views
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        // Called when the first instance of this widget is added
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        // Called when the last instance of this widget is removed
    }
}
