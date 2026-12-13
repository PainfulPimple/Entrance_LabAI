package com.entrancelab.app.data_architecture.repositories

import com.entrancelab.app.data_architecture.models.World

class WorldRepository(
    private val store: InMemoryDataStore
) {

    fun create(world: World): Boolean {
        synchronized(store.lock) {
            if (store.worlds.containsKey(world.id)) {
                return false
            }

            store.worlds[world.id] = world
            return true
        }
    }

    fun getById(id: String): World? {
        synchronized(store.lock) {
            return store.worlds[id]
        }
    }

    fun getAll(): List<World> {
        synchronized(store.lock) {
            return store.worlds.values.toList()
        }
    }

    fun getByCharacterId(characterId: String): List<World> {
        synchronized(store.lock) {
            return store.worlds.values.filter {
                characterId in it.characterIds
            }
        }
    }

    fun getByStoryId(storyId: String): List<World> {
        synchronized(store.lock) {
            return store.worlds.values.filter {
                storyId in it.storyIds
            }
        }
    }

    fun update(world: World): Boolean {
        synchronized(store.lock) {
            if (!store.worlds.containsKey(world.id)) {
                return false
            }

            store.worlds[world.id] = world.copy(
                updatedAt = System.currentTimeMillis()
            )

            return true
        }
    }

    fun delete(id: String): Boolean {
        synchronized(store.lock) {
            val removed = store.worlds.remove(id) != null

            if (removed) {
                store.characters.replaceAll { _, character ->
                    if (character.worldId == id) {
                        character.copy(
                            worldId = null,
                            updatedAt = System.currentTimeMillis()
                        )
                    } else {
                        character
                    }
                }

                store.stories.replaceAll { _, story ->
                    if (story.worldId == id) {
                        story.copy(
                            worldId = null,
                            updatedAt = System.currentTimeMillis()
                        )
                    } else {
                        story
                    }
                }
            }

            return removed
        }
    }

}
