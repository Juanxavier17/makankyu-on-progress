package com.smk.makankuy.onwner

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.smk.makankuy.OwnerProfileActivity
import com.smk.makankuy.R

class OwnerOrdersActivity : AppCompatActivity() {

    private lateinit var rvOrdersList: RecyclerView
    private lateinit var orderAdapter: OwnerOrderAdapter
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var tabPending: TextView
    private lateinit var tabProses: TextView
    private lateinit var tabSelesai: TextView

    private val allOrdersList = mutableListOf<OwnerOrderModel>()
    private val pendingList = mutableListOf<OwnerOrderModel>()
    private val prosesList = mutableListOf<OwnerOrderModel>()
    private val selesaiList = mutableListOf<OwnerOrderModel>()
    private var currentList = mutableListOf<OwnerOrderModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_owner_orders)

        initViews()
        setupRecyclerView()
        loadOrderData()
        setupBottomNav()
        setupTabs()
    }

    private fun initViews() {
        rvOrdersList = findViewById(R.id.rvOrdersList)
        bottomNav = findViewById(R.id.bottomNavOwner)
        tabPending = findViewById(R.id.tabPending)
        tabProses = findViewById(R.id.tabProses)
        tabSelesai = findViewById(R.id.tabSelesai)
    }

    private fun setupRecyclerView() {
        orderAdapter = OwnerOrderAdapter(
            currentList,
            onAcceptClick = { order ->
                when (order.status) {
                    "Pending" -> {
                        Toast.makeText(this, "Pesanan ${order.orderNumber} diterima", Toast.LENGTH_SHORT).show()
                        // Pindahkan ke proses
                        val newOrder = order.copy(status = "Proses", statusBadge = "Sedang Dimasak")
                        allOrdersList.remove(order)
                        allOrdersList.add(newOrder)
                        refreshLists()
                        showPending()
                    }
                    "Proses" -> {
                        Toast.makeText(this, "Pesanan ${order.orderNumber} selesai", Toast.LENGTH_SHORT).show()
                        // Pindahkan ke selesai
                        val newOrder = order.copy(status = "Selesai", statusBadge = "Selesai")
                        allOrdersList.remove(order)
                        allOrdersList.add(newOrder)
                        refreshLists()
                        showProses()
                    }
                }
            },
            onItemClick = { order ->
                Toast.makeText(this, order.customerName, Toast.LENGTH_SHORT).show()
            }
        )
        rvOrdersList.layoutManager = LinearLayoutManager(this)
        rvOrdersList.adapter = orderAdapter
    }

    private fun loadOrderData() {
        allOrdersList.addAll(
            listOf(
                OwnerOrderModel(1, "Budi Darmawan", "Order #MK-7721", "10:45", "Pending", "Baru",
                    "2 x Nasi Goreng Spesial\n1 x Es Jeruk Murni", "Rp 62.000", "Rp 5.000", "Rp 67.000"),
                OwnerOrderModel(2, "Siti Aisyah", "Order #MK-7722", "10:30", "Pending", "Baru",
                    "1 x Sate Ayam Madura\n2 x Es Teh Manis", "Rp 42.000", "Rp 5.000", "Rp 47.000"),
                OwnerOrderModel(3, "Andi Wijaya", "Order #MK-7715", "09:15", "Proses", "Sedang Dimasak",
                    "1 x Nasi Goreng Spesial\n1 x Jus Alpukat", "Rp 40.000", "Rp 5.000", "Rp 45.000"),
                OwnerOrderModel(4, "Rina Sari", "Order #MK-7710", "08:45", "Proses", "Sedang Dimasak",
                    "2 x Mie Ayam Bakso\n1 x Kopi Susu", "Rp 41.000", "Rp 5.000", "Rp 46.000"),
                OwnerOrderModel(5, "Dedi Setiawan", "Order #MK-7705", "08:00", "Selesai", "Selesai",
                    "1 x Nasi Goreng Spesial\n1 x Es Jeruk Murni", "Rp 37.000", "Rp 5.000", "Rp 42.000")
            )
        )
        refreshLists()
        showPending()
    }

    private fun refreshLists() {
        pendingList.clear()
        prosesList.clear()
        selesaiList.clear()

        for (order in allOrdersList) {
            when (order.status) {
                "Pending" -> pendingList.add(order)
                "Proses" -> prosesList.add(order)
                "Selesai" -> selesaiList.add(order)
            }
        }

        // Update tab counter
        tabPending.text = "Pending (${pendingList.size})"
        tabProses.text = "Proses (${prosesList.size})"
        tabSelesai.text = "Selesai"
    }

    private fun setupBottomNav() {
        bottomNav.selectedItemId = R.id.nav_owner_orders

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

    private fun setupTabs() {
        tabPending.setOnClickListener {
            setTabActive(tabPending, tabProses, tabSelesai)
            showPending()
        }

        tabProses.setOnClickListener {
            setTabActive(tabProses, tabPending, tabSelesai)
            showProses()
        }

        tabSelesai.setOnClickListener {
            setTabActive(tabSelesai, tabPending, tabProses)
            showSelesai()
        }
    }

    private fun showPending() {
        currentList.clear()
        currentList.addAll(pendingList)
        orderAdapter.updateList(currentList)
    }

    private fun showProses() {
        currentList.clear()
        currentList.addAll(prosesList)
        orderAdapter.updateList(currentList)
    }

    private fun showSelesai() {
        currentList.clear()
        currentList.addAll(selesaiList)
        orderAdapter.updateList(currentList)
    }

    private fun setTabActive(activeTab: TextView, vararg otherTabs: TextView) {
        activeTab.setBackgroundResource(R.drawable.tab_selected)
        activeTab.setTextColor(getColor(android.R.color.white))

        for (tab in otherTabs) {
            tab.setBackgroundResource(R.drawable.tab_unselected)
            tab.setTextColor(getColor(R.color.brown_text))
        }
    }
}