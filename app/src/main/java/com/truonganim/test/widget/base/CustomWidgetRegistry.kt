package com.truonganim.test.widget.base

import android.content.ComponentName
import android.util.Log
import com.truonganim.test.widget.categories.WidgetCategory

object CustomWidgetRegistry {
    private const val TAG = "CustomWidgetRegistry"

    private val widgets = mutableMapOf<ComponentName, ICustomWidget>()
    private val layoutMappings = mutableMapOf<ComponentName, Int>()

    /**
     * Register a custom widget
     */
    fun registerWidget(widget: ICustomWidget) {
        try {
            widgets[widget.componentName] = widget
            layoutMappings[widget.componentName] = widget.layoutResourceId
            Log.d(TAG, "Registered widget: ${widget.widgetInfo.name} (${widget.componentName})")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to register widget: ${widget.javaClass.simpleName}", e)
        }
    }

    /**
     * Get widget by component name
     */
    fun getWidget(componentName: ComponentName): ICustomWidget? = widgets[componentName]

    /**
     * Get all registered widgets
     */
    fun getAllWidgets(): List<ICustomWidget> = widgets.values.toList()

    /**
     * Get widgets by category
     */
    fun getWidgetsByCategory(category: WidgetCategory): List<ICustomWidget> {
        return widgets.values.filter { it.widgetInfo.category == category }
    }

    /**
     * Get layout mappings for AILauncherAppWidgetHostView
     */
    fun getLayoutMappings(): Map<ComponentName, Int> = layoutMappings.toMap()

    /**
     * Search widgets by name or description
     */
    fun searchWidgets(query: String): List<ICustomWidget> {
        return widgets.values.filter {
            it.widgetInfo.name.contains(query, ignoreCase = true) ||
                    it.widgetInfo.description.contains(query, ignoreCase = true)
        }
    }

    /**
     * Get enabled widgets only
     */
    fun getEnabledWidgets(): List<ICustomWidget> {
        return widgets.values.filter { it.widgetInfo.isEnabled }
    }

    /**
     * Check if a widget is registered
     */
    fun isWidgetRegistered(componentName: ComponentName): Boolean {
        return widgets.containsKey(componentName)
    }

    /**
     * Get widget count
     */
    fun getWidgetCount(): Int = widgets.size

    /**
     * Clear all registered widgets (for testing)
     */
    fun clear() {
        widgets.clear()
        layoutMappings.clear()
    }
}
