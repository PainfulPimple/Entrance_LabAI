package com.entrancelab.app.data_architecture.repositories

import com.entrancelab.app.data_architecture.models.Character
import com.entrancelab.app.data_architecture.models.Story
import com.entrancelab.app.data_architecture.models.World

class InMemoryDataStore {

    internal val lock = Any()

    internal val characters =
        mutableMapOf<String, Character>()

    internal val stories =
        mutableMapOf<String, Story>()

    internal val worlds =
        mutableMapOf<String, World>()

}
