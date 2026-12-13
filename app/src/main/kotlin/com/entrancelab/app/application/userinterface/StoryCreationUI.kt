package com.entrancelab.app.application.userinterface

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrancelab.app.application.theme.AppColors

data class StoryWorldOption(
    val id: String,
    val name: String
)

data class StoryCharacterOption(
    val id: String,
    val name: String
)

data class StoryDraft(
    val title: String,
    val world: StoryWorldOption?,
    val characters: List<StoryCharacterOption>,
    val scenario: String
)

@Composable
fun StoryCreationUI(
    worlds: List<StoryWorldOption>,
    characters: List<StoryCharacterOption>,
    onBack: () -> Unit,
    onCreateStory: (StoryDraft) -> Unit
) {

    var title by remember { mutableStateOf("") }
    var scenario by remember { mutableStateOf("") }

    var selectedWorld by remember {
        mutableStateOf<StoryWorldOption?>(null)
    }

    val selectedCharacters = remember {
        mutableStateListOf<StoryCharacterOption>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.TextPrimary
                )
            }

            Text(
                text = "New Story",
                color = AppColors.TextPrimary,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {

            SectionTitle("Story Title")

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Give your story a name")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = creationFieldColors()
            )

            Spacer(modifier = Modifier.height(26.dp))

            SectionTitle("Choose a World")

            if (worlds.isEmpty()) {

                Text(
                    text = "No worlds available. Create a world first.",
                    color = AppColors.TextSecondary,
                    fontSize = 13.sp
                )

            } else {

                worlds.forEach { world ->

                    SelectionCard(
                        title = world.name,
                        selected = selectedWorld?.id == world.id,
                        onClick = {
                            selectedWorld = world
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            SectionTitle("Add Characters")

            Text(
                text = "Select one or more characters.",
                color = AppColors.TextSecondary,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (characters.isEmpty()) {

                Text(
                    text = "No characters available yet.",
                    color = AppColors.TextSecondary,
                    fontSize = 13.sp
                )

            } else {

                characters.forEach { character ->

                    val isSelected = selectedCharacters.any {
                        it.id == character.id
                    }

                    SelectionCard(
                        title = character.name,
                        selected = isSelected,
                        onClick = {

                            if (isSelected) {
                                selectedCharacters.removeAll {
                                    it.id == character.id
                                }
                            } else {
                                selectedCharacters.add(character)
                            }
                        },
                        multiple = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            SectionTitle("Scenario")

            OutlinedTextField(
                value = scenario,
                onValueChange = { scenario = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 150.dp),
                placeholder = {
                    Text("Describe the opening situation...")
                },
                shape = RoundedCornerShape(14.dp),
                colors = creationFieldColors(),
                minLines = 5
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = {

                    onCreateStory(
                        StoryDraft(
                            title = title.trim(),
                            world = selectedWorld,
                            characters = selectedCharacters.toList(),
                            scenario = scenario.trim()
                        )
                    )
                },
                enabled = title.isNotBlank()
                    && selectedWorld != null
                    && scenario.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary,
                    contentColor = Color.White
                )
            ) {

                Text(
                    "Begin Story",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun SelectionCard(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    multiple: Boolean = false
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                if (selected) Color(0xFF393044)
                else AppColors.Surface,
                RoundedCornerShape(13.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = title,
            color = AppColors.TextPrimary,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp
        )

        if (multiple) {

            Checkbox(
                checked = selected,
                onCheckedChange = {
                    onClick()
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = AppColors.Primary
                )
            )

        } else {

            RadioButton(
                selected = selected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(
                    selectedColor = AppColors.Primary
                )
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {

    Text(
        text = text,
        color = AppColors.TextPrimary,
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
private fun creationFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = AppColors.Primary,
        unfocusedBorderColor = AppColors.Border,
        focusedTextColor = AppColors.TextPrimary,
        unfocusedTextColor = AppColors.TextPrimary,
        focusedPlaceholderColor = AppColors.TextSecondary,
        unfocusedPlaceholderColor = AppColors.TextSecondary,
        cursorColor = AppColors.Primary
    )
