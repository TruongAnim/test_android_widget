package com.truonganim.test.widget.simple



import android.content.Context
import android.view.View
import com.truonganim.test.widget.R
import com.truonganim.test.widget.base.BaseCustomWidget
import com.truonganim.test.widget.base.CustomWidgetInfo
import com.truonganim.test.widget.categories.WidgetCategory

/**
 * Digital clock widget showing current time and date
 */
class DigitalClockWidget : BaseCustomWidget() {

    override val widgetInfo = CustomWidgetInfo(
        id = "digital_clock",
        name = "Digital Clock",
        description = "Simple digital clock with current time and date",
        category = WidgetCategory.DIGITAL_CLOCK,
        iconResId = R.drawable.dummy_widget_icon,
        previewImageResId = R.drawable.dummy_widget_icon, // You can create a proper preview image
        spanX = 2,
        spanY = 1,
        minSpanX = 2,
        minSpanY = 1,
    )

    override val layoutResourceId = R.layout.digital_clock_widget

    override fun onWidgetCreated(context: Context, view: View) {
        super.onWidgetCreated(context, view)
        // DigitalClockView handles all time/date updates automatically
        setupWidgetView(view)
    }

    override fun onWidgetUpdate(context: Context, view: View) {
        super.onWidgetUpdate(context, view)
        // DigitalClockView handles all time/date updates automatically
        setupWidgetView(view)
    }

    /**
     * Setup the widget view if needed
     */
    private fun setupWidgetView(view: View) {
        // The view is already a DigitalClockView, so it handles everything automatically
        // You can add additional setup here if needed (e.g., click listeners, themes, etc.)
        if (view is DigitalClockView) {
            // Optionally configure the clock view
            // view.set24HourFormat(true)
            // view.setTextSizes(24f, 14f)
        }
    }
}
