package com.truonganim.test.widget.base

import android.content.ComponentName
import android.content.Context
import android.view.View

/**
 * Interface for all custom widgets in the launcher
 */
interface ICustomWidget {
    /**
     * Widget metadata information
     */
    val widgetInfo: CustomWidgetInfo

    /**
     * Component name for this widget
     */
    val componentName: ComponentName

    /**
     * Layout resource ID for this widget
     */
    val layoutResourceId: Int

    /**
     * Called when the widget view is created
     */
    fun onWidgetCreated(context: Context, view: View) {}

    /**
     * Called when the widget needs to update its content
     */
    fun onWidgetUpdate(context: Context, view: View) {}

    /**
     * Called when the widget view is destroyed
     */
    fun onWidgetDestroyed(context: Context, view: View) {}
}
