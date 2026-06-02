package com.smk.makankuy

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.chip.Chip

class HomeActivity : AppCompatActivity() {

    private lateinit var rvFoodList: RecyclerView
    private lateinit var foodAdapter: FoodAdapter
    private lateinit var bottomNav: BottomNavigationView
    private val allFoodList = mutableListOf<FoodModel>()
    private val currentList = mutableListOf<FoodModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initViews()
        setupRecyclerView()
        loadFoodData()
        setupBottomNav()
        setupChips()
        setupViewAll()
    }

    private fun initViews() {
        rvFoodList = findViewById(R.id.rvFoodList)
        bottomNav = findViewById(R.id.bottomNav)
    }

    private fun setupRecyclerView() {
        foodAdapter = FoodAdapter(
            currentList,
            onItemClick = { food ->
                Toast.makeText(this, food.name, Toast.LENGTH_SHORT).show()
            },
            onAddToCart = { food ->
                Toast.makeText(this, "${food.name} added to cart!", Toast.LENGTH_SHORT).show()
            }
        )
        rvFoodList.layoutManager = LinearLayoutManager(this)
        rvFoodList.adapter = foodAdapter
    }

    private fun loadFoodData() {
        allFoodList.addAll(
            listOf(
                FoodModel(1, "Salmon Poke Bowl", "Fresh salmon, avocado & rice", "Rp 45.000", "Food"),
                FoodModel(2, "Berry Pancake Stack", "Triple stack with maple syrup", "Rp 38.000", "Food"),
                FoodModel(3, "Wagyu Cheese Burger", "Premium beef & truffle oil", "Rp 65.000", "Food"),
                FoodModel(4, "Mango Smoothie", "Fresh mango with yogurt", "Rp 22.000", "Drink"),
                FoodModel(5, "Avocado Coffee", "Creamy avocado with espresso", "Rp 28.000", "Drink"),
                FoodModel(6, "Matcha Latte", "Premium Japanese matcha", "Rp 25.000", "Drink"),
                FoodModel(7, "French Fries", "Crispy with cheese sauce", "Rp 18.000", "Snack"),
                FoodModel(8, "Chicken Popcorn", "Crispy chicken bites", "Rp 20.000", "Snack"),
                FoodModel(9, "Spring Rolls", "Vegetable spring rolls", "Rp 15.000", "Snack")
            )
        )
        currentList.addAll(allFoodList)
        foodAdapter.updateList(currentList)
    }

    private fun setupBottomNav() {
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    true
                }
                R.id.nav_orders -> {
                    startActivity(Intent(this, OrdersActivity::class.java))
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

    private fun setupChips() {
        val chipAll = findViewById<Chip>(R.id.chipAll)
        val chipFood = findViewById<Chip>(R.id.chipFood)
        val chipDrink = findViewById<Chip>(R.id.chipDrink)
        val chipSnack = findViewById<Chip>(R.id.chipSnack)

        chipAll.setOnClickListener {
            setChipActive(chipAll, chipFood, chipDrink, chipSnack)
            filterFood("All")
        }

        chipFood.setOnClickListener {
            setChipActive(chipFood, chipAll, chipDrink, chipSnack)
            filterFood("Food")
        }

        chipDrink.setOnClickListener {
            setChipActive(chipDrink, chipAll, chipFood, chipSnack)
            filterFood("Drink")
        }

        chipSnack.setOnClickListener {
            setChipActive(chipSnack, chipAll, chipFood, chipDrink)
            filterFood("Snack")
        }
    }

    private fun filterFood(category: String) {
        currentList.clear()
        currentList.addAll(
            if (category == "All") {
                allFoodList
            } else {
                allFoodList.filter { it.category == category }
            }
        )
        foodAdapter.updateList(currentList)
    }

    private fun setChipActive(activeChip: Chip, vararg otherChips: Chip) {
        activeChip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(getColor(R.color.orange_primary))
        activeChip.setTextColor(getColor(android.R.color.white))

        for (chip in otherChips) {
            chip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(getColor(android.R.color.white))
            chip.setTextColor(getColor(R.color.brown_text))
        }
    }

    private fun setupViewAll() {
        val tvViewAll = findViewById<TextView>(R.id.tvViewAll)
        tvViewAll.setOnClickListener {
            Toast.makeText(this, "All popular food", Toast.LENGTH_SHORT).show()
        }
    }
}