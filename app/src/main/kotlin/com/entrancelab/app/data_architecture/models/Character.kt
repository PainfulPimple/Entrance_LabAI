package com.entrancelab.app.data_architecture.models

import java.util.UUID

data class Character(

    val id: String = UUID.randomUUID().toString(),

    // Identity
    val name: String,
    val title: String = "",
    val aliases: List<String> = emptyList(),

    // Character profile
    val age: String = "",
    val gender: String = "",
    val species: String = "",
    val appearance: String = "",
    val personality: String = "",
    val background: String = "",
    val dialogueStyle: String = "",

    // Narrative attributes
    val role: String = "",
    val occupation: String = "",
    val abilities: List<String> = emptyList(),
    val skills: List<String> = emptyList(),

    // Relationships
    val relationshipIds: List<String> = emptyList(),

    // Ownership and association
    val creatorId: String = "",
    val storyIds: List<String> = emptyList(),
    val worldId: String? = null,

    // Metadata
    val tags: List<String> = emptyList(),
    val imageUri: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
