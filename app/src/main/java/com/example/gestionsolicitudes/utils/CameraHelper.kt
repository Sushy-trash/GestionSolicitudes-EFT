package com.example.gestionsolicitudes.utils

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

object CameraHelper {

    fun crearUriImagen(context: Context): Uri {

        val directorio = File(
            context.cacheDir,
            "evidencias"
        )

        directorio.mkdirs()

        val archivo = File.createTempFile(
            "evidencia_",
            ".jpg",
            directorio
        )

        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            archivo
        )
    }
}