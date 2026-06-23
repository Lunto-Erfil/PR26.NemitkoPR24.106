package com.example.pr26nemitkopr24106.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pr26nemitkopr24106.navigation.Screen
import com.example.pr26nemitkopr24106.ui.theme.*

private data class ServiceItem(val label: String, val icon: ImageVector, val bg: Color, val tint: Color)
private val services = listOf(
    ServiceItem("Send", Icons.Filled.Send, Color(0xFFE3F2FD), Color(0xFF1565C0)),
    ServiceItem("Receive", Icons.Filled.MoveToInbox, Color(0xFFE8F5E9), Color(0xFF2E7D32)),
    ServiceItem("Track", Icons.Filled.LocalShipping, OechOrangeLight, OechBlue),
    ServiceItem("Returns", Icons.Filled.Undo, Color(0xFFF3E5F5), Color(0xFF6A1B9A))
)

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = OechBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                // Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(OechBlue, OechBlueDark)
                            )
                        )
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Good Morning,", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.85f))
                                Text("Alex Johnson", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                            IconButton(
                                onClick = { },
                                modifier = Modifier.clip(CircleShape).background(Color.White.copy(alpha = 0.2f))
                            ) {
                                Icon(Icons.Filled.Notifications, contentDescription = null, tint = Color.White)
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = "",
                            onValueChange = {},
                            placeholder = { Text("Search packages...", color = Color.White.copy(0.7f)) },
                            leadingIcon = { Icon(Icons.Filled.Search, null, tint = Color.White.copy(0.7f)) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color.White.copy(0.4f),
                                focusedBorderColor = Color.White,
                                unfocusedContainerColor = Color.White.copy(0.15f),
                                focusedContainerColor = Color.White.copy(0.15f)
                            ),
                            singleLine = true
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
                Text("Our Services", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = OechTextPrimary, modifier = Modifier.padding(horizontal = 20.dp))
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(services) { service ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable {
                                    if (service.label == "Track") navController.navigate(Screen.Tracking.route)
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier.size(60.dp).clip(RoundedCornerShape(16.dp)).background(service.bg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(service.icon, null, tint = service.tint, modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(service.label, style = MaterialTheme.typography.labelMedium, color = OechTextSecondary)
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Active Orders", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = OechTextPrimary)
                    Text("See all", style = MaterialTheme.typography.bodyMedium, color = OechBlue,
                        modifier = Modifier.clickable { navController.navigate(Screen.Orders.route) })
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            items(listOf(
                Triple("Order #2847", "On the way • ETA 15 min", Icons.Filled.LocalShipping),
                Triple("Order #2831", "Processing", Icons.Filled.Inventory)
            )) { (title, subtitle, icon) ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp)
                        .clickable { navController.navigate(Screen.Tracking.route) },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(OechOrangeLight), contentAlignment = Alignment.Center) {
                            Icon(icon, null, tint = OechBlue, modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = OechTextSecondary)
                        }
                        Icon(Icons.Filled.ChevronRight, null, tint = OechTextSecondary)
                    }
                }
            }
        }
    }
}
