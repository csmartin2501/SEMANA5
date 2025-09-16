package com.example.myapplication

import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Animación (si luego usas anim_logo)
        val imageView = findViewById<ImageView>(R.id.gifAnim)
        Glide.with(this)
            .asGif()
            .load(R.drawable.retailgif) // tu archivo GIF en drawable
            .into(imageView)

        findViewById<Button>(R.id.btnVendedores).setOnClickListener {
            startActivity(Intent(this, VendorListActivity::class.java))
        }

        findViewById<Button>(R.id.btnGrafico).setOnClickListener {
            startActivity(Intent(this, ChartActivity::class.java))
        }
    }
}
