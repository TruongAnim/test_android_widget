package com.truonganim.test.widget.ui.home

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.truonganim.test.widget.base.ICustomWidget

@Composable
fun WidgetPreview(
    widget: ICustomWidget,
    modifier: Modifier = Modifier,
    onClick: (ICustomWidget) -> Unit = {}
) {
    val context = LocalContext.current
    
    Card(
        modifier = modifier
            .width(160.dp)
            .height(120.dp)
            .clickable { onClick(widget) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Widget preview container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                // Render actual widget layout
                AndroidView(
                    factory = { ctx ->
                        createWidgetView(ctx, widget)
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(4.dp)
                ) { view ->
                    // Update widget when recomposed
                    widget.onWidgetUpdate(context, view)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Widget name
            Text(
                text = widget.widgetInfo.name,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Create widget view from layout resource
 */
private fun createWidgetView(context: Context, widget: ICustomWidget): View {
    return try {
        val inflater = LayoutInflater.from(context)
        val view = inflater.inflate(widget.layoutResourceId, null)
        
        // Initialize the widget
        widget.onWidgetCreated(context, view)
        
        view
    } catch (e: Exception) {
        // Fallback to simple text view if widget creation fails
        android.widget.TextView(context).apply {
            text = "Widget Error"
            textAlignment = android.view.View.TEXT_ALIGNMENT_CENTER
            setPadding(16, 16, 16, 16)
        }
    }
}
