package com.example.gestionsolicitudes.utils

import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts

object GalleryHelper {

    fun seleccionarImagen(): PickVisualMediaRequest {

        return PickVisualMediaRequest(
            ActivityResultContracts.PickVisualMedia.ImageOnly
        )
    }
}