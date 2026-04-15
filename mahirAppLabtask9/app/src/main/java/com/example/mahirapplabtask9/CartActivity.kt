package com.example.mahirapplabtask9

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: Button
    private var cartItems = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        supportActionBar?.title = "Shopping Cart"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        recyclerView = findViewById(R.id.recyclerViewCart)
        tvTotal = findViewById(R.id.tvTotal)
        btnCheckout = findViewById(R.id.btnCheckout)

        recyclerView.layoutManager = LinearLayoutManager(this)

        // Get cart items from intent or shared data
        cartItems = intent.getParcelableArrayListExtra("cartItems") ?: mutableListOf()

        if (cartItems.isEmpty()) {
            recyclerView.adapter = CartAdapter(cartItems)
        } else {
            recyclerView.adapter = CartAdapter(cartItems)
        }

        updateTotal()

        btnCheckout.setOnClickListener {
            // Implement checkout logic
            finish()
        }
    }

    private fun updateTotal() {
        val total = cartItems.sumOf { it.price }
        tvTotal.text = "Total: \$%.2f".format(total)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

