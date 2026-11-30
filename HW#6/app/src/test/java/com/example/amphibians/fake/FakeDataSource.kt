package com.example.amphibians.fake

import com.example.amphibians.model.Amphibian

object FakeDataSource {
    val amphibianList = listOf(
        Amphibian(
            name = "Great Basin Spadefoot",
            type = "Toad",
            description = "This toad spends most of its life underground.",
            imgSrc = "https://example.com/spadefoot.png"
        ),
        Amphibian(
            name = "Pacific Chorus Frog",
            type = "Frog",
            description = "Also known as the Pacific Treefrog.",
            imgSrc = "https://example.com/frog.png"
        )
    )
}
