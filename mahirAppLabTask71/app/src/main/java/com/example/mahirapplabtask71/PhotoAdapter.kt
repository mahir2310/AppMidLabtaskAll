package com.example.mahirapplabtask71

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView

class PhotoAdapter(
    context: Context,
    private val photos: MutableList<Photo>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)
    var isSelectionMode: Boolean = false
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun getCount(): Int = photos.size

    override fun getItem(position: Int): Photo = photos[position]

    override fun getItemId(position: Int): Long = photos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: inflater.inflate(R.layout.item_photo, parent, false)
        val photo = getItem(position)

        view.findViewById<ImageView>(R.id.photoImageView).setImageResource(photo.resourceId)
        view.findViewById<TextView>(R.id.photoTitleTextView).text = photo.title

        view.findViewById<CheckBox>(R.id.photoCheckBox).apply {
            visibility = if (isSelectionMode) View.VISIBLE else View.GONE
            isChecked = photo.isSelected
        }

        return view
    }
}
