package com.example.kuis_praktikum2

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class DashboardPage : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Sekarang MainActivity jadi login
        setContentView(R.layout.activity_dashboard)

        val etNama = findViewById<EditText>(R.id.etLoginNama)
        val etNim = findViewById<EditText>(R.id.etLoginNIM)
        val spKelas = findViewById<Spinner>(R.id.spnrKelas)
        val btnMasuk = findViewById<Button>(R.id.btnLogin)

        val kelas = arrayOf("2AEC1", "2AEC2", "2AEC3", "2AEC4")
        spKelas.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, kelas)

        btnMasuk.setOnClickListener {
            if (etNama.text.isEmpty() || etNim.text.isEmpty()) {
                Toast.makeText(this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, DetailPesanan::class.java)
                intent.putExtra("nama", etNama.text.toString())
                intent.putExtra("nim", etNim.text.toString())
                intent.putExtra("kelas", spKelas.selectedItem.toString())
                startActivity(intent)
            }
        }
    }
}