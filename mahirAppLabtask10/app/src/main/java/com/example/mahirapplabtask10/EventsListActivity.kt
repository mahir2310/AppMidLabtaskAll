package com.example.mahirapplabtask10

import android.content.Intent
import android.os.Bundle
import android.widget.SearchView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import java.util.Locale

class EventsListActivity : AppCompatActivity() {

    private lateinit var adapter: EventAdapter
    private var selectedCategory: String = "All"
    private var currentQuery: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_events_list)
        applyInsets()
        setupToolbar()
        setupFilters()
        setupRecycler()
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.eventsRoot)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }
    }

    private fun setupToolbar() {
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun setupFilters() {
        val searchView = findViewById<SearchView>(R.id.searchView)
        searchView.queryHint = getString(R.string.search_events)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                currentQuery = query.orEmpty()
                filterEvents()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                currentQuery = newText.orEmpty()
                filterEvents()
                return true
            }
        })

        val chipGroup = findViewById<ChipGroup>(R.id.chipGroupCategories)
        listOf("All", "Tech", "Sports", "Cultural", "Academic", "Social").forEachIndexed { index, category ->
            val chip = Chip(this).apply {
                id = index + 100
                text = category
                isCheckable = true
                isCheckedIconVisible = false
                if (category == "All") isChecked = true
            }
            chipGroup.addView(chip)
        }
        chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            val checkedChip = checkedIds.firstOrNull()?.let { group.findViewById<Chip>(it) }
            selectedCategory = checkedChip?.text?.toString() ?: "All"
            filterEvents()
        }
    }

    private fun setupRecycler() {
        adapter = EventAdapter { event ->
            startActivity(Intent(this, EventDetailActivity::class.java).putExtra(EventDetailActivity.EXTRA_EVENT, event))
        }
        findViewById<RecyclerView>(R.id.recyclerEvents).apply {
            layoutManager = LinearLayoutManager(this@EventsListActivity)
            adapter = this@EventsListActivity.adapter
        }
        filterEvents()
    }

    private fun filterEvents() {
        val normalizedQuery = currentQuery.trim().lowercase(Locale.getDefault())
        val filtered = EventRepository.events.filter { event ->
            val matchesCategory = selectedCategory == "All" || event.category.equals(selectedCategory, ignoreCase = true)
            val matchesQuery = normalizedQuery.isBlank() ||
                event.title.lowercase(Locale.getDefault()).contains(normalizedQuery) ||
                event.venue.lowercase(Locale.getDefault()).contains(normalizedQuery) ||
                event.category.lowercase(Locale.getDefault()).contains(normalizedQuery)
            matchesCategory && matchesQuery
        }
        adapter.submitList(filtered)
    }
}
