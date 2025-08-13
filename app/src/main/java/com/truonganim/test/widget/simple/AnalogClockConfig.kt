package com.truonganim.test.widget.simple

import androidx.annotation.DrawableRes
import com.truonganim.test.widget.R

/**
 * Configuration for analog clock appearance
 */
data class AnalogClockConfig(
    /**
     * Background image resource ID
     */
    @DrawableRes val backgroundResId: Int,
    
    /**
     * Hour hand image resource ID
     */
    @DrawableRes val hourHandResId: Int,
    
    /**
     * Minute hand image resource ID
     */
    @DrawableRes val minuteHandResId: Int,
    
    /**
     * Second hand image resource ID
     */
    @DrawableRes val secondHandResId: Int,
    
    /**
     * Center dot image resource ID (optional)
     */
    @DrawableRes val centerDotResId: Int? = null,
    
    /**
     * Clock style name for identification
     */
    val styleName: String = "Default"
) {
    companion object {
        /**
         * Classic analog clock style
         */
        fun classic() = AnalogClockConfig(
            backgroundResId = R.drawable.classic_clock_background,
            hourHandResId = R.drawable.classic_hour_hand,
            minuteHandResId = R.drawable.classic_minute_hand,
            secondHandResId = R.drawable.classic_second_hand,
            centerDotResId = R.drawable.classic_center_dot,
            styleName = "Classic"
        )
        
        /**
         * Modern analog clock style
         */
        fun modern() = AnalogClockConfig(
            backgroundResId = R.drawable.modern_clock_background,
            hourHandResId = R.drawable.modern_hour_hand,
            minuteHandResId = R.drawable.modern_minute_hand,
            secondHandResId = R.drawable.modern_second_hand,
            centerDotResId = R.drawable.modern_center_dot,
            styleName = "Modern"
        )
        
        /**
         * Minimal analog clock style
         */
        fun minimal() = AnalogClockConfig(
            backgroundResId = R.drawable.minimal_clock_background,
            hourHandResId = R.drawable.minimal_hour_hand,
            minuteHandResId = R.drawable.minimal_minute_hand,
            secondHandResId = R.drawable.minimal_second_hand,
            styleName = "Minimal"
        )
    }
}
