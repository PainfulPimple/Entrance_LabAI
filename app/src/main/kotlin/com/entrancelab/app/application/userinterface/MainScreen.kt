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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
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

private enum class NavigationTab {
    HOME,
    EXPLORE,
    CHATS,
    PROFILE,
    CREATION
}

@Composable
fun MainScreen(
    content: @Composable () -> Unit = {}
) {

    var selectedTab by remember {
        mutableStateOf(NavigationTab.HOME)
    }

    var showLeftMenu by remember {
        mutableStateOf(false)
    }

    var showNotifications by remember {
        mutableStateOf(false)
    }

    var showCreateMenu by remember {
        mutableStateOf(false)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        val screenWidth = maxWidth

        // MAIN SCREEN

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // TOP BAR

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {

                // LEFT CONTROLS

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
                            .border(
                                1.dp,
                                AppColors.Border,
                                CircleShape
                            )
                            .clickable { }
                    )
                }

                // CENTER TITLE

                Text(
                    text = "Entrance Lab",
                    color = AppColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(Alignment.Center)
                )

                // RIGHT CONTROLS

                Row(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = { }
                    ) {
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

            // CONTENT AREA

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {

                when (selectedTab) {

                    NavigationTab.HOME -> {
                        content()
                    }

                    NavigationTab.EXPLORE -> {
                        NavigationPlaceholder(
                            title = "Explore",
                            description = "Discover new worlds and stories."
                        )
                    }

                    NavigationTab.CHATS -> {
                        NavigationPlaceholder(
                            title = "Your Chats",
                            description = "Your saved and ongoing conversations."
                        )
                    }

                    NavigationTab.PROFILE -> {
                        NavigationPlaceholder(
                            title = "Profile",
                            description = "Your account and preferences."
                        )
                    }

                    NavigationTab.CREATION -> {
                        CreationCardUI()
                    }
                }
            }
        }

        // BOTTOM NAVIGATION CONTAINER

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

            // FOUR-BUTTON CENTERED CAPSULE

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
                    .padding(
                        horizontal = 5.dp,
                        vertical = 4.dp
                    ),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                NavigationButton(
                    title = "Home",
                    icon = Icons.Default.Home,
                    selected = selectedTab == NavigationTab.HOME,
                    onClick = {
                        selectedTab = NavigationTab.HOME
                        showCreateMenu = false
                    },
                    modifier = Modifier.weight(1f)
                )

                NavigationButton(
                    title = "Explore",
                    icon = Icons.Default.Explore,
                    selected = selectedTab == NavigationTab.EXPLORE,
                    onClick = {
                        selectedTab = NavigationTab.EXPLORE
                        showCreateMenu = false
                    },
                    modifier = Modifier.weight(1f)
                )

                NavigationButton(
                    title = "Chats",
                    icon = Icons.Default.ChatBubbleOutline,
                    selected = selectedTab == NavigationTab.CHATS,
                    onClick = {
                        selectedTab = NavigationTab.CHATS
                        showCreateMenu = false
                    },
                    modifier = Modifier.weight(1f)
                )

                NavigationButton(
                    title = "Profile",
                    icon = Icons.Default.PersonOutline,
                    selected = selectedTab == NavigationTab.PROFILE,
                    onClick = {
                        selectedTab = NavigationTab.PROFILE
                        showCreateMenu = false
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            // RADIAL CREATION MENU

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .width(170.dp)
                    .height(175.dp)
                    .zIndex(3f)
            ) {

                // CREATION BUTTON - TOP

                AnimatedVisibility(
                    visible = showCreateMenu,
                    enter = scaleIn(
                        animationSpec = spring(
                            dampingRatio = 0.55f,
                            stiffness = 400f
                        )
                    ) + fadeIn(tween(150)),
                    exit = scaleOut(
                        animationSpec = tween(120)
                    ) + fadeOut(tween(120)),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-5).dp, y = (-116).dp)
                ) {

                    RadialActionButton(
                        icon = Icons.Default.Edit,
                        label = "Creation",
                        enabled = true,
                        onClick = {
                            selectedTab = NavigationTab.CREATION
                            showCreateMenu = false
                        }
                    )
                }

                // SECOND BUTTON - UPPER LEFT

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

                // THIRD BUTTON - LEFT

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

                // MAIN PLUS BUTTON

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(54.dp)
                        .background(
                            AppColors.Primary,
                            CircleShape
                        )
                        .clickable {
                            showCreateMenu = !showCreateMenu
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

        // BACKGROUND OVERLAY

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
                    .background(
                        Color.Black.copy(alpha = 0.55f)
                    )
                    .clickable {
                        showLeftMenu = false
                        showNotifications = false
                        showCreateMenu = false
                    }
            )
        }

        // LEFT DRAWER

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

        // NOTIFICATION DRAWER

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

// NAVIGATION BUTTON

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
            .clickable {
                onClick()
            },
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

// RADIAL ACTION BUTTON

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
            .border(
                1.dp,
                AppColors.Border,
                RoundedCornerShape(50)
            )
            .clickable(
                enabled = enabled,
                onClick = onClick
            )
            .padding(
                horizontal = 14.dp,
                vertical = 10.dp
            ),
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

// NAVIGATION PLACEHOLDER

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

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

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
