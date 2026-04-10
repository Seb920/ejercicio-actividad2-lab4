package com.norbel.galeria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ProductoAdapter(
    private val productos: List<Producto>,
    private val onItemClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    // ViewHolder que contiene las vistas de cada ítem
    inner class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageViewItem)
    }

    // Crear el ViewHolder inflando el layout de item_producto
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    // Asignar la imagen y el comportamiento del click en cada ítem
    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]
        holder.imageView.setImageResource(producto.imagen)

        // Cuando el usuario hace clic, pasa el producto al listener
        holder.itemView.setOnClickListener {
            onItemClick(producto)
        }
    }

    // Obtener el número de ítems en la lista
    override fun getItemCount(): Int = productos.size
}