package com.entrancelab.app.application.userinterface

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entrancelab.app.application.theme.AppColors

@Composable
fun CreationCardUI(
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

        CreationButton(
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

            CreationButton(
                title = "Character",
                description = "Design your own characters.",
                modifier = Modifier
                    .weight(1f)
                    .height(135.dp),
                onClick = onCreateCharacter
            )

            CreationButton(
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
private fun CreationButton(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Column(
        modifier = modifier
            .background(
                AppColors.Surface,
                RoundedCornerShape(20.dp)
            )
            .border(
                1.dp,
                AppColors.Border,
                RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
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
