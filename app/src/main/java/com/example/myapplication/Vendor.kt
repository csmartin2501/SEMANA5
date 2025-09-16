// Vendor.kt
package com.example.myapplication

import android.net.Uri
import androidx.annotation.DrawableRes

data class Vendor(
    val nombre: String,
    val area: String,
    @DrawableRes val fotoRes: Int,
    val ventas: Int,
    var photoUri: Uri? = null   // si luego tomas foto con cámara, se prioriza esto
)