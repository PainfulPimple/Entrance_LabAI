package com.entrancelab.app.data_architecture.models

import java.util.UUID

data class Story(
    val id: String = UUID.randomUUID().toString(),

    // Basic information
    val title: String,
    val description: String = "",
    val genre: List<String> = emptyList(),
    val language: String = "en",

    // Ownership
    val creatorId: String = "",

    // World association
    val worldId: String? = null,

    // Character associations
    val characterIds: List<String> = emptyList(),

    // Narrative content
    val chapters: List<String> = emptyList(),
    val currentChapterId: String? = null,

    // Story settings
    val status: StoryStatus = StoryStatus.DRAFT,
    val visibility: StoryVisibility = StoryVisibility.PRIVATE,

    // Presentation
    val coverImageUri: String? = null,
    val tags: List<String> = emptyList(),

    // Metadata
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class StoryStatus {
    DRAFT,
    ONGOING,
    COMPLETED,
    ARCHIVED
}

enum class StoryVisibility {
    PRIVATE,
    UNLISTED,
    PUBLIC
}
