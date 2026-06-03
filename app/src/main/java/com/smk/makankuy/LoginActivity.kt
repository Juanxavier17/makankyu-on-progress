package com.smk.makankuy

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.smk.makankuy.onwner.OwnerDashboardActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Login successful! Welcome $username", Toast.LENGTH_SHORT).show()

                // PINDAH KE HOME ACTIVITY
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish() // Tutup LoginActivity
            }

            // Setelah login sukses, pilih mau ke Home atau Owner
            val intent = Intent(this, OwnerDashboardActivity::class.java)
            startActivity(intent)
        }
    }
}