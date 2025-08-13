package com.truonganim.test.widget.simple

import android.content.Context
import android.view.View
import com.truonganim.test.widget.R
import com.truonganim.test.widget.base.BaseCustomWidget
import com.truonganim.test.widget.base.CustomWidgetInfo
import com.truonganim.test.widget.categories.WidgetCategory

/**
 * Analog clock widget showing current time with analog clock face
 */
class AnalogClockWidget : BaseCustomWidget() {

    override val widgetInfo = CustomWidgetInfo(
        id = "analog_clock",
        name = "Analog Clock",
        description = "Classic analog clock with hour and minute hands",
        category = WidgetCategory.ANALOG_CLOCK,
        iconResId = R.drawable.dummy_widget_icon,
        previewImageResId = R.drawable.dummy_widget_icon,
        spanX = 2,
        spanY = 2,
        minSpanX = 2,
        minSpanY = 2,
    )

    override val layoutResourceId = R.layout.analog_clock_widget

    override fun onWidgetCreated(context: Context, view: View) {
        super.onWidgetCreated(context, view)
        setupWidgetView(view)
    }

    override fun onWidgetUpdate(context: Context, view: View) {
        super.onWidgetUpdate(context, view)
        setupWidgetView(view)
    }

    /**
     * Setup the widget view if needed
     */
    private fun setupWidgetView(view: View) {
        // The view is already an AnalogClockView, so it handles everything automatically
        if (view is AnalogClockView) {
            // Optionally configure the analog clock view
            // view.setClockStyle(AnalogClockView.Style.CLASSIC)
        }
    }
}
