package com.truonganim.test.widget.simple

/**
 * Modern analog clock widget with gradient background and white hands
 */
class ModernAnalogClockWidget : BaseAnalogClockWidget() {

    override val clockConfig = AnalogClockConfig.modern()

    override val widgetInfo = createAnalogClockWidgetInfo(
        id = "modern_analog_clock",
        name = "Modern Analog Clock",
        description = "Modern analog clock with gradient background and white hands"
    )
}
