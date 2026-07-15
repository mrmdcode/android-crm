package com.mrmdcode.crm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mrmdcode.crm.data.CustomerStatus

@Composable
fun StatusChip(status: CustomerStatus, modifier: Modifier = Modifier) {
    val color = when (status) {
        CustomerStatus.LEAD -> Color(0xFFB8860B)
        CustomerStatus.ACTIVE -> Color(0xFF2E7D32)
        CustomerStatus.INACTIVE -> Color(0xFF757575)
    }
    Text(
        text = status.label,
        color = color,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(color.copy(alpha = 0.14f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
