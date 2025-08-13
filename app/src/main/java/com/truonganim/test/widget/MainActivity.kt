package com.truonganim.test.widget

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.truonganim.test.widget.base.CustomWidgetRegistry
import com.truonganim.test.widget.simple.DigitalClockWidget
import com.truonganim.test.widget.ui.home.HomeScreen
import com.truonganim.test.widget.ui.theme.TestWidgetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestWidgetTheme {
                HomeScreen(
                    modifier = Modifier.fillMaxSize(),
                    onWidgetClick = { widget ->
                        // Handle widget click - show toast for now
                        Toast.makeText(
                            this@MainActivity,
                            "Clicked: ${widget.widgetInfo.name}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    TestWidgetTheme {
        HomeScreen()
    }
}