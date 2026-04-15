package com.example.mahirapplabtask9

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private var isGridMode: Boolean = false,
    private val onAddToCart: (Product) -> Unit = {},
    private val onRemoveFromCart: (Product) -> Unit = {}
) : ListAdapter<Product, RecyclerView.ViewHolder>(ProductDiffCallback()) {

    companion object {
        private const val VIEW_TYPE_LIST = 0
        private const val VIEW_TYPE_GRID = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (isGridMode) VIEW_TYPE_GRID else VIEW_TYPE_LIST
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_GRID) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_product_grid, parent, false)
            GridViewHolder(view, onAddToCart)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_product_list, parent, false)
            ListViewHolder(view, onAddToCart, onRemoveFromCart)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val product = getItem(position)
        when (holder) {
            is ListViewHolder -> holder.bind(product)
            is GridViewHolder -> holder.bind(product)
        }
    }

    fun setGridMode(isGrid: Boolean) {
        isGridMode = isGrid
        notifyDataSetChanged()
    }

    inner class ListViewHolder(
        view: View,
        private val onAddToCart: (Product) -> Unit,
        private val onRemoveFromCart: (Product) -> Unit
    ) : RecyclerView.ViewHolder(view) {
        private val tvName: TextView = view.findViewById(R.id.tvName)
        private val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        private val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        private val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)
        private val btnAddCart: Button = view.findViewById(R.id.btnAddCart)

        fun bind(product: Product) {
            tvName.text = product.name
            tvPrice.text = "$${product.price}"
            tvCategory.text = product.category
            ratingBar.rating = product.rating

            btnAddCart.text = if (product.inCart) "Remove" else "Add to Cart"
            btnAddCart.setOnClickListener {
                if (product.inCart) {
                    product.inCart = false
                    onRemoveFromCart(product)
                } else {
                    product.inCart = true
                    onAddToCart(product)
                }
                btnAddCart.text = if (product.inCart) "Remove" else "Add to Cart"
            }
        }
    }

    inner class GridViewHolder(
        view: View,
        private val onAddToCart: (Product) -> Unit
    ) : RecyclerView.ViewHolder(view) {
        private val tvName: TextView = view.findViewById(R.id.tvGridName)
        private val tvPrice: TextView = view.findViewById(R.id.tvGridPrice)
        private val btnCartIcon: ImageButton = view.findViewById(R.id.btnGridCart)

        fun bind(product: Product) {
            tvName.text = product.name
            tvPrice.text = "$${product.price}"

            btnCartIcon.setOnClickListener {
                product.inCart = !product.inCart
                onAddToCart(product)
            }
        }
    }

    class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}