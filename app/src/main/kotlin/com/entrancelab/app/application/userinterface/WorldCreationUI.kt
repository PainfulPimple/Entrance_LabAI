package com.entrancelab.app.application.userinterface

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrancelab.app.application.theme.AppColors

data class WorldLocationDraft(
    val name: String,
    val type: String,
    val description: String
)

data class WorldRegionDraft(
    val name: String,
    val description: String,
    val environment: String,
    val climate: String,
    val culture: String,
    val locations: List<WorldLocationDraft>
)

data class WorldDraft(
    val name: String,
    val description: String,
    val genre: List<String>,
    val setting: String,
    val geography: String,
    val history: String,
    val lore: String,
    val cultures: List<String>,
    val factions: List<String>,
    val rules: String,
    val magicSystem: String,
    val technologyLevel: String,
    val tags: List<String>,
    val regions: List<WorldRegionDraft>
)

private enum class WorldCategory(
    val title: String,
    val subtitle: String
) {
    IDENTITY("Identity", "World name and genre"),
    SETTING("Setting", "Environment and geography"),
    HISTORY("History", "Origins and major events"),
    LORE("Lore", "Cultures and factions"),
    RULES("Rules", "Magic and technology"),
    REGIONS("Regions", "Areas and locations")
}

@Composable
fun WorldCreationUI(
    onBack: () -> Unit,
    onCreateWorld: (WorldDraft) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var genreText by remember { mutableStateOf("") }
    var setting by remember { mutableStateOf("") }
    var geography by remember { mutableStateOf("") }
    var history by remember { mutableStateOf("") }
    var lore by remember { mutableStateOf("") }

    var culturesText by remember { mutableStateOf("") }
    var factionsText by remember { mutableStateOf("") }

    var rules by remember { mutableStateOf("") }
    var magicSystem by remember { mutableStateOf("") }
    var technologyLevel by remember { mutableStateOf("") }
    var tagsText by remember { mutableStateOf("") }

    var activeCategory by remember {
        mutableStateOf<WorldCategory?>(null)
    }

    val regions = remember {
        mutableStateListOf<WorldRegionDraft>()
    }

    val genreOptions = listOf(
        "Fantasy",
        "Sci-Fi",
        "Modern",
        "Historical",
        "Post-Apocalyptic",
        "Horror",
        "Cyberpunk",
        "Steampunk",
        "Supernatural"
    )

    val selectedGenres = remember {
        mutableStateListOf<String>()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = AppColors.TextPrimary
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Create World",
                        color = AppColors.TextPrimary,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Build a setting for your stories",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp)
                    .padding(bottom = 24.dp)
            ) {
                // World identity
                Text(
                    "WORLD IDENTITY",
                    color = AppColors.TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                WorldField(
                    title = "World Name",
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Give your world a name",
                    singleLine = true
                )

                WorldField(
                    title = "World Description",
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Describe the world and what makes it unique",
                    minLines = 3
                )

                Text(
                    "GENRE",
                    color = AppColors.TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (index in genreOptions.indices step 2) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            GenreChip(
                                text = genreOptions[index],
                                selected = selectedGenres.contains(genreOptions[index]),
                                modifier = Modifier.weight(1f)
                            ) {
                                if (selectedGenres.contains(genreOptions[index])) {
                                    selectedGenres.remove(genreOptions[index])
                                } else {
                                    selectedGenres.add(genreOptions[index])
                                }
                            }

                            if (index + 1 < genreOptions.size) {
                                GenreChip(
                                    text = genreOptions[index + 1],
                                    selected = selectedGenres.contains(genreOptions[index + 1]),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    if (selectedGenres.contains(genreOptions[index + 1])) {
                                        selectedGenres.remove(genreOptions[index + 1])
                                    } else {
                                        selectedGenres.add(genreOptions[index + 1])
                                    }
                                }
                            } else {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Categories
                Text(
                    "WORLD BUILDING",
                    color = AppColors.TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                val categories = WorldCategory.values()

                for (index in categories.indices step 2) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        val first = categories[index]

                        WorldCategoryButton(
                            category = first,
                            selected = activeCategory == first,
                            modifier = Modifier.weight(1f)
                        ) {
                            activeCategory =
                                if (activeCategory == first) null else first
                        }

                        if (index + 1 < categories.size) {
                            val second = categories[index + 1]

                            WorldCategoryButton(
                                category = second,
                                selected = activeCategory == second,
                                modifier = Modifier.weight(1f)
                            ) {
                                activeCategory =
                                    if (activeCategory == second) null else second
                            }
                        } else {
                            Spacer(Modifier.weight(1f))
                        }
                    }

                    Spacer(Modifier.height(9.dp))
                }

                // Region summary
                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            AppColors.Surface,
                            RoundedCornerShape(14.dp)
                        )
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "World Regions",
                            color = AppColors.TextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "${regions.size} regions created",
                            color = AppColors.TextSecondary,
                            fontSize = 12.sp
                        )
                    }

                    TextButton(
                        onClick = {
                            activeCategory = WorldCategory.REGIONS
                        }
                    ) {
                        Text("Manage", color = AppColors.Primary)
                    }
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        onCreateWorld(
                            WorldDraft(
                                name = name.trim(),
                                description = description.trim(),
                                genre = selectedGenres.toList(),
                                setting = setting.trim(),
                                geography = geography.trim(),
                                history = history.trim(),
                                lore = lore.trim(),
                                cultures = culturesText.toEntries(),
                                factions = factionsText.toEntries(),
                                rules = rules.trim(),
                                magicSystem = magicSystem.trim(),
                                technologyLevel = technologyLevel.trim(),
                                tags = tagsText.toEntries(),
                                regions = regions.toList()
                            )
                        )
                    },
                    enabled = name.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.Primary
                    )
                ) {
                    Text(
                        "Create World",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Category detail overlay
        AnimatedVisibility(
            visible = activeCategory != null,
            enter = fadeIn() + scaleIn(initialScale = 0.94f),
            exit = fadeOut() + scaleOut(targetScale = 0.94f),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.55f))
                    .clickable { activeCategory = null },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .heightIn(max = 590.dp)
                        .background(
                            AppColors.SurfaceElevated.copy(alpha = 0.98f),
                            RoundedCornerShape(22.dp)
                        )
                        .border(
                            1.dp,
                            AppColors.Border,
                            RoundedCornerShape(22.dp)
                        )
                        .clickable(enabled = false) {}
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                activeCategory?.title ?: "",
                                color = AppColors.TextPrimary,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                activeCategory?.subtitle ?: "",
                                color = AppColors.TextSecondary,
                                fontSize = 12.sp
                            )
                        }

                        IconButton(
                            onClick = { activeCategory = null }
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Close",
                                tint = AppColors.TextPrimary
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = AppColors.Border
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState())
                    ) {
                        when (activeCategory) {
                            WorldCategory.IDENTITY -> {
                                Text(
                                    "Your world identity is already shown on the main screen.",
                                    color = AppColors.TextSecondary,
                                    fontSize = 13.sp
                                )
                            }

                            WorldCategory.SETTING -> {
                                WorldField(
                                    "General Setting",
                                    setting,
                                    { setting = it },
                                    "Describe the era, atmosphere, and overall setting"
                                )

                                WorldField(
                                    "Geography",
                                    geography,
                                    { geography = it },
                                    "Continents, oceans, terrain, climate, and landscapes"
                                )
                            }

                            WorldCategory.HISTORY -> {
                                WorldField(
                                    "World History",
                                    history,
                                    { history = it },
                                    "Origins, major events, wars, discoveries, and historical periods"
                                )
                            }

                            WorldCategory.LORE -> {
                                WorldField(
                                    "Lore",
                                    lore,
                                    { lore = it },
                                    "Legends, beliefs, mysteries, and important world knowledge"
                                )

                                WorldField(
                                    "Cultures",
                                    culturesText,
                                    { culturesText = it },
                                    "Separate entries with commas"
                                )

                                WorldField(
                                    "Factions",
                                    factionsText,
                                    { factionsText = it },
                                    "Kingdoms, guilds, organizations, and other groups"
                                )
                            }

                            WorldCategory.RULES -> {
                                WorldField(
                                    "General Rules",
                                    rules,
                                    { rules = it },
                                    "Laws of nature, social rules, and limitations"
                                )

                                WorldField(
                                    "Magic System",
                                    magicSystem,
                                    { magicSystem = it },
                                    "How magic works, its costs, and its limitations"
                                )

                                WorldField(
                                    "Technology Level",
                                    technologyLevel,
                                    { technologyLevel = it },
                                    "Primitive, medieval, industrial, futuristic, etc."
                                )

                                WorldField(
                                    "Tags",
                                    tagsText,
                                    { tagsText = it },
                                    "Separate tags with commas"
                                )
                            }

                            WorldCategory.REGIONS -> {
                                Text(
                                    "Divide your world into regions. Each region can contain its own locations.",
                                    color = AppColors.TextSecondary,
                                    fontSize = 13.sp
                                )

                                Spacer(Modifier.height(14.dp))

                                regions.forEachIndexed { index, region ->
                                    RegionEditor(
                                        region = region,
                                        onUpdate = { regions[index] = it },
                                        onRemove = { regions.removeAt(index) }
                                    )

                                    Spacer(Modifier.height(12.dp))
                                }

                                OutlinedButton(
                                    onClick = {
                                        regions.add(
                                            WorldRegionDraft(
                                                name = "",
                                                description = "",
                                                environment = "",
                                                climate = "",
                                                culture = "",
                                                locations = emptyList()
                                            )
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = null)
                                    Spacer(Modifier.width(7.dp))
                                    Text("Add Region")
                                }
                            }

                            null -> Unit
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = { activeCategory = null },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AppColors.Primary
                        )
                    ) {
                        Text("Done", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
private fun WorldCategoryButton(
    category: WorldCategory,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .background(
                if (selected) AppColors.Primary.copy(alpha = 0.18f)
                else AppColors.Surface,
                RoundedCornerShape(13.dp)
            )
            .border(
                1.dp,
                if (selected) AppColors.Primary else AppColors.Border,
                RoundedCornerShape(13.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 13.dp)
    ) {
        Text(
            category.title,
            color = if (selected) AppColors.Primary else AppColors.TextPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
        Spacer(Modifier.height(3.dp))
        Text(
            category.subtitle,
            color = AppColors.TextSecondary,
            fontSize = 10.sp
        )
    }
}

@Composable
private fun GenreChip(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        color = if (selected) AppColors.Primary.copy(alpha = 0.2f)
        else AppColors.Surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (selected) AppColors.Primary else AppColors.Border
        )
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            color = if (selected) AppColors.Primary else AppColors.TextSecondary,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun RegionEditor(
    region: WorldRegionDraft,
    onUpdate: (WorldRegionDraft) -> Unit,
    onRemove: () -> Unit
) {
    var expanded by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.Surface, RoundedCornerShape(14.dp))
            .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { expanded = !expanded }
            ) {
                Text(
                    region.name.ifBlank { "Untitled Region" },
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "${region.locations.size} locations",
                    color = AppColors.TextSecondary,
                    fontSize = 11.sp
                )
            }

            TextButton(onClick = onRemove) {
                Text("Remove", color = MaterialTheme.colorScheme.error)
            }
        }

        if (expanded) {
            Spacer(Modifier.height(8.dp))

            WorldField(
                "Region Name",
                region.name,
                { onUpdate(region.copy(name = it)) },
                "e.g. Northern Kingdom"
            )

            WorldField(
                "Description",
                region.description,
                { onUpdate(region.copy(description = it)) },
                "Describe this region"
            )

            WorldField(
                "Environment",
                region.environment,
                { onUpdate(region.copy(environment = it)) },
                "Forests, mountains, cities, wastelands..."
            )

            WorldField(
                "Climate",
                region.climate,
                { onUpdate(region.copy(climate = it)) },
                "Temperate, tropical, frozen, arid..."
            )

            WorldField(
                "Culture",
                region.culture,
                { onUpdate(region.copy(culture = it)) },
                "Traditions, customs, and local society"
            )

            Text(
                "LOCATIONS",
                color = AppColors.TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            region.locations.forEachIndexed { index, location ->
                LocationEditor(
                    location = location,
                    onUpdate = {
                        val updated = region.locations.toMutableList()
                        updated[index] = it
                        onUpdate(region.copy(locations = updated))
                    },
                    onRemove = {
                        val updated = region.locations.toMutableList()
                        updated.removeAt(index)
                        onUpdate(region.copy(locations = updated))
                    }
                )

                Spacer(Modifier.height(8.dp))
            }

            OutlinedButton(
                onClick = {
                    onUpdate(
                        region.copy(
                            locations = region.locations + WorldLocationDraft(
                                name = "",
                                type = "Settlement",
                                description = ""
                            )
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Add Location")
            }
        }
    }
}

@Composable
private fun LocationEditor(
    location: WorldLocationDraft,
    onUpdate: (WorldLocationDraft) -> Unit,
    onRemove: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                AppColors.Background,
                RoundedCornerShape(10.dp)
            )
            .padding(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                location.name.ifBlank { "New Location" },
                modifier = Modifier.weight(1f),
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp
            )

            IconButton(onClick = onRemove) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = "Remove location",
                    tint = AppColors.TextSecondary
                )
            }
        }

        WorldField(
            "Location Name",
            location.name,
            { onUpdate(location.copy(name = it)) },
            "e.g. Frosthaven"
        )

        var menuExpanded by remember { mutableStateOf(false) }
        val types = listOf(
            "Settlement",
            "City",
            "Village",
            "Landmark",
            "Dungeon",
            "Facility",
            "Natural Area",
            "Other"
        )

        Box {
            OutlinedButton(
                onClick = { menuExpanded = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Type: ${location.type}")
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false }
            ) {
                types.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type) },
                        onClick = {
                            onUpdate(location.copy(type = type))
                            menuExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        WorldField(
            "Description",
            location.description,
            { onUpdate(location.copy(description = it)) },
            "Describe this location"
        )
    }
}

@Composable
private fun WorldField(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = false,
    minLines: Int = 2
) {
    Column(modifier = Modifier.padding(bottom = 13.dp)) {
        Text(
            title,
            color = AppColors.TextPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    placeholder,
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp
                )
            },
            singleLine = singleLine,
            minLines = if (singleLine) 1 else minLines,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AppColors.Primary,
                unfocusedBorderColor = AppColors.Border,
                focusedTextColor = AppColors.TextPrimary,
                unfocusedTextColor = AppColors.TextPrimary,
                cursorColor = AppColors.Primary
            )
        )
    }
}

private fun String.toEntries(): List<String> {
    return split(",")
        .map { it.trim() }
        .filter { it.isNotBlank() }
}
