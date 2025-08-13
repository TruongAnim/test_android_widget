package com.truonganim.test.widget.categories

import com.truonganim.test.widget.R

/**
 * Categories for organizing custom widgets
 */
enum class WidgetCategory(
    val id: String,
    val displayName: String,
    val iconResId: Int,
) {
    DIGITAL_CLOCK("digital_clock", "Digital Clock", R.drawable.dummy_widget_icon),
    ANALOG_CLOCK("analog_clock", "Analog Clock", R.drawable.dummy_widget_icon),
    WEATHER("weather", "Weather", R.drawable.dummy_widget_icon),
    SYSTEM("system", "System Info", R.drawable.dummy_widget_icon),
    MEDIA("media", "Media", R.drawable.dummy_widget_icon),
    SMARTSPACE("smartspace", "Smart Space", R.drawable.dummy_widget_icon),
    PRODUCTIVITY("productivity", "Productivity", R.drawable.dummy_widget_icon),
    SOCIAL("social", "Social", R.drawable.dummy_widget_icon);

    companion object {
        /**
         * Get category by ID
         */
        fun fromId(id: String): WidgetCategory? = values().find { it.id == id }

        /**
         * Get all available categories
         */
        fun getAllCategories(): List<WidgetCategory> = values().toList()
    }
}
