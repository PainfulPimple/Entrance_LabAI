package com.entrancelab.app.data_architecture.relationships

import java.util.UUID

data class StoryRelationship(

    val id: String = UUID.randomUUID().toString(),

    // Connected entities
    val storyId: String,
    val entityId: String,

    // Entity classification
    val entityType: StoryEntityType,

    // Relationship information
    val role: String = "",
    val description: String = "",

    // Relationship status
    val isActive: Boolean = true,

    // Metadata
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class StoryEntityType {
    CHARACTER,
    WORLD
}
