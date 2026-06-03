package com.smk.makankuy.onwner

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.smk.makankuy.OwnerProfileActivity
import com.smk.makankuy.R

class OwnerMenuActivity : AppCompatActivity() {

    private lateinit var rvMenuList: RecyclerView
    private lateinit var menuAdapter: OwnerMenuAdapter
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var btnTambahMenu: MaterialButton

    private val allMenuList = mutableListOf<OwnerMenuModel>()
    private val currentList = mutableListOf<OwnerMenuModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_menu)

        initViews()
        setupRecyclerView()
        loadMenuData()
        setupBottomNav()
        setupChips()
        setupClickListeners()
    }

    private fun initViews() {
        rvMenuList = findViewById(R.id.rvMenuList)
        bottomNav = findViewById(R.id.bottomNavOwner)
        btnTambahMenu = findViewById(R.id.btnTambahMenu)
    }

    private fun setupRecyclerView() {
        menuAdapter = OwnerMenuAdapter(
            currentList,
            onEditClick = { menu ->
                Toast.makeText(this, "Edit: ${menu.name}", Toast.LENGTH_SHORT).show()
            },
            onDeleteClick = { menu ->
                showDeleteConfirmation(menu)
            },
            onItemClick = { menu ->
                Toast.makeText(this, menu.name, Toast.LENGTH_SHORT).show()
            }
        )
        rvMenuList.layoutManager = LinearLayoutManager(this)
        rvMenuList.adapter = menuAdapter
    }

    private fun loadMenuData() {
        allMenuList.addAll(
            listOf(
                OwnerMenuModel(1, "Nasi Goreng Spesial", "Food", "Rp 25.000", 4.8, true),
                OwnerMenuModel(2, "Sate Ayam Madura", "Food", "Rp 32.000", 4.9, true),
                OwnerMenuModel(3, "Mie Ayam Bakso", "Food", "Rp 18.000", 4.7, true),
                OwnerMenuModel(4, "Es Teh Manis", "Drink", "Rp 5.000", 4.5, true),
                OwnerMenuModel(5, "Jus Alpukat", "Drink", "Rp 15.000", 4.6, true),
                OwnerMenuModel(6, "Kopi Susu", "Drink", "Rp 12.000", 4.8, true),
                OwnerMenuModel(7, "Pisang Goreng", "Snack", "Rp 10.000", 4.4, true),
                OwnerMenuModel(8, "Kentang Goreng", "Snack", "Rp 12.000", 4.5, true)
            )
        )
        currentList.addAll(allMenuList)
        menuAdapter.updateList(currentList)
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

    private fun setupChips() {
        val chipSemua = findViewById<Chip>(R.id.chipSemua)
        val chipFood = findViewById<Chip>(R.id.chipFood)
        val chipDrink = findViewById<Chip>(R.id.chipDrink)
        val chipSnack = findViewById<Chip>(R.id.chipSnack)

        chipSemua.setOnClickListener {
            setChipActive(chipSemua, chipFood, chipDrink, chipSnack)
            filterMenu("Semua")
        }

        chipFood.setOnClickListener {
            setChipActive(chipFood, chipSemua, chipDrink, chipSnack)
            filterMenu("Food")
        }

        chipDrink.setOnClickListener {
            setChipActive(chipDrink, chipSemua, chipFood, chipSnack)
            filterMenu("Drink")
        }

        chipSnack.setOnClickListener {
            setChipActive(chipSnack, chipSemua, chipFood, chipDrink)
            filterMenu("Snack")
        }
    }

    private fun filterMenu(category: String) {
        currentList.clear()
        currentList.addAll(
            if (category == "Semua") {
                allMenuList
            } else {
                allMenuList.filter { it.category == category }
            }
        )
        menuAdapter.updateList(currentList)
    }

    private fun setChipActive(activeChip: Chip, vararg otherChips: Chip) {
        activeChip.chipBackgroundColor = ColorStateList.valueOf(getColor(R.color.orange_primary))
        activeChip.setTextColor(getColor(android.R.color.white))

        for (chip in otherChips) {
            chip.chipBackgroundColor = ColorStateList.valueOf(getColor(android.R.color.white))
            chip.setTextColor(getColor(R.color.brown_text))
        }
    }

    private fun setupClickListeners() {
        btnTambahMenu.setOnClickListener {
            Toast.makeText(this, "Tambah Menu Baru", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteConfirmation(menu: OwnerMenuModel) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Menu")
            .setMessage("Apakah Anda yakin ingin menghapus ${menu.name}?")
            .setPositiveButton("Hapus") { _, _ ->
                allMenuList.remove(menu)
                filterMenu("Semua")
                Toast.makeText(this, "${menu.name} telah dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}