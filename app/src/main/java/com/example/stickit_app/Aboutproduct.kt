package com.example.stickit_app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class Aboutproduct : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aboutproduct)

        val ivProduct = findViewById<ImageView>(R.id.ivProduct)
        val tvProductName = findViewById<TextView>(R.id.tvProductName)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val tvTotalPrice = findViewById<TextView>(R.id.tvTotalPrice)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnAddToCart = findViewById<MaterialButton>(R.id.btnAddToCart)
        val btnCartIcon = findViewById<ImageView>(R.id.btnCartIcon)

        // TERIMA DATA: Cek dari Home (PRODUCT) atau dari Keranjang (STICKER)
        val productName = intent.getStringExtra("STICKER_NAME") ?: intent.getStringExtra("PRODUCT_NAME") ?: "Sticker"
        val productPrice = intent.getStringExtra("STICKER_PRICE") ?: intent.getStringExtra("PRODUCT_PRICE") ?: "0"
        val productImage = intent.getIntExtra("STICKER_IMAGE", intent.getIntExtra("PRODUCT_IMAGE", 0))

        tvProductName.text = productName
        val displayPrice = if (productPrice.startsWith("$")) productPrice else "$$productPrice"
        tvPrice.text = displayPrice
        tvTotalPrice.text = displayPrice
        if (productImage != 0) ivProduct.setImageResource(productImage)

        // FUNGSI SIMPAN
        fun simpanKeKeranjang() {
            val sharedPref = getSharedPreferences("CartData", MODE_PRIVATE)
            val editor = sharedPref.edit()
            val currentCount = sharedPref.getInt("ITEM_COUNT", 0)
            val newCount = currentCount + 1

            editor.putString("ITEM_NAME_$newCount", productName)
            editor.putString("ITEM_PRICE_$newCount", productPrice)
            editor.putInt("ITEM_IMAGE_$newCount", productImage)
            editor.putInt("ITEM_COUNT", newCount)
            editor.apply()

            Toast.makeText(this, "$productName masuk ke Basket!", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener { finish() }

        // Ikon kanan atas (Tetap hanya simpan saja)
        btnCartIcon?.setOnClickListener { simpanKeKeranjang() }

        // Tombol bawah: SIMPAN dan LANGSUNG PINDAH HALAMAN
        btnAddToCart.setOnClickListener {
            // 1. Jalankan fungsi simpan data
            simpanKeKeranjang()

            // 2. Pindah ke halaman Beforepayment
            val intent = Intent(this, Beforepayment::class.java)
            startActivity(intent)
        }
    }
}