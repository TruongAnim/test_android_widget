package com.truonganim.test.widget.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.truonganim.test.widget.base.CustomWidgetRegistry
import com.truonganim.test.widget.base.ICustomWidget
import com.truonganim.test.widget.categories.WidgetCategory
import com.truonganim.test.widget.categories.WidgetCategoryManager
import com.truonganim.test.widget.simple.AnalogClockWidget
import com.truonganim.test.widget.simple.DigitalClockWidget
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CategoryWithWidgets(
    val category: WidgetCategory,
    val widgets: List<ICustomWidget>
)

class HomeViewModel : ViewModel() {
    
    private val _categoriesWithWidgets = MutableStateFlow<List<CategoryWithWidgets>>(emptyList())
    val categoriesWithWidgets: StateFlow<List<CategoryWithWidgets>> = _categoriesWithWidgets.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        initializeWidgets()
        loadCategoriesWithWidgets()
    }
    
    /**
     * Initialize and register all available widgets
     */
    private fun initializeWidgets() {
        viewModelScope.launch {
            _isLoading.value = true
            
            // Register all widgets here
            CustomWidgetRegistry.registerWidget(DigitalClockWidget())
            CustomWidgetRegistry.registerWidget(AnalogClockWidget())

            // Add more widgets as they are created
            // CustomWidgetRegistry.registerWidget(WeatherWidget())
            // CustomWidgetRegistry.registerWidget(SystemInfoWidget())
            
            _isLoading.value = false
        }
    }
    
    /**
     * Load categories with their widgets
     */
    private fun loadCategoriesWithWidgets() {
        viewModelScope.launch {
            val categoriesWithWidgets = WidgetCategoryManager.getCategoriesWithWidgets()
                .map { (category, widgets) ->
                    CategoryWithWidgets(category, widgets.filter { it.widgetInfo.isEnabled })
                }
                .filter { it.widgets.isNotEmpty() }
            
            _categoriesWithWidgets.value = categoriesWithWidgets
        }
    }
    
    /**
     * Refresh the widget list
     */
    fun refreshWidgets() {
        loadCategoriesWithWidgets()
    }
    
    /**
     * Get widget by ID
     */
    fun getWidgetById(widgetId: String): ICustomWidget? {
        return CustomWidgetRegistry.getAllWidgets().find { it.widgetInfo.id == widgetId }
    }
}
