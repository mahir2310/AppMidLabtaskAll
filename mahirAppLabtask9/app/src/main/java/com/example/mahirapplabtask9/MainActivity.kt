package com.example.mahirapplabtask9

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var toolbar: Toolbar
    private lateinit var chipGroup: ChipGroup
    private lateinit var searchView: SearchView

    private var allProducts = mutableListOf<Product>()
    private var filteredProducts = mutableListOf<Product>()
    private var cartItems = mutableListOf<Product>()
    private var currentCategory = "All"
    private var isGridMode = false
    private var deletedItem: Pair<Int, Product>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        recyclerView = findViewById(R.id.recyclerView)
        chipGroup = findViewById(R.id.chipGroup)
        searchView = findViewById(R.id.searchView)

        // Initialize product data
        initializeProducts()

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ProductAdapter(
            isGridMode = false,
            onAddToCart = { product -> addToCart(product) },
            onRemoveFromCart = { product -> removeFromCart(product) }
        )
        recyclerView.adapter = adapter
        adapter.submitList(allProducts)

        // Setup category chips
        setupCategoryChips()

        // Setup search
        setupSearchView()

        // Setup ItemTouchHelper for swipe and drag
        setupItemTouchHelper()
    }

    private fun initializeProducts() {
        allProducts.addAll(
            listOf(
                Product(1, "Laptop", 900.0, "Electronics", 4.5f, 0),
                Product(2, "Shoes", 50.0, "Clothing", 4.0f, 0),
                Product(3, "Book", 20.0, "Books", 3.8f, 0),
                Product(4, "Smartphone", 700.0, "Electronics", 4.7f, 0),
                Product(5, "T-Shirt", 30.0, "Clothing", 4.2f, 0),
                Product(6, "Novel", 15.0, "Books", 4.3f, 0),
                Product(7, "Pizza", 12.0, "Food", 4.6f, 0),
                Product(8, "Teddy Bear", 25.0, "Toys", 4.1f, 0),
                Product(9, "Headphones", 150.0, "Electronics", 4.4f, 0),
                Product(10, "Jeans", 60.0, "Clothing", 4.0f, 0),
                Product(11, "Comic Book", 18.0, "Books", 4.2f, 0),
                Product(12, "Burger", 10.0, "Food", 4.5f, 0)
            )
        )
        filteredProducts.addAll(allProducts)
    }

    private fun setupCategoryChips() {
        val categories = listOf("All", "Electronics", "Clothing", "Books", "Food", "Toys")
        categories.forEach { category ->
            val chip = Chip(this).apply {
                text = category
                isCheckable = true
                if (category == "All") isChecked = true
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) {
                        currentCategory = category
                        filterByCategory()
                    }
                }
            }
            chipGroup.addView(chip)
        }
    }

    private fun setupSearchView() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filterBySearchAndCategory(newText ?: "")
                return true
            }
        })
    }

    private fun filterByCategory() {
        filteredProducts.clear()
        if (currentCategory == "All") {
            filteredProducts.addAll(allProducts)
        } else {
            filteredProducts.addAll(allProducts.filter { it.category == currentCategory })
        }
        adapter.submitList(filteredProducts.toList())
    }

    private fun filterBySearchAndCategory(query: String) {
        filteredProducts.clear()
        var filtered = if (currentCategory == "All") {
            allProducts.filter { it.name.contains(query, ignoreCase = true) }
        } else {
            allProducts.filter {
                it.category == currentCategory && it.name.contains(query, ignoreCase = true)
            }
        }
        filteredProducts.addAll(filtered)
        adapter.submitList(filteredProducts.toList())
    }

    private fun setupItemTouchHelper() {
        val itemTouchCallback = object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                val fromPosition = viewHolder.adapterPosition
                val toPosition = target.adapterPosition
                val item = filteredProducts.removeAt(fromPosition)
                filteredProducts.add(toPosition, item)
                adapter.submitList(filteredProducts.toList())
                return true
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val deletedProduct = filteredProducts[position]
                deletedItem = Pair(position, deletedProduct)
                filteredProducts.removeAt(position)
                adapter.submitList(filteredProducts.toList())

                Snackbar.make(recyclerView, "${deletedProduct.name} removed", Snackbar.LENGTH_LONG)
                    .setAction("UNDO") {
                        filteredProducts.add(deletedItem!!.first, deletedItem!!.second)
                        adapter.submitList(filteredProducts.toList())
                        deletedItem = null
                    }
                    .show()
            }
        }
        ItemTouchHelper(itemTouchCallback).attachToRecyclerView(recyclerView)
    }

    private fun addToCart(product: Product) {
        if (!cartItems.contains(product)) {
            cartItems.add(product)
        }
        updateCartBadge()
    }

    private fun removeFromCart(product: Product) {
        cartItems.remove(product)
        updateCartBadge()
    }

    private fun updateCartBadge() {
        invalidateOptionsMenu()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)

        // Update cart badge
        val cartItem = menu?.findItem(R.id.action_cart)
        if (cartItems.isNotEmpty()) {
            cartItem?.title = "Cart (${cartItems.size})"
        } else {
            cartItem?.title = "Cart"
        }

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_cart -> {
                val intent = android.content.Intent(this, CartActivity::class.java)
                intent.putParcelableArrayListExtra("cartItems", cartItems as ArrayList)
                startActivity(intent)
                true
            }
            R.id.action_toggle_view -> {
                isGridMode = !isGridMode
                adapter.setGridMode(isGridMode)
                recyclerView.layoutManager = if (isGridMode) {
                    GridLayoutManager(this, 2)
                } else {
                    LinearLayoutManager(this)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}