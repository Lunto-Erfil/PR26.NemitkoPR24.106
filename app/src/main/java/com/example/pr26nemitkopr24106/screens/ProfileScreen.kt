package com.example.pr26nemitkopr24106.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import com.example.pr26nemitkopr24106.ui.theme.*

@Composable
fun ProfileScreen(navController: NavController) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = OechBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Box(
                modifier = Modifier.fillMaxWidth()
                    .background(brush = Brush.verticalGradient(colors = listOf(OechBlue, OechBlueDark)))
                    .padding(horizontal = 20.dp, vertical = 28.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.size(84.dp).clip(CircleShape).background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Person, null, tint = OechBlue, modifier = Modifier.size(52.dp))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Alex Johnson", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("alex.johnson@example.com", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(0.8f))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Stats row
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceAround) {
                    ProfileStat(value = "24", label = "Orders")
                    ProfileStat(value = "4.8", label = "Rating")
                    ProfileStat(value = "$2,540", label = "Balance")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Menu items
            val menuItems = listOf(
                Triple(Icons.Filled.Person, "Personal Information", Color(0xFFE3F2FD)),
                Triple(Icons.Filled.LocationOn, "Saved Addresses", Color(0xFFE8F5E9)),
                Triple(Icons.Filled.AccountBalanceWallet, "Payment Methods", OechOrangeLight),
                Triple(Icons.Filled.Notifications, "Notifications", Color(0xFFF3E5F5)),
                Triple(Icons.Filled.Security, "Privacy & Security", Color(0xFFFCE4EC)),
                Triple(Icons.Filled.HelpOutline, "Help & Support", Color(0xFFE0F7FA))
            )

            menuItems.forEach { (icon, label, bg) ->
                ProfileMenuItem(icon = icon, label = label, bg = bg)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Logout
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F0)),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Logout, null, tint = Color(0xFFE53935), modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(14.dp))
                    Text("Log Out", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = Color(0xFFE53935))
                }
            }
        }
    }
}

@Composable
private fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = OechBlue)
        Text(label, style = MaterialTheme.typography.labelMedium, color = OechTextSecondary)
    }
}

@Composable
private fun ProfileMenuItem(icon: ImageVector, label: String, bg: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(38.dp).clip(RoundedCornerShape(10.dp)).background(bg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = OechBlue, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, color = OechTextPrimary, modifier = Modifier.weight(1f))
            Icon(Icons.Filled.ChevronRight, null, tint = OechTextSecondary, modifier = Modifier.size(20.dp))
        }
    }
}
