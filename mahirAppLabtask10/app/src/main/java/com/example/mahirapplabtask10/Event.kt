package com.example.mahirapplabtask10

import java.io.Serializable

data class Event(
    val id: Int,
    val title: String,
    val date: String,
    val time: String,
    val venue: String,
    val category: String,
    val description: String,
    val price: Double,
    val totalSeats: Int,
    val availableSeats: Int,
    val imageRes: Int,
    val organizer: String,
    val galleryImages: List<Int>,
    val speakers: List<Speaker>
) : Serializable

data class Speaker(
    val name: String,
    val designation: String,
    val photoRes: Int
) : Serializable
