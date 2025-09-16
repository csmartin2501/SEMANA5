// VendorListActivity.kt
package com.example.myapplication

import android.content.ContentValues
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class VendorListActivity : AppCompatActivity() {

    private var mp: MediaPlayer? = null
    private lateinit var adapter: VendorAdapter
    private lateinit var data: MutableList<Vendor>
    private var pendingPhotoIndex: Int = -1
    private var pendingUri: Uri? = null

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
        try {
            if (ok && pendingPhotoIndex in data.indices && pendingUri != null) {
                adapter.updatePhoto(pendingPhotoIndex, pendingUri!!)
            } else {
                // si cancelan, elimina el archivo creado
                pendingUri?.let { contentResolver.delete(it, null, null) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            pendingPhotoIndex = -1
            pendingUri = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vendor_list)

        data = mutableListOf(
            Vendor("Ana Pérez",  "Electrónica", R.drawable.h1, 120),
            Vendor("Luis Soto",  "Hogar",       R.drawable.h2,  95),
            Vendor("María Díaz", "Deportes",    R.drawable.w1, 150), // 3°
            Vendor("Pedro Ríos", "Moda",        R.drawable.w2,  88),
            Vendor("Sofía León", "Mercado",     R.drawable.w3, 110)
        )

        val rv = findViewById<RecyclerView>(R.id.rvVendors)
        rv.layoutManager = LinearLayoutManager(this)
        adapter = VendorAdapter(data) { pos -> onVendorClicked(pos) }
        rv.adapter = adapter
    }

    private fun onVendorClicked(pos: Int) {
        // Premio si es el 3° (index 2)
        if (pos == 2) playPrizeSound()

        val opciones = arrayOf("Añadir foto (cámara)", "Cancelar")
        AlertDialog.Builder(this)
            .setTitle(data[pos].nombre)
            .setItems(opciones) { dialog, which ->
                when (which) {
                    0 -> openCameraFor(pos)
                    else -> dialog.dismiss()
                }
            }
            .show()
    }

    private fun playPrizeSound() {
        try {
            mp?.release()
            mp = MediaPlayer.create(this, R.raw.premio)
            mp?.start()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "No se pudo reproducir el premio", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openCameraFor(pos: Int) {
        try {
            val uri = createImageUriFor(data[pos].nombre) ?: run {
                Toast.makeText(this, "No pude crear el archivo de foto", Toast.LENGTH_SHORT).show()
                return
            }
            pendingPhotoIndex = pos
            pendingUri = uri
            takePicture.launch(uri)
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "No se pudo abrir la cámara", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createImageUriFor(nombre: String): Uri? {
        val values = ContentValues().apply {
            put(
                MediaStore.Images.Media.DISPLAY_NAME,
                "vendedor_${nombre.replace(" ", "_").lowercase()}_${System.currentTimeMillis()}.jpg"
            )
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Vendedores")
            }
        }
        return contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
    }

    override fun onStop() {
        super.onStop()
        mp?.run {
            try { if (isPlaying) stop() } catch (_: Exception) {}
            release()
        }
        mp = null
    }
}