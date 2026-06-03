package com.smk.makankuy.onwner

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView
import com.smk.makankuy.OwnerProfileActivity
import com.smk.makankuy.R

class OwnerDashboardActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView
    private lateinit var cardPesananBaru: MaterialCardView
    private lateinit var cardProduk: MaterialCardView
    private lateinit var switchStatusToko: SwitchCompat
    private lateinit var tvStatusToko: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_dashboard)

        initViews()
        setupBottomNav()
        setupClickListeners()
        setupSwitchListener()
    }

    private fun initViews() {
        bottomNav = findViewById(R.id.bottomNavOwner)
        cardPesananBaru = findViewById(R.id.cardPesananBaru)
        cardProduk = findViewById(R.id.cardProduk)
        switchStatusToko = findViewById(R.id.switchStatusToko)
        tvStatusToko = findViewById(R.id.tvStatusToko)
    }

    private fun setupBottomNav() {
        bottomNav.selectedItemId = R.id.nav_owner_dashboard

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
        cardPesananBaru.setOnClickListener {
            Toast.makeText(this, "Lihat pesanan baru", Toast.LENGTH_SHORT).show()
        }

        cardProduk.setOnClickListener {
            Toast.makeText(this, "Lihat daftar produk", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupSwitchListener() {
        switchStatusToko.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                tvStatusToko.text = "Toko Buka"
                tvStatusToko.setTextColor(getColor(R.color.green))
                Toast.makeText(this, "Toko telah dibuka", Toast.LENGTH_SHORT).show()
            } else {
                tvStatusToko.text = "Toko Tutup"
                tvStatusToko.setTextColor(getColor(R.color.gra))
                Toast.makeText(this, "Toko telah ditutup", Toast.LENGTH_SHORT).show()
            }
        }
    }
}