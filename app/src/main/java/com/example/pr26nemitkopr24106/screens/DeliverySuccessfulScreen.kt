package com.example.pr26nemitkopr24106.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pr26nemitkopr24106.navigation.Screen
import com.example.pr26nemitkopr24106.ui.theme.*

data class DeliveryStage(val label: String, val completed: Boolean)

private val deliveryStages = listOf(
    DeliveryStage("Order\nPlaced", true),
    DeliveryStage("Picked\nUp", true),
    DeliveryStage("In\nTransit", true),
    DeliveryStage("Delivered", true)
)

@Composable
fun DeliverySuccessfulScreen(navController: NavController) {
    var rating by remember { mutableIntStateOf(0) }

    // Animated progress bar
    val progress by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1200, easing = EaseOutCubic),
        label = "delivery_progress"
    )

    // Pulse animation for success icon
    val scale by rememberInfiniteTransition(label = "pulse").animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OechBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Orange header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(OechBlue, OechBlueDark)
                    )
                )
                .padding(top = 48.dp, bottom = 64.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Success icon with pulse
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .scale(scale)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Success",
                        tint = OechSuccess,
                        modifier = Modifier.size(64.dp)
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Delivery Successful!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Your package has been delivered",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        // Content card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (-28).dp)
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Order info
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    InfoChip(label = "Order ID", value = "#2847")
                    InfoChip(label = "Date", value = "19 Jun 2026")
                    InfoChip(label = "Cost", value = "$25.50")
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Delivery progress stages
                Text(
                    text = "Delivery Progress",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = OechTextPrimary,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(16.dp))

                DeliveryProgressSection(progress = progress)

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = OechDivider)
                Spacer(modifier = Modifier.height(20.dp))

                // Rating section
                Text(
                    text = "Rate Your Experience",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = OechTextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "How was your delivery?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OechTextSecondary
                )
                Spacer(modifier = Modifier.height(12.dp))
                RatingBar(rating = rating, onRatingChange = { rating = it })
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Delivery address confirmation
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = OechOrangeLight),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = OechBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Delivered to",
                        style = MaterialTheme.typography.labelMedium,
                        color = OechTextSecondary
                    )
                    Text(
                        text = "27 Kreshchatyk Ave, Kyiv",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OechTextPrimary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Action buttons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    navController.navigate(Screen.Wallet.route) {
                        popUpTo(Screen.Wallet.route) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OechBlue)
            ) {
                Icon(Icons.Filled.Home, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Back to Home",
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
            OutlinedButton(
                onClick = { navController.navigate(Screen.Tracking.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = OechBlue)
            ) {
                Icon(Icons.Filled.Receipt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "View Receipt", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
private fun DeliveryProgressSection(progress: Float) {
    Column {
        // Progress bar
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = OechBlue,
            trackColor = OechOrangeLight
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Stage indicators
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            deliveryStages.forEach { stage ->
                DeliveryStageItem(stage = stage)
            }
        }
    }
}

@Composable
private fun DeliveryStageItem(stage: DeliveryStage) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(70.dp)
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(if (stage.completed) OechBlue else OechDivider),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (stage.completed) Icons.Filled.Check else Icons.Filled.Circle,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stage.label,
            style = MaterialTheme.typography.labelMedium,
            color = if (stage.completed) OechBlue else OechTextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 16.sp,
            fontWeight = if (stage.completed) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun InfoChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = OechTextSecondary
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = OechTextPrimary
        )
    }
}

@Composable
private fun RatingBar(rating: Int, onRatingChange: (Int) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(5) { index ->
            val filled = index < rating
            IconButton(onClick = { onRatingChange(index + 1) }) {
                Icon(
                    imageVector = if (filled) Icons.Filled.Star else Icons.Filled.StarOutline,
                    contentDescription = "Star ${index + 1}",
                    tint = if (filled) Color(0xFFFFC107) else OechDivider,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}
