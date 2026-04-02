package com.example.formregistrasi

import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import com.example.formregistrasiapp.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nama = findViewById<EditText>(R.id.etNama)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirm = findViewById<EditText>(R.id.etConfirm)
        val btn = findViewById<Button>(R.id.btnSubmit)

        val cb1 = findViewById<CheckBox>(R.id.cb1)
        val cb2 = findViewById<CheckBox>(R.id.cb2)
        val cb3 = findViewById<CheckBox>(R.id.cb3)
        val cb4 = findViewById<CheckBox>(R.id.cb4)

        val spinner = findViewById<Spinner>(R.id.spinner)

        // Data Spinner
        val data = arrayOf("Pilih Kota", "Jakarta", "Bandung", "Surabaya")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, data)
        spinner.adapter = adapter

        btn.setOnClickListener {

            if (nama.text.toString().isEmpty()) {
                nama.error = "Nama wajib diisi"
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email.text.toString()).matches()) {
                email.error = "Email tidak valid"
                return@setOnClickListener
            }

            if (password.text.toString() != confirm.text.toString()) {
                confirm.error = "Password tidak sama"
                return@setOnClickListener
            }

            var total = 0
            if (cb1.isChecked) total++
            if (cb2.isChecked) total++
            if (cb3.isChecked) total++
            if (cb4.isChecked) total++

            if (total < 3) {
                Toast.makeText(this, "Pilih minimal 3 hobi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin mau submit?")
                .setPositiveButton("Ya") { _, _ ->
                    Toast.makeText(this, "Berhasil!", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Tidak", null)
                .show()
        }

        btn.setOnLongClickListener {
            Toast.makeText(this, "Long Press Aktif!", Toast.LENGTH_SHORT).show()
            true
        }
    }
}