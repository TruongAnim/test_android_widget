package com.truonganim.test.widget.base

import android.appwidget.AppWidgetProviderInfo
import com.truonganim.test.widget.categories.WidgetCategory

data class CustomWidgetInfo(
    /**
     * Unique identifier for this widget
     */
    val id: String,

    /**
     * Display name for the widget
     */
    val name: String,

    /**
     * Description of what this widget does
     */
    val description: String,

    /**
     * Category this widget belongs to
     */
    val category: WidgetCategory,

    /**
     * Icon resource ID for the widget
     */
    val iconResId: Int,

    /**
     * Preview image resource ID
     */
    val previewImageResId: Int,

    /**
     * Default width in grid cells
     */
    val spanX: Int = 2,

    /**
     * Default height in grid cells
     */
    val spanY: Int = 1,

    /**
     * Minimum width in grid cells
     */
    val minSpanX: Int = 1,

    /**
     * Minimum height in grid cells
     */
    val minSpanY: Int = 1,

    /**
     * Resize mode for the widget
     */
    val resizeMode: Int = AppWidgetProviderInfo.RESIZE_HORIZONTAL or AppWidgetProviderInfo.RESIZE_VERTICAL,

    /**
     * Whether this widget is enabled
     */
    val isEnabled: Boolean = true,

    /**
     * Whether this widget should be hidden from picker
     */
    val hideFromPicker: Boolean = true
)
