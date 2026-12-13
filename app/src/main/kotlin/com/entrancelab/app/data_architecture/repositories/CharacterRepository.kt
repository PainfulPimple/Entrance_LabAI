package com.entrancelab.app.data_architecture.repositories

import com.entrancelab.app.data_architecture.models.Character

class CharacterRepository(
    private val store: InMemoryDataStore
) {

    fun create(character: Character): Boolean {
        synchronized(store.lock) {
            if (store.characters.containsKey(character.id)) {
                return false
            }

            store.characters[character.id] = character
            return true
        }
    }

    fun getById(id: String): Character? {
        synchronized(store.lock) {
            return store.characters[id]
        }
    }

    fun getAll(): List<Character> {
        synchronized(store.lock) {
            return store.characters.values.toList()
        }
    }

    fun getByWorldId(worldId: String): List<Character> {
        synchronized(store.lock) {
            return store.characters.values.filter {
                it.worldId == worldId
            }
        }
    }

    fun getByStoryId(storyId: String): List<Character> {
        synchronized(store.lock) {
            return store.characters.values.filter {
                storyId in it.storyIds
            }
        }
    }

    fun update(character: Character): Boolean {
        synchronized(store.lock) {
            if (!store.characters.containsKey(character.id)) {
                return false
            }

            store.characters[character.id] = character.copy(
                updatedAt = System.currentTimeMillis()
            )

            return true
        }
    }

    fun delete(id: String): Boolean {
        synchronized(store.lock) {
            val removed = store.characters.remove(id) != null

            if (removed) {
                store.stories.replaceAll { _, story ->
                    story.copy(
                        characterIds = story.characterIds.filterNot {
                            it == id
                        },
                        updatedAt = System.currentTimeMillis()
                    )
                }

                store.worlds.replaceAll { _, world ->
                    world.copy(
                        characterIds = world.characterIds.filterNot {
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
