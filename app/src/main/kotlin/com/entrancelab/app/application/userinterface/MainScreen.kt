package com.entrancelab.app.application.userinterface

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.entrancelab.app.application.theme.AppColors
import com.entrancelab.app.data_architecture.models.Character
import com.entrancelab.app.data_architecture.models.Story
import com.entrancelab.app.data_architecture.models.World
import com.entrancelab.app.data_architecture.repositories.CharacterRepository
import com.entrancelab.app.data_architecture.repositories.InMemoryDataStore
import com.entrancelab.app.data_architecture.repositories.StoryRepository
import com.entrancelab.app.data_architecture.repositories.WorldRepository

private enum class MainDestination {
    HOME,
    EXPLORE,
    CHATS,
    PROFILE,
    CREATION,
    CREATE_STORY,
    CREATE_CHARACTER,
    CREATE_WORLD
}

@Composable
fun MainScreen(
    content: @Composable () -> Unit = {}
) {
    var destination by remember {
        mutableStateOf(MainDestination.HOME)
    }

    var showLeftMenu by remember { mutableStateOf(false) }
    var showNotifications by remember { mutableStateOf(false) }
    var showCreateMenu by remember { mutableStateOf(false) }
    var refreshData by remember { mutableIntStateOf(0) }

    val store = remember { InMemoryDataStore() }
    val characterRepository = remember { CharacterRepository(store) }
    val worldRepository = remember { WorldRepository(store) }
    val storyRepository = remember { StoryRepository(store) }

    val worlds = remember(refreshData) {
        worldRepository.getAll()
    }
    val characters = remember(refreshData) {
        characterRepository.getAll()
    }

    val isCreationForm = destination == MainDestination.CREATE_STORY ||
        destination == MainDestination.CREATE_CHARACTER ||
        destination == MainDestination.CREATE_WORLD

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        val screenWidth = maxWidth

        Column(modifier = Modifier.fillMaxSize()) {

            // Original top bar layout
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {
                Row(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            showLeftMenu = !showLeftMenu
                            showNotifications = false
                            showCreateMenu = false
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = AppColors.TextPrimary
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .border(1.dp, AppColors.Border, CircleShape)
                            .clickable {
                                destination = MainDestination.PROFILE
                                showLeftMenu = false
                            }
                    )
                }

                Text(
                    text = "Entrance Lab",
                    color = AppColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(Alignment.Center)
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = AppColors.TextPrimary
                        )
                    }

                    IconButton(
                        onClick = {
                            showNotifications = !showNotifications
                            showLeftMenu = false
                            showCreateMenu = false
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsNone,
                            contentDescription = "Notifications",
                            tint = AppColors.TextPrimary
                        )
                    }
                }
            }

            // Main content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (destination) {
                    MainDestination.HOME -> {
                        // Intentionally empty. Library content will live under Profile.
                    }

                    MainDestination.EXPLORE -> {
                        NavigationPlaceholder(
                            title = "Explore",
                            description = "Discover new worlds and stories."
                        )
                    }

                    MainDestination.CHATS -> {
                        NavigationPlaceholder(
                            title = "Your Chats",
                            description = "Your saved and ongoing conversations."
                        )
                    }

                    MainDestination.PROFILE -> {
                        NavigationPlaceholder(
                            title = "Profile",
                            description = "Your account, settings, and library."
                        )
                    }

                    MainDestination.CREATION -> {
                        CreationLanding(
                            onCreateStory = {
                                destination = MainDestination.CREATE_STORY
                                showCreateMenu = false
                            },
                            onCreateCharacter = {
                                destination = MainDestination.CREATE_CHARACTER
                                showCreateMenu = false
                            },
                            onCreateWorld = {
                                destination = MainDestination.CREATE_WORLD
                                showCreateMenu = false
                            }
                        )
                    }

                    MainDestination.CREATE_CHARACTER -> {
                        CharacterCreationUI(
                            onBack = { destination = MainDestination.CREATION },
                            onCreateCharacter = { draft ->
                                characterRepository.create(
                                    Character(
                                        name = draft.name,
                                        appearance = draft.appearance,
                                        personality = draft.personality,
                                        background = draft.background,
                                        dialogueStyle = draft.dialogueStyle
                                    )
                                )
                                refreshData++
                                destination = MainDestination.CREATION
                            }
                        )
                    }

                    MainDestination.CREATE_WORLD -> {
                        WorldCreationUI(
                            onBack = { destination = MainDestination.CREATION },
                            onCreateWorld = { draft ->
                                worldRepository.create(
                                    World(
                                        name = draft.name,
                                        description = draft.description,
                                        geography = draft.geography,
                                        history = draft.history,
                                        cultures = draft.cultures,
                                        rules = draft.rules
                                    )
                                )
                                refreshData++
                                destination = MainDestination.CREATION
                            }
                        )
                    }

                    MainDestination.CREATE_STORY -> {
                        StoryCreationUI(
                            worlds = worlds.map {
                                StoryWorldOption(it.id, it.name)
                            },
                            characters = characters.map {
                                StoryCharacterOption(it.id, it.name)
                            },
                            onBack = {
                                destination = MainDestination.CREATION
                            },
                            onCreateStory = { draft ->
                                val story = Story(
                                    title = draft.title,
                                    worldId = draft.world?.id,
                                    characterIds = draft.characters.map { it.id },
                                    chapters = if (draft.scenario.isBlank()) {
                                        emptyList()
                                    } else {
                                        listOf(draft.scenario)
                                    }
                                )

                                storyRepository.create(story)

                                draft.world?.id?.let { worldId ->
                                    worldRepository.getById(worldId)?.let { world ->
                                        worldRepository.update(
                                            world.copy(
                                                storyIds = world.storyIds + story.id
                                            )
                                        )
                                    }
                                }

                                draft.characters.forEach { selectedCharacter ->
                                    characterRepository
                                        .getById(selectedCharacter.id)
                                        ?.let { character ->
                                            characterRepository.update(
                                                character.copy(
                                                    storyIds = character.storyIds + story.id
                                                )
                                            )
                                        }
                                }

                                refreshData++
                                destination = MainDestination.CREATION
                            }
                        )
                    }
                }
            }
        }

        // Original bottom navigation and radial creation control
        if (!isCreationForm) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = 12.dp
                    )
                    .height(58.dp)
            ) {
                Row(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .width((screenWidth * 0.70f).coerceAtMost(300.dp))
                        .height(56.dp)
                        .background(
                            AppColors.Surface.copy(alpha = 0.65f),
                            RoundedCornerShape(50)
                        )
                        .border(
                            1.dp,
                            AppColors.Border,
                            RoundedCornerShape(50)
                        )
                        .padding(horizontal = 5.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NavigationButton(
                        title = "Home",
                        icon = Icons.Default.Home,
                        selected = destination == MainDestination.HOME,
                        onClick = {
                            destination = MainDestination.HOME
                            showCreateMenu = false
                        },
                        modifier = Modifier.weight(1f)
                    )

                    NavigationButton(
                        title = "Explore",
                        icon = Icons.Default.Explore,
                        selected = destination == MainDestination.EXPLORE,
                        onClick = {
                            destination = MainDestination.EXPLORE
                            showCreateMenu = false
                        },
                        modifier = Modifier.weight(1f)
                    )

                    NavigationButton(
                        title = "Chats",
                        icon = Icons.Default.ChatBubbleOutline,
                        selected = destination == MainDestination.CHATS,
                        onClick = {
                            destination = MainDestination.CHATS
                            showCreateMenu = false
                        },
                        modifier = Modifier.weight(1f)
                    )

                    NavigationButton(
                        title = "Profile",
                        icon = Icons.Default.PersonOutline,
                        selected = destination == MainDestination.PROFILE,
                        onClick = {
                            destination = MainDestination.PROFILE
                            showCreateMenu = false
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Radial creation menu
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .width(170.dp)
                        .height(175.dp)
                        .zIndex(3f)
                ) {
                    AnimatedVisibility(
                        visible = showCreateMenu,
                        enter = scaleIn(
                            animationSpec = spring(
                                dampingRatio = 0.55f,
                                stiffness = 400f
                            )
                        ) + fadeIn(tween(150)),
                        exit = scaleOut(tween(120)) + fadeOut(tween(120)),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = (-5).dp, y = (-116).dp)
                    ) {
                        RadialActionButton(
                            icon = Icons.Default.Edit,
                            label = "Creation",
                            enabled = true,
                            onClick = {
                                destination = MainDestination.CREATION
                                showCreateMenu = false
                            }
                        )
                    }

                    AnimatedVisibility(
                        visible = showCreateMenu,
                        enter = scaleIn(
                            animationSpec = spring(
                                dampingRatio = 0.55f,
                                stiffness = 400f
                            ),
                            initialScale = 0.3f
                        ) + fadeIn(tween(180)),
                        exit = scaleOut(tween(120)) + fadeOut(tween(120)),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = (-67).dp, y = (-91).dp)
                    ) {
                        RadialActionButton(
                            icon = Icons.Default.Lock,
                            label = "Coming Soon",
                            enabled = false,
                            onClick = {}
                        )
                    }

                    AnimatedVisibility(
                        visible = showCreateMenu,
                        enter = scaleIn(
                            animationSpec = spring(
                                dampingRatio = 0.55f,
                                stiffness = 400f
                            ),
                            initialScale = 0.3f
                        ) + fadeIn(tween(220)),
                        exit = scaleOut(tween(120)) + fadeOut(tween(120)),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = (-112).dp, y = (-43).dp)
                    ) {
                        RadialActionButton(
                            icon = Icons.Default.Lock,
                            label = "Coming Soon",
                            enabled = false,
                            onClick = {}
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(54.dp)
                            .background(AppColors.Primary, CircleShape)
                            .clickable {
                                showCreateMenu = !showCreateMenu
                                showLeftMenu = false
                                showNotifications = false
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = if (showCreateMenu) {
                                "Close creation menu"
                            } else {
                                "Open creation menu"
                            },
                            tint = Color.White,
                            modifier = Modifier.graphicsLayer {
                                rotationZ = if (showCreateMenu) 45f else 0f
                            }
                        )
                    }
                }
            }
        }

        // Dimmed background behind drawers
        AnimatedVisibility(
            visible = showLeftMenu || showNotifications,
            enter = fadeIn(tween(200)),
            exit = fadeOut(tween(200)),
            modifier = Modifier
                .fillMaxSize()
                .zIndex(4f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.55f))
                    .clickable {
                        showLeftMenu = false
                        showNotifications = false
                        showCreateMenu = false
                    }
            )
        }

        // Original left drawer
        AnimatedVisibility(
            visible = showLeftMenu,
            enter = slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(300)
            ),
            exit = slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(300)
            ),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .width(screenWidth * 0.75f)
                .zIndex(5f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        AppColors.Surface,
                        RoundedCornerShape(
                            topEnd = 20.dp,
                            bottomEnd = 20.dp
                        )
                    )
                    .padding(20.dp)
            ) {
                Text(
                    text = "MENU",
                    color = AppColors.Primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your Space",
                    color = AppColors.TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(AppColors.Border)
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "More features coming soon.",
                    color = AppColors.TextSecondary,
                    fontSize = 14.sp
                )
            }
        }

        // Original notification drawer
        AnimatedVisibility(
            visible = showNotifications,
            enter = slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(300)
            ),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(300)
            ),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .width(screenWidth * 0.50f)
                .zIndex(5f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        AppColors.Surface,
                        RoundedCornerShape(
                            topStart = 20.dp,
                            bottomStart = 20.dp
                        )
                    )
                    .padding(20.dp)
            ) {
                Text(
                    text = "NOTIFICATIONS",
                    color = AppColors.Primary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Notifications",
                    color = AppColors.TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(AppColors.Border)
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "You're all caught up.",
                    color = AppColors.TextSecondary,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun CreationLanding(
    onCreateStory: () -> Unit,
    onCreateCharacter: () -> Unit,
    onCreateWorld: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(35.dp))

        CreationOption(
            title = "Story Creation",
            description = "Create a story using worlds and characters.",
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp),
            onClick = onCreateStory
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            CreationOption(
                title = "Character",
                description = "Design your own characters.",
                modifier = Modifier
                    .weight(1f)
                    .height(135.dp),
                onClick = onCreateCharacter
            )

            CreationOption(
                title = "World",
                description = "Build your own universe.",
                modifier = Modifier
                    .weight(1f)
                    .height(135.dp),
                onClick = onCreateWorld
            )
        }
    }
}

@Composable
private fun CreationOption(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .background(AppColors.Surface, RoundedCornerShape(20.dp))
            .border(1.dp, AppColors.Border, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            color = AppColors.TextPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            color = AppColors.TextSecondary,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )
    }
}

@Composable
private fun NavigationButton(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconTint by animateColorAsState(
        targetValue = if (selected) {
            AppColors.Primary
        } else {
            AppColors.TextSecondary
        },
        animationSpec = tween(200),
        label = "NavigationColor"
    )

    Column(
        modifier = modifier
            .fillMaxHeight()
            .clip(CircleShape)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = iconTint,
            modifier = Modifier.size(21.dp)
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = title,
            color = iconTint,
            fontSize = 10.sp,
            fontWeight = if (selected) {
                FontWeight.SemiBold
            } else {
                FontWeight.Normal
            }
        )
    }
}

@Composable
private fun RadialActionButton(
    icon: ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val contentColor = if (enabled) {
        AppColors.TextPrimary
    } else {
        AppColors.TextSecondary
    }

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(AppColors.Surface)
            .border(1.dp, AppColors.Border, RoundedCornerShape(50))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(17.dp)
        )

        Text(
            text = label,
            color = contentColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1
        )
    }
}

@Composable
private fun NavigationPlaceholder(
    title: String,
    description: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = title,
                color = AppColors.TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                color = AppColors.TextSecondary,
                fontSize = 14.sp
            )
        }
    }
}
