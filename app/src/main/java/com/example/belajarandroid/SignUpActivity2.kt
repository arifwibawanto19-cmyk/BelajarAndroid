package com.example.belajarandroid

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class SignUpActivity2 : AppCompatActivity() {
    private lateinit var etRegUsername: EditText
    private lateinit var etRegFirstName: EditText
    private lateinit var etRegLastName: EditText
    private lateinit var etRegPassword: EditText
    private lateinit var database: AppDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up2) // Pastikan layout XML Anda sesuai nama ini
        database = AppDatabase.getDatabase(this)
        etRegUsername = findViewById(R.id.etRegUsername)
        etRegFirstName = findViewById(R.id.etRegFirstName)
        etRegLastName = findViewById(R.id.etRegLastName)
        etRegPassword = findViewById(R.id.etRegPassword)
        val btnSave = findViewById<Button>(R.id.btnSave)
        btnSave.setOnClickListener {
            val username = etRegUsername.text.toString().trim()
            val firstName = etRegFirstName.text.toString().trim()
            val lastName = etRegLastName.text.toString().trim()
            val password = etRegPassword.text.toString().trim()
            if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            } else {
                val userBaru = User(
                    username = username,
                    firstName = firstName,
                    lastName = lastName,
                    password = password
                )
                try {
                    database.userDao().registerUser(userBaru)
                    Toast.makeText(
                        this,
                        "Pendaftaran Berhasil! Data berhasil disimpan.",
                        Toast.LENGTH_SHORT
                    ).show()
                }catch (e: Exception){Toast.makeText(
                    this,
                    "Pendaftaran gagal karena crash data.",
                    Toast.LENGTH_SHORT

                }
                }

            }

        }
        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }
}