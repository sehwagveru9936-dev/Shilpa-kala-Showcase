package com.mindmatrix.shilpakala.model

object MockData {
    val sculptures = listOf(
        Sculpture(
            id = "1",
            title = "Divine Serenity",
            description = "A meticulously carved wooden masterpiece depicting a serene deity. The intricate details of the ornaments highlight traditional techniques.",
            artist = "Ramesh Artisan",
            imageUrl = "https://images.unsplash.com/photo-1605470216503-4f995fc1bfba?q=80&w=600&auto=format&fit=crop",
            material = "Teak Wood",
            price = "$1,200",
            state = "Tamil Nadu",
            country = "India"
        ),
        Sculpture(
            id = "2",
            title = "Stone Guardian",
            description = "A powerful guardian figure carved from a single block of sandstone, meant to stand at the entrance of a heritage home.",
            artist = "Siva Stonecrafts",
            imageUrl = "https://images.unsplash.com/photo-1549488344-c71c4228308d?q=80&w=600&auto=format&fit=crop",
            material = "Sandstone",
            price = "$2,500",
            state = "Rajasthan",
            country = "India"
        ),
        Sculpture(
            id = "3",
            title = "Lotus Bloom",
            description = "An abstract representation of a blooming lotus in white marble. Features smooth curves and a polished finish.",
            artist = "Anjali Murthy",
            imageUrl = "https://images.unsplash.com/photo-1578306869408-724391307b22?q=80&w=600&auto=format&fit=crop",
            material = "White Marble",
            price = "$850",
            state = "Tuscany",
            country = "Italy"
        ),
        Sculpture(
            id = "4",
            title = "Ancient Echo",
            description = "A replica of an ancient temple pillar bracket, showcasing mythical creatures and floral motifs in dense rosewood.",
            artist = "Kannan Woodworks",
            imageUrl = "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=600&auto=format&fit=crop",
            material = "Rosewood",
            price = "$3,100",
            state = "Bali",
            country = "Indonesia"
        ),
        Sculpture(
            id = "5",
            title = "Meditating Monk",
            description = "A minimalist carving of a monk in deep meditation. The simplicity of the form brings a sense of peace to any space.",
            artist = "Balu Sculptor",
            imageUrl = "https://images.unsplash.com/photo-1616422285623-146f39eb7e13?q=80&w=600&auto=format&fit=crop",
            material = "Soapstone",
            price = "$450",
            state = "Kyoto",
            country = "Japan"
        )
    )

    fun getSculptureById(id: String): Sculpture? {
        return sculptures.find { it.id == id }
    }
}
