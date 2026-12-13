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

data class CharacterDraft(
    val name: String,
    val appearance: String,
    val personality: String,
    val background: String,
    val dialogueStyle: String
)

@Composable
fun CharacterCreationUI(
    onBack: () -> Unit,
    onCreateCharacter: (CharacterDraft) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var appearance by remember { mutableStateOf("") }
    var personality by remember { mutableStateOf("") }
    var background by remember { mutableStateOf("") }
    var dialogueStyle by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {
        CreationHeader(
            title = "New Character",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            CharacterField(
                title = "Name",
                value = name,
                onValueChange = { name = it },
                placeholder = "Character name",
                singleLine = true
            )

            CharacterField(
                title = "Appearance",
                value = appearance,
                onValueChange = { appearance = it },
                placeholder = "Describe how the character looks..."
            )

            CharacterField(
                title = "Personality",
                value = personality,
                onValueChange = { personality = it },
                placeholder = "Describe their personality..."
            )

            CharacterField(
                title = "Background",
                value = background,
                onValueChange = { background = it },
                placeholder = "Their history and past..."
            )

            CharacterField(
                title = "Dialogue Style",
                value = dialogueStyle,
                onValueChange = { dialogueStyle = it },
                placeholder = "How does this character speak?"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onCreateCharacter(
                        CharacterDraft(
                            name = name.trim(),
                            appearance = appearance.trim(),
                            personality = personality.trim(),
                            background = background.trim(),
                            dialogueStyle = dialogueStyle.trim()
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
                    "Create Character",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun CharacterField(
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

@Composable
private fun CreationHeader(
    title: String,
    onBack: () -> Unit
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
            text = title,
            color = AppColors.TextPrimary,
            fontSize = 21.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
