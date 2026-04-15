package com.example.mahirapplabtask71

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.GridView
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var gridView: GridView
    private lateinit var selectionToolbar: LinearLayoutCompat
    private lateinit var selectedCountTextView: TextView
    private lateinit var deleteButton: ImageButton
    private lateinit var shareButton: ImageButton
    private lateinit var addPhotoFab: FloatingActionButton
    private lateinit var allButton: Button
    private lateinit var natureButton: Button
    private lateinit var cityButton: Button
    private lateinit var animalsButton: Button
    private lateinit var foodButton: Button
    private lateinit var travelButton: Button
    private lateinit var categoryButtons: List<Button>

    private val allPhotos = mutableListOf<Photo>()
    private val visiblePhotos = mutableListOf<Photo>()
    private lateinit var photoAdapter: PhotoAdapter
    private var currentCategory = CATEGORY_ALL
    private var nextPhotoId = 1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        bindViews()
        applyInsets()
        seedPhotos()
        setupGrid()
        setupCategoryTabs()
        setupSelectionActions()
        setupFab()
        onBackPressedDispatcher.addCallback(this) {
            if (photoAdapter.isSelectionMode) {
                exitSelectionMode()
            } else {
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            }
        }
        filterPhotos(CATEGORY_ALL)
    }

    private fun bindViews() {
        gridView = findViewById(R.id.photoGridView)
        selectionToolbar = findViewById(R.id.selectionToolbar)
        selectedCountTextView = findViewById(R.id.selectedCountTextView)
        deleteButton = findViewById(R.id.deleteButton)
        shareButton = findViewById(R.id.shareButton)
        addPhotoFab = findViewById(R.id.addPhotoFab)
        allButton = findViewById(R.id.allButton)
        natureButton = findViewById(R.id.natureButton)
        cityButton = findViewById(R.id.cityButton)
        animalsButton = findViewById(R.id.animalsButton)
        foodButton = findViewById(R.id.foodButton)
        travelButton = findViewById(R.id.travelButton)
        categoryButtons = listOf(
            allButton,
            natureButton,
            cityButton,
            animalsButton,
            foodButton,
            travelButton
        )
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupGrid() {
        photoAdapter = PhotoAdapter(this, visiblePhotos)
        gridView.adapter = photoAdapter

        gridView.setOnItemClickListener { _, _, position, _ ->
            val photo = photoAdapter.getItem(position)
            if (photoAdapter.isSelectionMode) {
                toggleSelection(photo)
            } else {
                openFullscreen(photo.resourceId)
            }
        }

        gridView.setOnItemLongClickListener { _, _, position, _ ->
            if (!photoAdapter.isSelectionMode) {
                enterSelectionMode()
            }
            toggleSelection(photoAdapter.getItem(position))
            true
        }
    }

    private fun setupCategoryTabs() {
        listOf(
            allButton to CATEGORY_ALL,
            natureButton to CATEGORY_NATURE,
            cityButton to CATEGORY_CITY,
            animalsButton to CATEGORY_ANIMALS,
            foodButton to CATEGORY_FOOD,
            travelButton to CATEGORY_TRAVEL
        ).forEach { (button, category) ->
            button.setOnClickListener { filterPhotos(category) }
        }
    }

    private fun setupSelectionActions() {
        deleteButton.setOnClickListener {
            val selectedPhotos = allPhotos.filter { it.isSelected }
            val deletedCount = selectedPhotos.size
            if (deletedCount == 0) {
                Toast.makeText(this, R.string.no_photos_selected, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            allPhotos.removeAll(selectedPhotos.toSet())
            exitSelectionMode()
            filterPhotos(currentCategory)
            Toast.makeText(
                this,
                getString(R.string.photos_deleted_message, deletedCount),
                Toast.LENGTH_SHORT
            ).show()
        }

        shareButton.setOnClickListener {
            val selectedPhotos = allPhotos.filter { it.isSelected }
            if (selectedPhotos.isEmpty()) {
                Toast.makeText(this, R.string.no_photos_selected, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val shareText = selectedPhotos.joinToString(separator = "\n") {
                "${it.title} (${it.category})"
            }

            startActivity(
                Intent.createChooser(
                    Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, shareText)
                    },
                    getString(R.string.share_photos)
                )
            )
        }
    }

    private fun setupFab() {
        addPhotoFab.setOnClickListener { addRandomPhoto() }
    }

    private fun addRandomPhoto() {
        val template = photoTemplates.random()
        val photo = Photo(
            id = nextPhotoId++,
            resourceId = template.resourceId,
            title = "${template.title} ${Random.nextInt(100, 999)}",
            category = template.category
        )
        allPhotos.add(0, photo)
        filterPhotos(currentCategory)
        Toast.makeText(
            this,
            getString(R.string.photo_added_message, photo.title),
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun openFullscreen(imageResId: Int) {
        startActivity(
            Intent(this, FullscreenActivity::class.java).apply {
                putExtra(FullscreenActivity.EXTRA_IMAGE_RES_ID, imageResId)
            }
        )
    }

    private fun toggleSelection(photo: Photo) {
        photo.isSelected = !photo.isSelected
        updateSelectionUi()
    }

    private fun enterSelectionMode() {
        photoAdapter.isSelectionMode = true
        selectionToolbar.visibility = View.VISIBLE
        updateSelectionUi()
    }

    private fun exitSelectionMode() {
        allPhotos.forEach { it.isSelected = false }
        photoAdapter.isSelectionMode = false
        selectionToolbar.visibility = View.GONE
        selectedCountTextView.text = getString(R.string.selected_count, 0)
        photoAdapter.notifyDataSetChanged()
    }

    private fun updateSelectionUi() {
        val selectedCount = allPhotos.count { it.isSelected }
        if (photoAdapter.isSelectionMode && selectedCount == 0) {
            exitSelectionMode()
            return
        }

        selectedCountTextView.text = getString(R.string.selected_count, selectedCount)
        photoAdapter.notifyDataSetChanged()
    }

    private fun filterPhotos(category: String) {
        currentCategory = category
        visiblePhotos.clear()
        visiblePhotos.addAll(
            if (category == CATEGORY_ALL) {
                allPhotos
            } else {
                allPhotos.filter { it.category == category }
            }
        )
        updateCategoryButtonStates()
        photoAdapter.notifyDataSetChanged()
    }

    private fun updateCategoryButtonStates() {
        categoryButtons.forEach { button ->
            val isSelected = button.tag == currentCategory
            button.isSelected = isSelected
            button.alpha = if (isSelected) 1f else 0.78f
        }
    }

    private fun seedPhotos() {
        allPhotos.clear()
        photoTemplates.forEach { template ->
            allPhotos.add(template.copy(id = nextPhotoId++))
        }
    }
    companion object {
        private const val CATEGORY_ALL = "All"
        private const val CATEGORY_NATURE = "Nature"
        private const val CATEGORY_CITY = "City"
        private const val CATEGORY_ANIMALS = "Animals"
        private const val CATEGORY_FOOD = "Food"
        private const val CATEGORY_TRAVEL = "Travel"

        private val photoTemplates = listOf(
            Photo(0, R.drawable.photo1, "Forest Trail", CATEGORY_NATURE),
            Photo(0, R.drawable.photo2, "City Lights", CATEGORY_CITY),
            Photo(0, R.drawable.photo3, "Golden Pup", CATEGORY_ANIMALS),
            Photo(0, R.drawable.photo4, "Street Bites", CATEGORY_FOOD),
            Photo(0, R.drawable.photo5, "Mountain Escape", CATEGORY_TRAVEL),
            Photo(0, R.drawable.photo6, "Lake Breeze", CATEGORY_NATURE),
            Photo(0, R.drawable.photo7, "Metro Mood", CATEGORY_CITY),
            Photo(0, R.drawable.photo9, "Curious Cat", CATEGORY_ANIMALS),
            Photo(0, R.drawable.photo10, "Fresh Dessert", CATEGORY_FOOD),
            Photo(0, R.drawable.photo11, "Island Stop", CATEGORY_TRAVEL),
            Photo(0, R.drawable.photo12, "Rainy Woods", CATEGORY_NATURE),
            Photo(0, R.drawable.photo13, "Skyline Walk", CATEGORY_CITY),
            Photo(0, R.drawable.photo14, "Safari Moment", CATEGORY_ANIMALS),
            Photo(0, R.drawable.photo15, "Cafe Table", CATEGORY_FOOD)
        )
    }
}
