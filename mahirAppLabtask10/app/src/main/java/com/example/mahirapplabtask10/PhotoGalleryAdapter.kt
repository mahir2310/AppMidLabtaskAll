package com.example.mahirapplabtask10

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class PhotoGalleryAdapter(
    private val images: List<Int>
) : RecyclerView.Adapter<PhotoGalleryAdapter.GalleryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalleryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_gallery_photo, parent, false) as ImageView
        return GalleryViewHolder(view)
    }

    override fun onBindViewHolder(holder: GalleryViewHolder, position: Int) {
        holder.imageView.setImageResource(images[position])
    }

    override fun getItemCount(): Int = images.size

    class GalleryViewHolder(val imageView: ImageView) : RecyclerView.ViewHolder(imageView)
}
