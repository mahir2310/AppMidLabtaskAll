package com.example.mahirapplabtask10

object EventRepository {

    private val speakerPool = listOf(
        Speaker("Dr. Sara Ahmed", "Dean, Faculty of Engineering", R.drawable.speaker_one),
        Speaker("Nabil Rahman", "Senior Android Engineer", R.drawable.speaker_two),
        Speaker("Farhana Kabir", "Startup Program Lead", R.drawable.speaker_three),
        Speaker("Tanvir Islam", "AI Research Fellow", R.drawable.speaker_four)
    )

    val events: List<Event> = listOf(
        Event(
            id = 1,
            title = "Innovation Summit 2026",
            date = "2026-04-18",
            time = "10:00 AM",
            venue = "Main Auditorium",
            category = "Tech",
            description = "A full-day summit on emerging campus innovations, product design, and AI-led research. Students will join keynote sessions, startup showcases, and a live prototyping challenge.",
            price = 15.0,
            totalSeats = 48,
            availableSeats = 34,
            imageRes = R.drawable.event_banner_tech,
            organizer = "Department of Computer Science",
            galleryImages = listOf(R.drawable.event_banner_tech, R.drawable.gallery_one, R.drawable.gallery_two),
            speakers = listOf(speakerPool[1], speakerPool[3])
        ),
        Event(
            id = 2,
            title = "Inter-University Football Fest",
            date = "2026-04-20",
            time = "04:00 PM",
            venue = "Central Field",
            category = "Sports",
            description = "Cheer for university teams in a high-energy football tournament featuring opening performances, fan zones, and prize giveaways throughout the evening.",
            price = 8.0,
            totalSeats = 48,
            availableSeats = 22,
            imageRes = R.drawable.event_banner_sports,
            organizer = "Sports Club",
            galleryImages = listOf(R.drawable.event_banner_sports, R.drawable.gallery_three, R.drawable.gallery_four),
            speakers = listOf(speakerPool[0], speakerPool[2])
        ),
        Event(
            id = 3,
            title = "Spring Cultural Evening",
            date = "2026-04-22",
            time = "06:30 PM",
            venue = "Open Air Stage",
            category = "Cultural",
            description = "An evening of music, dance, poetry, and drama celebrating campus creativity. The program includes student performances and alumni guest appearances.",
            price = 10.0,
            totalSeats = 48,
            availableSeats = 28,
            imageRes = R.drawable.event_banner_cultural,
            organizer = "Cultural Affairs Committee",
            galleryImages = listOf(R.drawable.event_banner_cultural, R.drawable.gallery_five, R.drawable.gallery_six),
            speakers = listOf(speakerPool[2], speakerPool[0])
        ),
        Event(
            id = 4,
            title = "Research Poster Showcase",
            date = "2026-04-25",
            time = "11:00 AM",
            venue = "Library Hall",
            category = "Academic",
            description = "Browse student and faculty research posters across science, business, arts, and engineering with judging panels and mentoring sessions.",
            price = 5.0,
            totalSeats = 48,
            availableSeats = 31,
            imageRes = R.drawable.event_banner_academic,
            organizer = "Office of Research",
            galleryImages = listOf(R.drawable.event_banner_academic, R.drawable.gallery_two, R.drawable.gallery_three),
            speakers = listOf(speakerPool[3], speakerPool[0])
        ),
        Event(
            id = 5,
            title = "Campus Volunteer Meetup",
            date = "2026-04-27",
            time = "02:00 PM",
            venue = "Student Center",
            category = "Social",
            description = "Meet social impact clubs and sign up for community service drives, fundraising campaigns, and mentoring programs for local schools.",
            price = 0.0,
            totalSeats = 48,
            availableSeats = 40,
            imageRes = R.drawable.event_banner_social,
            organizer = "Student Welfare Office",
            galleryImages = listOf(R.drawable.event_banner_social, R.drawable.gallery_four, R.drawable.gallery_one),
            speakers = listOf(speakerPool[0], speakerPool[2])
        ),
        Event(
            id = 6,
            title = "Cybersecurity Bootcamp",
            date = "2026-05-02",
            time = "09:30 AM",
            venue = "Lab 7B",
            category = "Tech",
            description = "Hands-on workshops covering web security, secure coding, ethical hacking basics, and practical defense strategies for developers.",
            price = 20.0,
            totalSeats = 48,
            availableSeats = 18,
            imageRes = R.drawable.event_banner_tech_alt,
            organizer = "IEEE Student Branch",
            galleryImages = listOf(R.drawable.event_banner_tech_alt, R.drawable.gallery_six, R.drawable.gallery_five),
            speakers = listOf(speakerPool[1], speakerPool[3])
        ),
        Event(
            id = 7,
            title = "Debate Championship Finals",
            date = "2026-05-05",
            time = "03:00 PM",
            venue = "Seminar Room 2",
            category = "Academic",
            description = "Top university debate teams compete in the final round, followed by judge feedback, awards, and a networking session for participants.",
            price = 6.0,
            totalSeats = 48,
            availableSeats = 26,
            imageRes = R.drawable.event_banner_academic_alt,
            organizer = "Debating Society",
            galleryImages = listOf(R.drawable.event_banner_academic_alt, R.drawable.gallery_two, R.drawable.gallery_five),
            speakers = listOf(speakerPool[2], speakerPool[1])
        ),
        Event(
            id = 8,
            title = "Alumni Networking Mixer",
            date = "2026-05-08",
            time = "05:30 PM",
            venue = "Business Lounge",
            category = "Social",
            description = "Connect with alumni, faculty, and graduating students in a guided networking mixer focused on internships, careers, and entrepreneurship.",
            price = 12.0,
            totalSeats = 48,
            availableSeats = 35,
            imageRes = R.drawable.event_banner_social_alt,
            organizer = "Career Development Center",
            galleryImages = listOf(R.drawable.event_banner_social_alt, R.drawable.gallery_three, R.drawable.gallery_four),
            speakers = listOf(speakerPool[0], speakerPool[3])
        )
    )

    fun featuredEvent(): Event = events.first()

    fun findById(id: Int): Event = events.first { it.id == id }
}
