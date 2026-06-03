package com.smk.makankuy

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.smk.makankuy.onwner.OwnerDashboardActivity
import com.smk.makankuy.onwner.OwnerMenuActivity
import com.smk.makankuy.onwner.OwnerOrdersActivity

class OwnerProfileActivity : AppCompatActivity() {

    // Deklarasi semua variabel di sini
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var btnEditProfile: LinearLayout
    private lateinit var btnPengaturan: LinearLayout
    private lateinit var btnKeluar: LinearLayout
    private lateinit var tvWarungName: TextView
    private lateinit var tvMerchantId: TextView
    private lateinit var tvStatusToko: TextView
    private lateinit var tvTotalOrders: TextView
    private lateinit var tvOrderGrowth: TextView
    private lateinit var tvRating: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_profile)

        initViews()
        setupBottomNav()
        setupClickListeners()
        loadProfileData()
    }

    private fun initViews() {
        bottomNav = findViewById(R.id.bottomNavOwner)
        btnEditProfile = findViewById(R.id.btnEditProfile)
        btnPengaturan = findViewById(R.id.btnPengaturan)
        btnKeluar = findViewById(R.id.btnKeluar)
        tvWarungName = findViewById(R.id.tvWarungName)
        tvMerchantId = findViewById(R.id.tvMerchantId)
        tvStatusToko = findViewById(R.id.tvStatusToko)
        tvTotalOrders = findViewById(R.id.tvTotalOrders)
        tvOrderGrowth = findViewById(R.id.tvOrderGrowth)
        tvRating = findViewById(R.id.tvRating)
    }

    private fun setupBottomNav() {
        bottomNav.selectedItemId = R.id.nav_owner_profile

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_owner_dashboard -> {
                    startActivity(Intent(this, OwnerDashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_owner_orders -> {
                    startActivity(Intent(this, OwnerOrdersActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_owner_menu -> {
                    startActivity(Intent(this, OwnerMenuActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_owner_profile -> {
                    startActivity(Intent(this, OwnerProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupClickListeners() {
        btnEditProfile.setOnClickListener {
            Toast.makeText(this, "Edit Profile", Toast.LENGTH_SHORT).show()
        }

        btnPengaturan.setOnClickListener {
            Toast.makeText(this, "Pengaturan", Toast.LENGTH_SHORT).show()
        }

        btnKeluar.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun loadProfileData() {
        tvWarungName.text = "Warung Premium"
        tvMerchantId.text = "ID: MK-882"
        tvStatusToko.text = "BUKA"
        tvTotalOrders.text = "124"
        tvOrderGrowth.text = "+12%"
        tvRating.text = "4.9"
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Keluar")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Ya") { _, _ ->
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
                Toast.makeText(this, "Berhasil keluar", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }
}