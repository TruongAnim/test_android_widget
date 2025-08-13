package com.truonganim.test.widget.simple

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.truonganim.test.widget.R
import java.util.*

/**
 * Configurable analog clock view that can display different clock styles
 * based on provided AnalogClockConfig
 */
class ConfigurableAnalogClockView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val handler = Handler(Looper.getMainLooper())
    
    // UI Components
    private lateinit var backgroundImageView: ImageView
    private lateinit var hourHandImageView: ImageView
    private lateinit var minuteHandImageView: ImageView
    private lateinit var secondHandImageView: ImageView
    private var centerDotImageView: ImageView? = null
    
    // Configuration
    private var clockConfig: AnalogClockConfig? = null

    private val ticker = object : Runnable {
        override fun run() {
            updateClockHands()
            handler.postDelayed(this, 1000) // Update every second
        }
    }

    init {
        setupViews()
    }

    /**
     * Setup the view hierarchy
     */
    private fun setupViews() {
        // Background
        backgroundImageView = ImageView(context).apply {
            layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }
        addView(backgroundImageView)
        
        // Hour hand
        hourHandImageView = ImageView(context).apply {
            layoutParams = LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT).apply {
                gravity = android.view.Gravity.CENTER
            }
            scaleType = ImageView.ScaleType.CENTER
        }
        addView(hourHandImageView)
        
        // Minute hand
        minuteHandImageView = ImageView(context).apply {
            layoutParams = LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT).apply {
                gravity = android.view.Gravity.CENTER
            }
            scaleType = ImageView.ScaleType.CENTER
        }
        addView(minuteHandImageView)
        
        // Second hand
        secondHandImageView = ImageView(context).apply {
            layoutParams = LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT).apply {
                gravity = android.view.Gravity.CENTER
            }
            scaleType = ImageView.ScaleType.CENTER
        }
        addView(secondHandImageView)
    }

    /**
     * Set the clock configuration and apply the style
     */
    fun setClockConfig(config: AnalogClockConfig) {
        this.clockConfig = config
        applyConfiguration()
        updateClockHands()
    }

    /**
     * Apply the configuration to the views
     */
    private fun applyConfiguration() {
        clockConfig?.let { config ->
            // Set background
            backgroundImageView.setImageResource(config.backgroundResId)
            
            // Set hand images
            hourHandImageView.setImageResource(config.hourHandResId)
            minuteHandImageView.setImageResource(config.minuteHandResId)
            secondHandImageView.setImageResource(config.secondHandResId)
            
            // Set center dot if provided
            config.centerDotResId?.let { centerDotRes ->
                if (centerDotImageView == null) {
                    centerDotImageView = ImageView(context).apply {
                        layoutParams = LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT).apply {
                            gravity = android.view.Gravity.CENTER
                        }
                        scaleType = ImageView.ScaleType.CENTER
                    }
                    addView(centerDotImageView)
                }
                centerDotImageView?.setImageResource(centerDotRes)
            }
        }
    }

    /**
     * Update clock hands rotation based on current time
     */
    private fun updateClockHands() {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        val second = calendar.get(Calendar.SECOND)
        
        // Calculate rotation angles
        val hourAngle = (hour + minute / 60f) * 30f // 30 degrees per hour
        val minuteAngle = minute * 6f // 6 degrees per minute
        val secondAngle = second * 6f // 6 degrees per second
        
        // Apply rotations
        hourHandImageView.rotation = hourAngle
        minuteHandImageView.rotation = minuteAngle
        secondHandImageView.rotation = secondAngle
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        handler.post(ticker)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        handler.removeCallbacks(ticker)
    }

    /**
     * Get current clock configuration
     */
    fun getClockConfig(): AnalogClockConfig? = clockConfig
}
