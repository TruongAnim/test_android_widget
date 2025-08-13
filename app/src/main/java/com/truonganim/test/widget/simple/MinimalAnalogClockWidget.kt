package com.truonganim.test.widget.simple

/**
 * Minimal analog clock widget with clean design
 */
class MinimalAnalogClockWidget : BaseAnalogClockWidget() {

    override val clockConfig = AnalogClockConfig.minimal()

    override val widgetInfo = createAnalogClockWidgetInfo(
        id = "minimal_analog_clock",
        name = "Minimal Analog Clock",
        description = "Clean minimal analog clock with thin lines"
    )
}
