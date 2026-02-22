package data

import com.example.lab2mobile.R


object ArtworkRepository {
    val artworks: List<Artwork> = listOf(
        Artwork(R.drawable.art_1, R.string.art1_title, R.string.art1_author, 1650),
        Artwork(R.drawable.art_2, R.string.art2_title, R.string.art2_author, 1884),
        Artwork(R.drawable.art_3, R.string.art3_title, R.string.art3_author, 1624)
    )
}