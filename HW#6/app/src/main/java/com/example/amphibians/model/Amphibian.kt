package com.example.amphibians.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents an amphibian entity from the remote API.
 *
 * @property name Common name of the amphibian
 * @property type Biological classification (e.g., Toad, Frog, Salamander)
 * @property description Detailed behavioral and habitat description
 * @property imgSrc Web URL to the photographic image
 */
@Serializable
data class Amphibian(
    val name: String,
    val type: String,
    val description: String,
    @SerialName("img_src")
    val imgSrc: String
)
