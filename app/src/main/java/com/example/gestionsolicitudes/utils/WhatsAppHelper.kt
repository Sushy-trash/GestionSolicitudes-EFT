package com.example.gestionsolicitudes.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

object WhatsAppHelper {

    fun abrirWhatsApp(
        context: Context,
        numero: String,
        mensaje: String
    ): Boolean {

        val numeroLimpio = numero.filter { it.isDigit() }

        if (numeroLimpio.isBlank()) {
            return false
        }

        return try {

            val mensajeCodificado = Uri.encode(mensaje)

            val url = "https://wa.me/$numeroLimpio?text=$mensajeCodificado"

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            )

            context.startActivity(intent)

            true

        } catch (e: ActivityNotFoundException) {
            false
        }
    }
}