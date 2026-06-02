package com.smk.makankuy

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class OrdersActivity : AppCompatActivity() {

    private lateinit var rvOrdersList: RecyclerView
    private lateinit var orderAdapter: OrderAdapter
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var tabOngoing: TextView
    private lateinit var tabHistory: TextView

    private val allOrdersList = mutableListOf<OrderModel>()
    private val ongoingList = mutableListOf<OrderModel>()
    private val historyList = mutableListOf<OrderModel>()
    private var currentList = mutableListOf<OrderModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)

        initViews()
        setupRecyclerView()
        loadOrderData()
        setupBottomNav()
        setupTabs()
    }

    private fun initViews() {
        rvOrdersList = findViewById(R.id.rvOrdersList)
        bottomNav = findViewById(R.id.bottomNav)
        tabOngoing = findViewById(R.id.tabOngoing)
        tabHistory = findViewById(R.id.tabHistory)
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(
            currentList,
            onTrackClick = { order ->
                Toast.makeText(this, "Tracking: ${order.orderNumber}", Toast.LENGTH_SHORT).show()
            },
            onItemClick = { order ->
                Toast.makeText(this, "Order: ${order.restaurantName}", Toast.LENGTH_SHORT).show()
            }
        )
        rvOrdersList.layoutManager = LinearLayoutManager(this)
        rvOrdersList.adapter = orderAdapter
    }

    private fun loadOrderData() {
        allOrdersList.addAll(
            listOf(
                OrderModel(1, "The Burger Loft", "Order #MK-92810", "On the way", "$32.40", true),
                OrderModel(2, "Artisan Pizza Co.", "Order #MK-92755", "Preparing", "$24.00", true),
                OrderModel(3, "Sushi Master", "Order #MK-92600", "Delivered", "$45.50", false),
                OrderModel(4, "Pasta House", "Order #MK-92500", "Delivered", "$18.75", false),
                OrderModel(5, "Wagyu Steak", "Order #MK-92400", "Delivered", "$67.90", false)
            )
        )

        // Pisahkan ongoing dan history
        for (order in allOrdersList) {
            if (order.isOngoing) {
                ongoingList.add(order)
            } else {
                historyList.add(order)
            }
        }

        // Default tampilkan ongoing
        currentList.addAll(ongoingList)
        orderAdapter.updateList(currentList)
    }

    private fun setupBottomNav() {
        bottomNav.selectedItemId = R.id.nav_orders

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_orders -> {
                    true
                }
                R.id.nav_favorites -> {
                    Toast.makeText(this, "Favorites", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupTabs() {
        tabOngoing.setOnClickListener {
            setTabActive(tabOngoing, tabHistory)
            currentList.clear()
            currentList.addAll(ongoingList)
            orderAdapter.updateList(currentList)
        }

        tabHistory.setOnClickListener {
            setTabActive(tabHistory, tabOngoing)
            currentList.clear()
            currentList.addAll(historyList)
            orderAdapter.updateList(currentList)
        }
    }

    private fun setTabActive(activeTab: TextView, inactiveTab: TextView) {
        activeTab.setTextColor(getColor(R.color.orange_primary))
        activeTab.setBackgroundResource(R.drawable.tab_selected)

        inactiveTab.setTextColor(getColor(R.color.brown_text))
        inactiveTab.setBackgroundResource(R.drawable.tab_unselected)
    }
}