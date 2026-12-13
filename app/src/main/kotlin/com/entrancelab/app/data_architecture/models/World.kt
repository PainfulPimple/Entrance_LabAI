package com.entrancelab.app.data_architecture.models

import java.util.UUID

data class World(
    val id: String = UUID.randomUUID().toString(),

    // Basic information
    val name: String,
    val description: String = "",
    val genre: List<String> = emptyList(),

    // World-building
    val setting: String = "",
    val geography: String = "",
    val history: String = "",
    val lore: String = "",
    val cultures: List<String> = emptyList(),
    val factions: List<String> = emptyList(),

    // World rules
    val rules: String = "",
    val magicSystem: String = "",
    val technologyLevel: String = "",

    // Associations
    val creatorId: String = "",
    val storyIds: List<String> = emptyList(),
    val characterIds: List<String> = emptyList(),

    // Presentation
    val imageUri: String? = null,
    val tags: List<String> = emptyList(),

    // Metadata
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
