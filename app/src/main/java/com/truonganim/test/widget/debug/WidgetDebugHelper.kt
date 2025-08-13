package com.truonganim.test.widget.debug

import android.content.Context
import android.util.Log
import com.truonganim.test.widget.R
import com.truonganim.test.widget.simple.AnalogClockConfig

object WidgetDebugHelper {
    private const val TAG = "WidgetDebugHelper"
    
    /**
     * Check if all analog clock resources exist
     */
    fun checkAnalogClockResources(context: Context) {
        Log.d(TAG, "=== Checking Analog Clock Resources ===")
        
        // Check classic resources
        checkResourceExists(context, AnalogClockConfig.classic(), "Classic")
        
        // Check modern resources
        checkResourceExists(context, AnalogClockConfig.modern(), "Modern")
        
        // Check minimal resources
        checkResourceExists(context, AnalogClockConfig.minimal(), "Minimal")
        
        // Check layouts
        checkLayoutExists(context, R.layout.remote_analog_clock_widget, "remote_analog_clock_widget")
        checkLayoutExists(context, R.layout.configurable_analog_clock_widget, "configurable_analog_clock_widget")
    }
    
    private fun checkResourceExists(context: Context, config: AnalogClockConfig, styleName: String) {
        Log.d(TAG, "Checking $styleName style resources:")
        
        try {
            context.resources.getDrawable(config.backgroundResId, null)
            Log.d(TAG, "  ✓ Background resource exists")
        } catch (e: Exception) {
            Log.e(TAG, "  ✗ Background resource missing: ${config.backgroundResId}", e)
        }
        
        try {
            context.resources.getDrawable(config.hourHandResId, null)
            Log.d(TAG, "  ✓ Hour hand resource exists")
        } catch (e: Exception) {
            Log.e(TAG, "  ✗ Hour hand resource missing: ${config.hourHandResId}", e)
        }
        
        try {
            context.resources.getDrawable(config.minuteHandResId, null)
            Log.d(TAG, "  ✓ Minute hand resource exists")
        } catch (e: Exception) {
            Log.e(TAG, "  ✗ Minute hand resource missing: ${config.minuteHandResId}", e)
        }
        
        try {
            context.resources.getDrawable(config.secondHandResId, null)
            Log.d(TAG, "  ✓ Second hand resource exists")
        } catch (e: Exception) {
            Log.e(TAG, "  ✗ Second hand resource missing: ${config.secondHandResId}", e)
        }
        
        config.centerDotResId?.let { centerDotRes ->
            try {
                context.resources.getDrawable(centerDotRes, null)
                Log.d(TAG, "  ✓ Center dot resource exists")
            } catch (e: Exception) {
                Log.e(TAG, "  ✗ Center dot resource missing: $centerDotRes", e)
            }
        }
    }
    
    private fun checkLayoutExists(context: Context, layoutResId: Int, layoutName: String) {
        try {
            context.resources.getLayout(layoutResId)
            Log.d(TAG, "✓ Layout $layoutName exists")
        } catch (e: Exception) {
            Log.e(TAG, "✗ Layout $layoutName missing: $layoutResId", e)
        }
    }
}
