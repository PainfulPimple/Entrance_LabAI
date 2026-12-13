package com.entrancelab.app.application.userinterface

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.entrancelab.app.application.theme.AppColors
import com.entrancelab.app.data_architecture.models.Character

data class CharacterDraft(
    val name: String,
    val title: String = "",
    val age: String = "",
    val gender: String = "",
    val species: String = "",
    val appearance: String = "",
    val personality: String = "",
    val background: String = "",
    val dialogueStyle: String = "",
    val role: String = "",
    val occupation: String = "",
    val abilities: List<String> = emptyList(),
    val skills: List<String> = emptyList(),
    val tags: List<String> = emptyList(),
    val relationshipIds: List<String> = emptyList(),
    val relationshipType: String = "",
    val relationshipDescription: String = ""
)

private enum class CharacterCategory(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
) {
    IDENTITY("Identity", "Basic information", Icons.Default.Person),
    APPEARANCE("Appearance", "Physical description", Icons.Default.Edit),
    PERSONALITY("Personality", "Traits and behaviour", Icons.Default.Favorite),
    BACKGROUND("Background", "History and origins", Icons.Default.History),
    NARRATIVE("Narrative", "Role and capabilities", Icons.Default.Work),
    CONNECTIONS("Connections", "Relationships with others", Icons.Default.Link)
}

@Composable
fun CharacterCreationUI(
    onBack: () -> Unit,
    onCreateCharacter: (CharacterDraft) -> Unit,
    existingCharacters: List<Character> = emptyList()
) {
    var name by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }

    var appearance by remember { mutableStateOf("") }
    var personality by remember { mutableStateOf("") }
    var background by remember { mutableStateOf("") }
    var dialogueStyle by remember { mutableStateOf("") }

    var role by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }
    var abilities by remember { mutableStateOf("") }
    var skills by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf("") }

    var selectedRelationships by remember {
        mutableStateOf(setOf<String>())
    }
    var relationshipType by remember { mutableStateOf("Friend") }
    var relationshipDescription by remember { mutableStateOf("") }

    var activeCategory by remember {
        mutableStateOf<CharacterCategory?>(null)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.Background)
                .padding(horizontal = 18.dp)
        ) {

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = AppColors.TextPrimary
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(
                        text = "Character Studio",
                        color = AppColors.TextPrimary,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Create a new persona",
                        color = AppColors.TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(5.dp))

            // Portrait
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
                    .background(
                        AppColors.Surface,
                        RoundedCornerShape(18.dp)
                    )
                    .border(
                        1.dp,
                        AppColors.Border,
                        RoundedCornerShape(18.dp)
                    )
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(84.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(AppColors.SurfaceElevated)
                            .border(
                                1.dp,
                                AppColors.Primary.copy(alpha = 0.7f),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Character portrait",
                            tint = AppColors.TextSecondary,
                            modifier = Modifier.size(38.dp)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(29.dp)
                            .clip(CircleShape)
                            .background(AppColors.Primary)
                            .border(2.dp, AppColors.Surface, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Generate portrait",
                            tint = Color.White,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Character Portrait",
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "AI portrait generation will be available here.",
                        color = AppColors.TextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 15.sp
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "IMAGE GENERATION • COMING LATER",
                        color = AppColors.Primary,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Character name
            Column {
                Text(
                    text = "Character Name",
                    color = AppColors.TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(5.dp))

                CompactCharacterField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Enter character name",
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Categories heading
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Character Details",
                        color = AppColors.TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Select a category to configure its details.",
                        color = AppColors.TextSecondary,
                        fontSize = 10.sp
                    )
                }

                Text(
                    text = "6 CATEGORIES",
                    color = AppColors.Primary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(9.dp))

            // Two-column category layout
            val categories = CharacterCategory.values()

            for (index in categories.indices step 2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    val firstCategory = categories[index]

                    CharacterCategoryButton(
                        category = firstCategory,
                        selected = activeCategory == firstCategory,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            activeCategory =
                                if (activeCategory == firstCategory) null
                                else firstCategory
                        }
                    )

                    if (index + 1 < categories.size) {
                        val secondCategory = categories[index + 1]

                        CharacterCategoryButton(
                            category = secondCategory,
                            selected = activeCategory == secondCategory,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                activeCategory =
                                    if (activeCategory == secondCategory) null
                                    else secondCategory
                            }
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.weight(1f))

            // Create character button
            Button(
                onClick = {
                    onCreateCharacter(
                        CharacterDraft(
                            name = name.trim(),
                            title = title.trim(),
                            age = age.trim(),
                            gender = gender.trim(),
                            species = species.trim(),
                            appearance = appearance.trim(),
                            personality = personality.trim(),
                            background = background.trim(),
                            dialogueStyle = dialogueStyle.trim(),
                            role = role.trim(),
                            occupation = occupation.trim(),
                            abilities = abilities.toEntries(),
                            skills = skills.toEntries(),
                            tags = tags.toEntries(),
                            relationshipIds = selectedRelationships.toList(),
                            relationshipType = relationshipType,
                            relationshipDescription = relationshipDescription.trim()
                        )
                    )
                },
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(49.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary,
                    disabledContainerColor = AppColors.SurfaceElevated
                )
            ) {
                Text(
                    text = "Create Character",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Darkened overlay and animated category panel
        Box(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(10f),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = activeCategory != null,
                enter = fadeIn(tween(150)),
                exit = fadeOut(tween(120))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.58f))
                        .clickable { activeCategory = null }
                )
            }

            AnimatedVisibility(
                visible = activeCategory != null,
                enter = scaleIn(
                    animationSpec = spring(
                        dampingRatio = 0.72f,
                        stiffness = 420f
                    ),
                    initialScale = 0.82f
                ) + fadeIn(tween(170)),
                exit = scaleOut(
                    animationSpec = tween(120),
                    targetScale = 0.92f
                ) + fadeOut(tween(120))
            ) {
                val category = activeCategory

                if (category != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.90f)
                            .heightIn(max = 520.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(
                                AppColors.SurfaceElevated.copy(alpha = 0.97f)
                            )
                            .border(
                                1.dp,
                                AppColors.Primary.copy(alpha = 0.35f),
                                RoundedCornerShape(22.dp)
                            )
                            .padding(17.dp)
                    ) {
                        // Panel heading
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = category.title,
                                    color = AppColors.TextPrimary,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = category.subtitle,
                                    color = AppColors.TextSecondary,
                                    fontSize = 11.sp
                                )
                            }

                            IconButton(
                                onClick = { activeCategory = null }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close category",
                                    tint = AppColors.TextSecondary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Category content
                        Column(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            when (category) {
                                CharacterCategory.IDENTITY -> {
                                    CompactCharacterField(
                                        value = title,
                                        onValueChange = { title = it },
                                        placeholder = "Title or honorific",
                                        label = "Title"
                                    )

                                    CompactCharacterField(
                                        value = age,
                                        onValueChange = { age = it },
                                        placeholder = "Age or apparent age",
                                        label = "Age"
                                    )

                                    CompactCharacterField(
                                        value = gender,
                                        onValueChange = { gender = it },
                                        placeholder = "Gender",
                                        label = "Gender"
                                    )

                                    CompactCharacterField(
                                        value = species,
                                        onValueChange = { species = it },
                                        placeholder = "Human, elf, android...",
                                        label = "Species"
                                    )
                                }

                                CharacterCategory.APPEARANCE -> {
                                    CompactCharacterField(
                                        value = appearance,
                                        onValueChange = { appearance = it },
                                        placeholder = "Describe face, hair, clothing, build, distinguishing features...",
                                        label = "Physical appearance",
                                        minLines = 4
                                    )
                                }

                                CharacterCategory.PERSONALITY -> {
                                    CompactCharacterField(
                                        value = personality,
                                        onValueChange = { personality = it },
                                        placeholder = "Describe traits, temperament, motivations and flaws...",
                                        label = "Personality",
                                        minLines = 4
                                    )

                                    CompactCharacterField(
                                        value = dialogueStyle,
                                        onValueChange = { dialogueStyle = it },
                                        placeholder = "How does this character speak?",
                                        label = "Dialogue style",
                                        minLines = 2
                                    )
                                }

                                CharacterCategory.BACKGROUND -> {
                                    CompactCharacterField(
                                        value = background,
                                        onValueChange = { background = it },
                                        placeholder = "Describe their history, upbringing, important events and origins...",
                                        label = "History and background",
                                        minLines = 5
                                    )
                                }

                                CharacterCategory.NARRATIVE -> {
                                    CompactCharacterField(
                                        value = role,
                                        onValueChange = { role = it },
                                        placeholder = "Protagonist, antagonist, mentor...",
                                        label = "Story role"
                                    )

                                    CompactCharacterField(
                                        value = occupation,
                                        onValueChange = { occupation = it },
                                        placeholder = "Occupation or profession",
                                        label = "Occupation"
                                    )

                                    CompactCharacterField(
                                        value = abilities,
                                        onValueChange = { abilities = it },
                                        placeholder = "Separate entries with commas",
                                        label = "Abilities"
                                    )

                                    CompactCharacterField(
                                        value = skills,
                                        onValueChange = { skills = it },
                                        placeholder = "Separate entries with commas",
                                        label = "Skills"
                                    )

                                    CompactCharacterField(
                                        value = tags,
                                        onValueChange = { tags = it },
                                        placeholder = "e.g. mysterious, royal, healer",
                                        label = "Tags"
                                    )
                                }

                                CharacterCategory.CONNECTIONS -> {
                                    Text(
                                        text = "Connect this character to existing characters. This is optional.",
                                        color = AppColors.TextSecondary,
                                        fontSize = 12.sp
                                    )

                                    if (existingCharacters.isEmpty()) {
                                        Text(
                                            text = "No other characters exist yet. Create another character to establish a connection.",
                                            color = AppColors.TextSecondary,
                                            fontSize = 12.sp,
                                            lineHeight = 18.sp
                                        )
                                    } else {
                                        Text(
                                            text = "Select characters",
                                            color = AppColors.TextPrimary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )

                                        existingCharacters.forEach { character ->
                                            val selected =
                                                character.id in selectedRelationships

                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(
                                                        if (selected) {
                                                            AppColors.Primary.copy(alpha = 0.18f)
                                                        } else {
                                                            AppColors.Surface
                                                        }
                                                    )
                                                    .border(
                                                        1.dp,
                                                        if (selected) AppColors.Primary
                                                        else AppColors.Border,
                                                        RoundedCornerShape(10.dp)
                                                    )
                                                    .clickable {
                                                        selectedRelationships =
                                                            if (selected) {
                                                                selectedRelationships - character.id
                                                            } else {
                                                                selectedRelationships + character.id
                                                            }
                                                    }
                                                    .padding(11.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Person,
                                                    contentDescription = null,
                                                    tint = if (selected) AppColors.Primary
                                                    else AppColors.TextSecondary,
                                                    modifier = Modifier.size(18.dp)
                                                )

                                                Spacer(modifier = Modifier.width(9.dp))

                                                Text(
                                                    text = character.name,
                                                    color = AppColors.TextPrimary,
                                                    fontSize = 12.sp,
                                                    modifier = Modifier.weight(1f)
                                                )

                                                Checkbox(
                                                    checked = selected,
                                                    onCheckedChange = { checked ->
                                                        selectedRelationships =
                                                            if (checked) {
                                                                selectedRelationships + character.id
                                                            } else {
                                                                selectedRelationships - character.id
                                                            }
                                                    },
                                                    colors = CheckboxDefaults.colors(
                                                        checkedColor = AppColors.Primary
                                                    )
                                                )
                                            }
                                        }
                                    }

                                    Text(
                                        text = "Relationship type",
                                        color = AppColors.TextPrimary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )

                                    RelationshipTypeSelector(
                                        selected = relationshipType,
                                        onSelected = {
                                            relationshipType = it
                                        }
                                    )

                                    CompactCharacterField(
                                        value = relationshipDescription,
                                        onValueChange = {
                                            relationshipDescription = it
                                        },
                                        placeholder = "Describe how these characters know or relate to each other...",
                                        label = "Relationship description",
                                        minLines = 3
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedButton(
                            onClick = { activeCategory = null },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(43.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                AppColors.Border
                            )
                        ) {
                            Text(
                                text = "Done",
                                color = AppColors.TextPrimary,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterCategoryButton(
    category: CharacterCategory,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .height(53.dp)
            .clip(RoundedCornerShape(13.dp))
            .background(
                if (selected) AppColors.Primary.copy(alpha = 0.17f)
                else AppColors.Surface
            )
            .border(
                1.dp,
                if (selected) AppColors.Primary
                else AppColors.Border,
                RoundedCornerShape(13.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = null,
            tint = if (selected) AppColors.Primary
            else AppColors.TextSecondary,
            modifier = Modifier.size(19.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = category.title,
                color = AppColors.TextPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = category.subtitle,
                color = AppColors.TextSecondary,
                fontSize = 8.sp,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun CompactCharacterField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    label: String? = null,
    singleLine: Boolean = false,
    minLines: Int = 1
) {
    Column {
        if (label != null) {
            Text(
                text = label,
                color = AppColors.TextPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(4.dp))
        }

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = placeholder,
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp
                )
            },
            singleLine = singleLine,
            minLines = minLines,
            maxLines = if (singleLine) 1 else 6,
            shape = RoundedCornerShape(11.dp),
            textStyle = LocalTextStyle.current.copy(
                color = AppColors.TextPrimary,
                fontSize = 13.sp
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AppColors.Primary,
                unfocusedBorderColor = AppColors.Border,
                focusedTextColor = AppColors.TextPrimary,
                unfocusedTextColor = AppColors.TextPrimary,
                cursorColor = AppColors.Primary,
                focusedContainerColor = AppColors.Surface.copy(alpha = 0.55f),
                unfocusedContainerColor = AppColors.Surface.copy(alpha = 0.55f)
            )
        )
    }
}

@Composable
private fun RelationshipTypeSelector(
    selected: String,
    onSelected: (String) -> Unit
) {
    val options = listOf(
        "Friend",
        "Family",
        "Romantic",
        "Rival",
        "Enemy",
        "Mentor",
        "Ally",
        "Other"
    )

    var expanded by remember { mutableStateOf(false) }

    Box {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(11.dp))
                .background(AppColors.Surface)
                .border(
                    1.dp,
                    AppColors.Border,
                    RoundedCornerShape(11.dp)
                )
                .clickable { expanded = true }
                .padding(13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selected,
                color = AppColors.TextPrimary,
                fontSize = 13.sp,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "⌄",
                color = AppColors.TextSecondary,
                fontSize = 17.sp
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(AppColors.SurfaceElevated)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            color = AppColors.TextPrimary,
                            fontSize = 13.sp
                        )
                    },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

private fun String.toEntries(): List<String> {
    return split(",")
        .map { it.trim() }
        .filter { it.isNotEmpty() }
}
