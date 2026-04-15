package com.example.mahirapplabtask10

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class EventAdapter(
    private val onEventClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    private val items = mutableListOf<Event>()

    fun submitList(events: List<Event>) {
        items.clear()
        items.addAll(events)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_event, parent, false)
        return EventViewHolder(view, onEventClick)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class EventViewHolder(
        itemView: View,
        private val onEventClick: (Event) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val imageBanner: ImageView = itemView.findViewById(R.id.ivEventBanner)
        private val textTitle: TextView = itemView.findViewById(R.id.tvEventTitle)
        private val textDate: TextView = itemView.findViewById(R.id.tvEventDate)
        private val textVenue: TextView = itemView.findViewById(R.id.tvEventVenue)
        private val textSeats: TextView = itemView.findViewById(R.id.tvEventSeats)
        private val textPrice: TextView = itemView.findViewById(R.id.tvEventPrice)
        private val buttonOpen: MaterialButton = itemView.findViewById(R.id.btnOpenEvent)

        fun bind(event: Event) {
            imageBanner.setImageResource(event.imageRes)
            textTitle.text = event.title
            textDate.text = itemView.context.getString(R.string.event_extra_info, event.date, event.time)
            textVenue.text = event.venue
            textSeats.text = itemView.context.getString(R.string.available_seats_format, event.availableSeats)
            textPrice.text = itemView.context.getString(R.string.event_price_format, event.price)

            itemView.setOnClickListener { onEventClick(event) }
            buttonOpen.setOnClickListener { onEventClick(event) }
        }
    }
}
