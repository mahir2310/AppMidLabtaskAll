# Quick Start Guide - E-Commerce App

## How to Run
1. Open project in Android Studio
2. Click Build → Rebuild Project (should show BUILD SUCCESSFUL)
3. Click Run → Run 'app' to deploy to emulator/device

## Features Overview

### Main Screen (MainActivity)
- **Toolbar**: Shows app title "E-Commerce Store"
- **Search Bar**: Type product name to filter
- **Category Chips**: Select from All, Electronics, Clothing, Books, Food, Toys
- **View Toggle Button**: Switch between list ↔ grid layouts
- **Cart Icon**: Shows badge with number of items in cart

### Product List View
- Product name (bold)
- Category tag
- 5-star rating
- Price (green)
- "Add to Cart" button

### Product Grid View
- 2 columns
- Product image placeholder
- Product name (truncated)
- Price
- Cart icon button

### Gestures
- **Swipe Left/Right on Product**: Delete with undo option
- **Drag Product Up/Down**: Reorder list
- **Tap Search**: Type to filter products
- **Tap Category Chip**: Filter by category
- **Tap View Toggle**: Switch list/grid mode
- **Tap Cart Icon**: Open shopping cart

### Shopping Cart
- Lists all added items
- Shows total price
- Remove button on each item
- Checkout button (exits app)

## Sample Data
Pre-loaded with 12 products:
- **Electronics**: Laptop ($900), Smartphone ($700), Headphones ($150)
- **Clothing**: Shoes ($50), T-Shirt ($30), Jeans ($60)
- **Books**: Book ($20), Novel ($15), Comic Book ($18)
- **Food**: Pizza ($12), Burger ($10)
- **Toys**: Teddy Bear ($25)

## Key Code Files

### Activities
- `MainActivity.kt` - Main screen with filtering and view management
- `CartActivity.kt` - Shopping cart display

### Adapters
- `ProductAdapter.kt` - Main product list with dual viewholders
- `CartAdapter.kt` - Cart items display

### Models
- `Product.kt` - Product data class (Parcelable)

### Layouts
- `activity_main.xml` - Main screen layout
- `item_product_list.xml` - List item layout
- `item_product_grid.xml` - Grid item layout
- `activity_cart.xml` - Cart screen layout
- `item_cart.xml` - Cart item layout

## Troubleshooting

| Issue | Solution |
|-------|----------|
| App crashes on open | Check AndroidManifest.xml has both activities registered |
| RecyclerView not showing | Verify activity_main.xml has RecyclerView with id="@+id/recyclerView" |
| Products not visible | Ensure initializeProducts() is called in onCreate |
| Cart doesn't update | Check if Parcelable implementation in Product.kt is correct |
| Chips not appearing | Make sure Material library dependency is in build.gradle.kts |

## Dependencies Used
```kotlin
implementation(libs.androidx.core.ktx)
implementation(libs.androidx.appcompat)
implementation(libs.material)                    // For ChipGroup, Snackbar
implementation(libs.androidx.activity)
implementation(libs.androidx.constraintlayout)
implementation("androidx.recyclerview:recyclerview:1.4.0")
```

## Testing Checklist
- [ ] App launches without crashes
- [ ] RecyclerView displays all 12 products
- [ ] Search filters products correctly
- [ ] Category chips filter by category
- [ ] View toggle switches between list and grid
- [ ] Adding items to cart shows in badge
- [ ] Cart screen shows correct items and total
- [ ] Swiping product shows delete with undo
- [ ] Dragging reorders products
- [ ] Checkout button works (exits to main)

---
Ready for GitHub push! 🚀

