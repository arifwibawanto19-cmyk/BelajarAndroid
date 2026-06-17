package com.example.belajarandroid

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1. Deklarasi properti untuk View dan Database
    private lateinit var etLoginUsername: EditText
    private lateinit var etLoginPassword: EditText
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 2. Inisialisasi Room Database
        database = AppDatabase.getDatabase(this)

        // 3. Inisialisasi EditText (Pastikan ID ini ada di activity_main.xml Anda)
        etLoginUsername = findViewById(R.id.etRegUsername)
        etLoginPassword = findViewById(R.id.etRegPassword)

        // 4. Tombol Submit (Proses Validasi Login dari Database)
        val btnSubmit = findViewById<Button>(R.id.btnSave)
        btnSubmit.setOnClickListener {
            val usernameInput = etLoginUsername.text.toString().trim()
            val passwordInput = etLoginPassword.text.toString().trim()

            if (usernameInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
            } else {
                // Query ke Room Database
                val userLogin = database.userDao().checkLogin(usernameInput, passwordInput)

                if (userLogin != null) {
                    Toast.makeText(this, "Login Berhasil! Selamat datang, ${userLogin.firstName}", Toast.LENGTH_SHORT).show()
                    // Jika ada halaman Utama/Dashboard setelah login, panggil intent-nya di sini
                } else {
                    Toast.makeText(this, "Username atau Password Salah / Belum Terdaftar!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 5. Tombol Sign Up (Pindah ke SignUpActivity2 sesuai kode Anda)
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        btnSignUp.setOnClickListener {
            val intent = Intent(this, SignUpActivity2::class.java)
            startActivity(intent)
        }

        // 6. Tombol Exit/Back (Mengamankan aplikasi ke background)
        val btnExit = findViewById<Button>(R.id.btnBack)
        btnExit.setOnClickListener {
            moveTaskToBack(true) // Sesuai dengan kode awal Anda
        }

        // 7. Pengaturan Padding untuk Edge-to-Edge Layar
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