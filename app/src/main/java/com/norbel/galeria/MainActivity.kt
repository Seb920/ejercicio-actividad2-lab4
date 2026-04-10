package com.norbel.galeria
import androidx.recyclerview.widget.LinearLayoutManager
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import android.widget.Button
import android.view.View
import android.view.LayoutInflater
import android.view.ViewGroup
class MainActivity : AppCompatActivity() {

    private lateinit var imageViewDetalle: ImageView
    private lateinit var txtNombre: TextView
    private lateinit var txtCantidad: TextView
    private lateinit var txtPrecio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar las vistas
        imageViewDetalle = findViewById(R.id.imageViewDetalle)
        txtNombre = findViewById(R.id.txtNombre)
        txtCantidad = findViewById(R.id.txtCantidad)
        txtPrecio = findViewById(R.id.txtPrecio)

        // Lista de productos
        val productos = listOf(
            Producto("Pollo a la Brasa", R.drawable.pic01, "1", "S/ 25.00"),
            Producto("Pollo Broster", R.drawable.pic02, "1", "S/ 18.00"),
            Producto("Pollo Empanizado", R.drawable.pic03, "1", "S/ 20.00"),
            Producto("Cuy Chactado", R.drawable.pic04, "1", "S/ 30.00"),
            Producto("Cuy Broster", R.drawable.pic05, "1", "S/ 32.00"),
            Producto("Bebida de la Selva", R.drawable.pic06, "1", "S/ 5.00"),
            Producto("Locro", R.drawable.pic07, "1", "S/ 15.00"),
            Producto("Chuleta Frita", R.drawable.pic08, "1", "S/ 22.00")
        )

        // RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val adapter = ProductoAdapter(productos) { producto ->
            // Cuando se hace clic en un producto, se actualizan los detalles
            imageViewDetalle.setImageResource(producto.imagen)
            txtNombre.text = "Nombre: ${producto.nombre}"
            txtCantidad.text = "Cantidad: ${producto.cantidad}"
            txtPrecio.text = "Precio: ${producto.precio}"
        }
        recyclerView.adapter = adapter
    }
}