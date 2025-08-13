package com.truonganim.test.widget.simple

import android.content.Context
import android.graphics.*
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import com.truonganim.test.widget.R
import java.util.*
import kotlin.math.*

/**
 * Custom analog clock view that displays current time with clock hands
 */
class AnalogClockView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private val handler = Handler(Looper.getMainLooper())
    
    // Paint objects for drawing
    private val clockFacePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color)
        style = Paint.Style.STROKE
        strokeWidth = 4f
    }
    
    private val hourHandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color)
        style = Paint.Style.STROKE
        strokeWidth = 8f
        strokeCap = Paint.Cap.ROUND
    }
    
    private val minuteHandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color)
        style = Paint.Style.STROKE
        strokeWidth = 6f
        strokeCap = Paint.Cap.ROUND
    }
    
    private val secondHandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.RED
        style = Paint.Style.STROKE
        strokeWidth = 2f
        strokeCap = Paint.Cap.ROUND
    }
    
    private val centerDotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color)
        style = Paint.Style.FILL
    }
    
    private val hourMarkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color)
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }
    
    private val minuteMarkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.widget_text_color_secondary)
        style = Paint.Style.STROKE
        strokeWidth = 1f
    }

    private val ticker = object : Runnable {
        override fun run() {
            invalidate() // Trigger redraw
            handler.postDelayed(this, 1000) // Update every second
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        handler.post(ticker)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        handler.removeCallbacks(ticker)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        
        val centerX = width / 2f
        val centerY = height / 2f
        val radius = min(centerX, centerY) - 20f
        
        // Draw clock face
        canvas.drawCircle(centerX, centerY, radius, clockFacePaint)
        
        // Draw hour marks
        for (i in 1..12) {
            val angle = (i * 30 - 90) * PI / 180
            val startX = centerX + (radius - 30) * cos(angle).toFloat()
            val startY = centerY + (radius - 30) * sin(angle).toFloat()
            val endX = centerX + (radius - 10) * cos(angle).toFloat()
            val endY = centerY + (radius - 10) * sin(angle).toFloat()
            canvas.drawLine(startX, startY, endX, endY, hourMarkPaint)
        }
        
        // Draw minute marks
        for (i in 1..60) {
            if (i % 5 != 0) { // Skip hour marks
                val angle = (i * 6 - 90) * PI / 180
                val startX = centerX + (radius - 15) * cos(angle).toFloat()
                val startY = centerY + (radius - 15) * sin(angle).toFloat()
                val endX = centerX + (radius - 5) * cos(angle).toFloat()
                val endY = centerY + (radius - 5) * sin(angle).toFloat()
                canvas.drawLine(startX, startY, endX, endY, minuteMarkPaint)
            }
        }
        
        // Get current time
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        val second = calendar.get(Calendar.SECOND)
        
        // Calculate angles for hands
        val hourAngle = ((hour + minute / 60f) * 30 - 90) * PI / 180
        val minuteAngle = (minute * 6 - 90) * PI / 180
        val secondAngle = (second * 6 - 90) * PI / 180
        
        // Draw hour hand
        val hourHandLength = radius * 0.5f
        val hourEndX = centerX + hourHandLength * cos(hourAngle).toFloat()
        val hourEndY = centerY + hourHandLength * sin(hourAngle).toFloat()
        canvas.drawLine(centerX, centerY, hourEndX, hourEndY, hourHandPaint)
        
        // Draw minute hand
        val minuteHandLength = radius * 0.7f
        val minuteEndX = centerX + minuteHandLength * cos(minuteAngle).toFloat()
        val minuteEndY = centerY + minuteHandLength * sin(minuteAngle).toFloat()
        canvas.drawLine(centerX, centerY, minuteEndX, minuteEndY, minuteHandPaint)
        
        // Draw second hand
        val secondHandLength = radius * 0.8f
        val secondEndX = centerX + secondHandLength * cos(secondAngle).toFloat()
        val secondEndY = centerY + secondHandLength * sin(secondAngle).toFloat()
        canvas.drawLine(centerX, centerY, secondEndX, secondEndY, secondHandPaint)
        
        // Draw center dot
        canvas.drawCircle(centerX, centerY, 8f, centerDotPaint)
    }
}
