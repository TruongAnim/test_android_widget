package com.truonganim.test.widget.categories

import com.truonganim.test.widget.base.CustomWidgetRegistry
import com.truonganim.test.widget.base.ICustomWidget

object WidgetCategoryManager {

    /**
     * Get all available categories
     */
    fun getAllCategories(): List<WidgetCategory> = WidgetCategory.getAllCategories()

    /**
     * Get widgets for a specific category
     */
    fun getCategoryWidgets(category: WidgetCategory): List<ICustomWidget> {
        return CustomWidgetRegistry.getWidgetsByCategory(category)
    }

    /**
     * Get categories that have at least one widget
     */
    fun getCategoriesWithWidgets(): Map<WidgetCategory, List<ICustomWidget>> {
        return WidgetCategory.values().associateWith { category ->
            CustomWidgetRegistry.getWidgetsByCategory(category)
        }.filterValues { it.isNotEmpty() }
    }

    /**
     * Get categories that have enabled widgets
     */
    fun getEnabledCategories(): List<WidgetCategory> {
        return getAllCategories().filter { category ->
            getCategoryWidgets(category).any { it.widgetInfo.isEnabled }
        }
    }

    /**
     * Get widget count for each category
     */
    fun getCategoryWidgetCounts(): Map<WidgetCategory, Int> {
        return WidgetCategory.values().associateWith { category ->
            getCategoryWidgets(category).size
        }
    }

    /**
     * Get enabled widget count for each category
     */
    fun getEnabledCategoryWidgetCounts(): Map<WidgetCategory, Int> {
        return WidgetCategory.values().associateWith { category ->
            getCategoryWidgets(category).count { it.widgetInfo.isEnabled }
        }
    }

    /**
     * Check if a category has any widgets
     */
    fun categoryHasWidgets(category: WidgetCategory): Boolean {
        return getCategoryWidgets(category).isNotEmpty()
    }

    /**
     * Check if a category has any enabled widgets
     */
    fun categoryHasEnabledWidgets(category: WidgetCategory): Boolean {
        return getCategoryWidgets(category).any { it.widgetInfo.isEnabled }
    }

    /**
     * Search widgets within a specific category
     */
    fun searchInCategory(category: WidgetCategory, query: String): List<ICustomWidget> {
        return getCategoryWidgets(category).filter {
            it.widgetInfo.name.contains(query, ignoreCase = true) ||
                    it.widgetInfo.description.contains(query, ignoreCase = true)
        }
    }
}
