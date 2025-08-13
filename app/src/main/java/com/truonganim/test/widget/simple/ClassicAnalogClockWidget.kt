package com.truonganim.test.widget.simple

/**
 * Classic analog clock widget with traditional white background and black hands
 */
class ClassicAnalogClockWidget : BaseAnalogClockWidget() {

    override val clockConfig = AnalogClockConfig.classic()

    override val widgetInfo = createAnalogClockWidgetInfo(
        id = "classic_analog_clock",
        name = "Classic Analog Clock",
        description = "Traditional analog clock with white background and black hands"
    )
}
