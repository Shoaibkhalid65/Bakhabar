package com.optictoolcompk.bakhabar.practice

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.optictoolcompk.bakhabar.R
import com.optictoolcompk.bakhabar.ui.theme.BackgroundColor1
import com.optictoolcompk.bakhabar.ui.theme.BackgroundColor2
import com.optictoolcompk.bakhabar.ui.theme.BadgeContainerColor
import com.optictoolcompk.bakhabar.ui.theme.CardContainerColor1
import com.optictoolcompk.bakhabar.ui.theme.CardContainerColor2


@Immutable
data class SocialGridItem(
    val painter: Painter,
    val text: String,
    val notificationCount: Int
)

@Preview
@Composable
fun HomeScreenPractice() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(BackgroundColor1, BackgroundColor2)
                )
            )
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .safeContentPadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "19.35",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium
            )
            Icon(
                painter = painterResource(R.drawable.clear_sky),
                contentDescription = "sunny cloud icon",
                modifier = Modifier.size(36.dp),
                tint = Color.White
            )
        }

//        Spacer(modifier = Modifier.size(6.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3 / 1.7f),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                CardContainerColor1,
                                CardContainerColor2
                            )
                        )
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.calendar_date),
                    tint = Color.White,
                    modifier = Modifier
                        .size(24.dp)
                        .align(alignment = Alignment.TopEnd),
                    contentDescription = "calendar date icon"
                )
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(
                        20.dp,
                        Alignment.CenterHorizontally
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(1f),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "OCTOBER",
                            color = Color.White.copy(0.6f)
                        )
                        Text(
                            text = "05",
                            color = Color.White,
                            letterSpacing = 2.sp,
                            style = MaterialTheme.typography.displayLarge
                        )
                        Text(
                            text = "THURSDAY",
                            color = Color.White.copy(0.6f)
                        )
                    }

                    VerticalDivider(
                        modifier = Modifier.fillMaxHeight(),
                        thickness = 2.dp,
                        color = BackgroundColor2
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(1.6f),
                        verticalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "EVENTS",
                            color = Color.White.copy(0.6f)
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "Work daily stand up",
                                color = Color.White,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "10.30-11.30",
                                color = BadgeContainerColor
                            )
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "Yoga class",
                                color = Color.White,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "16.30-18.00",
                                color = BadgeContainerColor
                            )
                        }

                    }

                }

            }
        }

        Text(
            text = "CALENDAR",
            color = Color.White.copy(0.8f)
        )

//        Spacer(modifier = Modifier.size(4.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3 / 1.8f),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    SocialCard(
                        modifier = Modifier.weight(1f),
                        socialGridItem = SocialGridItem(
                            painter = painterResource(R.drawable.email),
                            text = "Email",
                            notificationCount = 3
                        )
                    )
                    SocialCard(
                        modifier = Modifier.weight(1f),
                        socialGridItem = SocialGridItem(
                            painter = painterResource(R.drawable.alarm),
                            text = "Alarm",
                            notificationCount = 0
                        )
                    )
                }
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    SocialCard(
                        modifier = Modifier.weight(1f),
                        socialGridItem = SocialGridItem(
                            painter = painterResource(R.drawable.comment),
                            text = "Chat",
                            notificationCount = 5
                        ),
                    )
                    SocialCard(
                        modifier = Modifier.weight(1f),
                        socialGridItem = SocialGridItem(
                            painter = painterResource(R.drawable.instagram),
                            text = "Instagram",
                            notificationCount = 2
                        )
                    )

                }
            }
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    CardContainerColor1,
                                    CardContainerColor2
                                )
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.double_quotes),
                            tint = BadgeContainerColor,
                            contentDescription = "double quotes icon",
                            modifier = Modifier
                                .size(54.dp)
                                .align(Alignment.TopStart)
                        )
                        Text(
                            text = "Seize the present, trust tomorrow.",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                        Icon(
                            painter = painterResource(R.drawable.double_quotes),
                            tint = BadgeContainerColor,
                            contentDescription = "double quotes icon",
                            modifier = Modifier
                                .size(54.dp)
                                .align(Alignment.BottomEnd)
                                .rotate(180f)
                        )
                    }
                }
                Text(
                    text = "Today's inspiration",
                    color = Color.White.copy(0.8f)
                )
            }
        }

//        Spacer(modifier = Modifier.size(3.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3 / 1f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                CardContainerColor1,
                                CardContainerColor2
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.nature_image),
                        contentDescription = "nature image",
                        modifier = Modifier
                            .fillMaxHeight()
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop,
                    )
                    Column(
                        modifier = Modifier.fillMaxHeight().weight(1f),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(
                            text = "Song's name",
                            color = Color.White,
                            style= MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Music band",
                            color = BadgeContainerColor,
                        )
                        Text(
                            text = "2.58'",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.End,
                            color = BadgeContainerColor
                        )
                        LinearProgressIndicator(
                            progress = {
                                0.25f
                            },
                            color = BadgeContainerColor,
                            trackColor = BackgroundColor2,
                            gapSize = 0.dp,
                            drawStopIndicator = {}
                        )

                    }
                }
            }
        }

        Text(
            text = "Music",
            color = Color.White.copy(0.8f)
        )


    }
}

@Composable
fun SocialCard(
    modifier: Modifier = Modifier,
    socialGridItem: SocialGridItem
) {
    Column(
        modifier = modifier.padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(CardContainerColor1, CardContainerColor2)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = socialGridItem.painter,
                        contentDescription = socialGridItem.text,
                        modifier = Modifier.size(32.dp),
                        tint = Color.White
                    )
                }
            }

            if (socialGridItem.notificationCount > 0) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = 6.dp, y = (-6).dp)
                        .background(BadgeContainerColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = socialGridItem.notificationCount.toString(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Text(
            text = socialGridItem.text,
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 13.sp
        )
    }
}