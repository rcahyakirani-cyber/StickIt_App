package com.example.stickit_app

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class History : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_history)

        // 1. Handling Windows Insets (Biar gak ketutup status bar)
        val mainView = findViewById<android.view.View>(R.id.rvHistory)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Tombol Back
        val btnBack = findViewById<ImageButton>(R.id.btnBackHistory)
        btnBack?.setOnClickListener {
            finish()
        }

        // 3. Setup RecyclerView & Data
        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)
        rvHistory.layoutManager = LinearLayoutManager(this)

        // Contoh data yang akan tampil di list
        val dataRiwayat = listOf(
            HistoryModel("Snoopy Sticker", "Success - Payment", "- Rp 7.000", R.drawable.snoopy),
            HistoryModel("Fin & Jake Pack", "Success - Payment", "- Rp 7.000", R.drawable.fin___jake_),
            HistoryModel("Minion Special", "Success - Payment", "- Rp 10.000", R.drawable.minion)
        )

        // Pasang Adapter ke RecyclerView
        val adapter = HistoryAdapter(dataRiwayat)
        rvHistory.adapter = adapter
    }
}