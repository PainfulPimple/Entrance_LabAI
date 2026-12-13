package com.entrancelab.app.application.userinterface

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.entrancelab.app.application.theme.AppColors

data class WorldDraft(
    val name: String,
    val description: String,
    val geography: String,
    val history: String,
    val society: String,
    val rules: String
)

@Composable
fun WorldCreationUI(
    onBack: () -> Unit,
    onCreateWorld: (WorldDraft) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var geography by remember { mutableStateOf("") }
    var history by remember { mutableStateOf("") }
    var society by remember { mutableStateOf("") }
    var rules by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.TextPrimary
                )
            }

            Text(
                text = "New World",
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
            WorldField(
                "World Name",
                name,
                { name = it },
                "Give your world a name",
                true
            )

            WorldField(
                "Description",
                description,
                { description = it },
                "What is this world?"
            )

            WorldField(
                "Geography & Locations",
                geography,
                { geography = it },
                "Regions, cities, landscapes..."
            )

            WorldField(
                "History & Lore",
                history,
                { history = it },
                "Important events, legends, and history..."
            )

            WorldField(
                "Society & Culture",
                society,
                { society = it },
                "Civilizations, factions, traditions..."
            )

            WorldField(
                "World Rules",
                rules,
                { rules = it },
                "Magic, technology, laws, and limitations..."
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onCreateWorld(
                        WorldDraft(
                            name = name.trim(),
                            description = description.trim(),
                            geography = geography.trim(),
                            history = history.trim(),
                            society = society.trim(),
                            rules = rules.trim()
                        )
                    )
                },
                enabled = name.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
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
}

@Composable
private fun WorldField(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = false
) {
    Column(modifier = Modifier.padding(bottom = 20.dp)) {
        Text(
            text = title,
            color = AppColors.TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    placeholder,
                    color = AppColors.TextSecondary
                )
            },
            singleLine = singleLine,
            minLines = if (singleLine) 1 else 3,
            shape = RoundedCornerShape(14.dp),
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
