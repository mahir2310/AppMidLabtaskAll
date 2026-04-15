package com.example.mahirapplabtask10

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

data class Seat(
    val label: String,
    var state: SeatState
)

enum class SeatState {
    AVAILABLE,
    BOOKED,
    SELECTED
}

class SeatAdapter(
    private val context: Context,
    private val seats: MutableList<Seat>,
    private val onSelectionChanged: () -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = seats.size

    override fun getItem(position: Int): Seat = seats[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_seat, parent, false)
        val seat = getItem(position)
        val label = view.findViewById<TextView>(R.id.tvSeatLabel)
        label.text = seat.label
        label.background = when (seat.state) {
            SeatState.AVAILABLE -> context.getDrawable(R.drawable.bg_seat_available)
            SeatState.BOOKED -> context.getDrawable(R.drawable.bg_seat_booked)
            SeatState.SELECTED -> context.getDrawable(R.drawable.bg_seat_selected)
        }
        return view
    }

    fun toggleSeat(position: Int) {
        val seat = seats[position]
        if (seat.state == SeatState.BOOKED) return
        seat.state = if (seat.state == SeatState.SELECTED) SeatState.AVAILABLE else SeatState.SELECTED
        notifyDataSetChanged()
        onSelectionChanged()
    }

    fun selectedCount(): Int = seats.count { it.state == SeatState.SELECTED }
}
