package com.truonganim.test.widget.simple

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.util.TypedValue
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.truonganim.test.widget.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel

/**
 * Custom digital clock view that displays both time and date, updates every second
 */
class DigitalClockView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val handler = Handler(Looper.getMainLooper())
    private val coroutineScope = CoroutineScope(Dispatchers.Main)

    private var timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private var dateFormat = SimpleDateFormat("EEE, MMM d", Locale.getDefault())
    private var homeTextColor = Color.WHITE

    // UI Components
    private lateinit var timeTextView: TextView
    private lateinit var dateTextView: TextView

    private val ticker = object : Runnable {
        override fun run() {
            updateDateTime()
            handler.postDelayed(this, 1000) // Update every second
        }
    }

    init {
        setupLayout()
        observeTimeFormat()
        updateDateTime()
    }

    /**
     * Setup the layout with time and date TextViews
     */
    private fun setupLayout() {
        orientation = VERTICAL
        gravity = Gravity.CENTER

        // Create time TextView
        timeTextView = TextView(context).apply {
            textSize = 24f
            setTypeface(null, Typeface.BOLD)
            setTextColor(ContextCompat.getColor(context, R.color.widget_text_color))
            gravity = Gravity.CENTER
        }

        // Create date TextView
        dateTextView = TextView(context).apply {
            textSize = 14f
            setTextColor(ContextCompat.getColor(context, R.color.widget_text_color_secondary))
            gravity = Gravity.CENTER
        }

        // Add views to layout
        addView(timeTextView)
        addView(dateTextView)
    }

    /**
     * Observe changes to the time format preference
     */
    private fun observeTimeFormat() {
        // You can add time format preference here if needed
        // For now, using default 24-hour format
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        handler.post(ticker)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        handler.removeCallbacks(ticker)
        // Cancel coroutine scope to prevent memory leaks
        coroutineScope.cancel()
    }

    private fun updateDateTime() {
        val now = Calendar.getInstance().time
        timeTextView.text = timeFormat.format(now)
        dateTextView.text = dateFormat.format(now)
    }

    /**
     * Set custom time format
     */
    fun setTimeFormat(pattern: String) {
        timeFormat = SimpleDateFormat(pattern, Locale.getDefault())
        updateDateTime()
    }

    /**
     * Set custom date format
     */
    fun setDateFormat(pattern: String) {
        dateFormat = SimpleDateFormat(pattern, Locale.getDefault())
        updateDateTime()
    }

    /**
     * Set whether to use 24-hour format
     */
    fun set24HourFormat(use24Hour: Boolean) {
        timeFormat = if (use24Hour) {
            SimpleDateFormat("HH:mm", Locale.getDefault())
        } else {
            SimpleDateFormat("h:mm a", Locale.getDefault())
        }
        updateDateTime()
    }

    /**
     * Set text color for both time and date
     */
    fun setTextColor(timeColor: Int, dateColor: Int = timeColor) {
        timeTextView.setTextColor(timeColor)
        dateTextView.setTextColor(dateColor)
    }

    /**
     * Set text sizes
     */
    fun setTextSizes(timeSize: Float, dateSize: Float) {
        timeTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, timeSize)
        dateTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, dateSize)
    }
}
