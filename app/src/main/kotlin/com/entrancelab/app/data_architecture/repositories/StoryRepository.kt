package com.entrancelab.app.data_architecture.repositories

import com.entrancelab.app.data_architecture.models.Story

class StoryRepository(
    private val store: InMemoryDataStore
) {

    fun create(story: Story): Boolean {
        synchronized(store.lock) {
            if (store.stories.containsKey(story.id)) {
                return false
            }

            store.stories[story.id] = story
            return true
        }
    }

    fun getById(id: String): Story? {
        synchronized(store.lock) {
            return store.stories[id]
        }
    }

    fun getAll(): List<Story> {
        synchronized(store.lock) {
            return store.stories.values.toList()
        }
    }

    fun getByWorldId(worldId: String): List<Story> {
        synchronized(store.lock) {
            return store.stories.values.filter {
                it.worldId == worldId
            }
        }
    }

    fun getByCharacterId(characterId: String): List<Story> {
        synchronized(store.lock) {
            return store.stories.values.filter {
                characterId in it.characterIds
            }
        }
    }

    fun update(story: Story): Boolean {
        synchronized(store.lock) {
            if (!store.stories.containsKey(story.id)) {
                return false
            }

            store.stories[story.id] = story.copy(
                updatedAt = System.currentTimeMillis()
            )

            return true
        }
    }

    fun delete(id: String): Boolean {
        synchronized(store.lock) {
            val removed = store.stories.remove(id) != null

            if (removed) {
                store.characters.replaceAll { _, character ->
                    character.copy(
                        storyIds = character.storyIds.filterNot {
                            it == id
                        },
                        updatedAt = System.currentTimeMillis()
                    )
                }

                store.worlds.replaceAll { _, world ->
                    world.copy(
                        storyIds = world.storyIds.filterNot {
                            it == id
                        },
                        updatedAt = System.currentTimeMillis()
                    )
                }
            }

            return removed
        }
    }

}
