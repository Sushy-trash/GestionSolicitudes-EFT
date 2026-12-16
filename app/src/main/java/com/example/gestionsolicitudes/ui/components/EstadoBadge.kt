package com.example.gestionsolicitudes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.model.EstadoSolicitud

@Composable
fun EstadoBadge(
    estado: EstadoSolicitud,
    modifier: Modifier = Modifier
) {
    val (texto, color) = when (estado) {
        EstadoSolicitud.RECIBIDA ->
            "Recibida" to Color(0xFF1976D2)

        EstadoSolicitud.EN_REVISION ->
            "En revisión" to Color(0xFF7B1FA2)

        EstadoSolicitud.ASIGNADA ->
            "Asignada" to Color(0xFF00838F)

        EstadoSolicitud.EN_PROCESO ->
            "En proceso" to Color(0xFFEF6C00)

        EstadoSolicitud.RESUELTA ->
            "Resuelta" to Color(0xFF2E7D32)

        EstadoSolicitud.CERRADA ->
            "Cerrada" to Color(0xFF616161)

        EstadoSolicitud.PENDIENTE_DE_INFORMACION ->
            "Pendiente de información" to Color(0xFFAD7A00)

        EstadoSolicitud.CANCELADA ->
            "Cancelada" to Color(0xFFC62828)
    }

    Text(
        text = texto,
        modifier = modifier
            .background(
                color = color.copy(alpha = 0.12f),
                shape = RoundedCornerShape(50)
            )
            .padding(
                horizontal = 12.dp,
                vertical = 6.dp
            ),
        color = color,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold
    )
}