// VendorAdapter.kt
package com.example.myapplication

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VendorAdapter(
    private val items: MutableList<Vendor>,
    private val onItemClick: (position: Int) -> Unit
) : RecyclerView.Adapter<VendorAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        init {
            view.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) onItemClick(pos)
            }
        }

        val img: ImageView = view.findViewById(R.id.imgVendor)
        val nombre: TextView = view.findViewById(R.id.txtNombre)
        val area: TextView = view.findViewById(R.id.txtArea)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_vendor, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val v = items[position]
        holder.nombre.text = v.nombre
        holder.area.text = v.area
        if (v.photoUri != null) holder.img.setImageURI(v.photoUri)
        else holder.img.setImageResource(v.fotoRes)
    }

    override fun getItemCount() = items.size

    fun updatePhoto(position: Int, uri: Uri) {
        if (position in items.indices) {
            items[position].photoUri = uri
            notifyItemChanged(position)
        }
    }
}