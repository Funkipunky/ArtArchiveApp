package com.mexiti.catphotoapp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArtResponse(
    val data: List<Artwork>,
    val config: ArtConfig
)

@Serializable
data class Artwork(
    val id: Int,
    val title: String,
    @SerialName("image_id")
    val imageId: String?,
    @SerialName("artist_display")
    val artistDisplay: String
)

@Serializable
data class ArtConfig(
    @SerialName("iiif_url")
    val iiifUrl: String
)
