package com.example.pr26nemitkopr24106.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pr26nemitkopr24106.navigation.Screen
import com.example.pr26nemitkopr24106.ui.theme.*

private data class OrderItem(
    val id: String,
    val date: String,
    val status: String,
    val amount: String,
    val statusColor: Color
)

private val orders = listOf(
    OrderItem("#2847", "19 Jun 2026", "On The Way", "$25.50", OechBlue),
    OrderItem("#2831", "17 Jun 2026", "Processing", "$18.00", Color(0xFF2196F3)),
    OrderItem("#2815", "14 Jun 2026", "Delivered", "$32.00", OechSuccess),
    OrderItem("#2799", "10 Jun 2026", "Delivered", "$18.00", OechSuccess),
    OrderItem("#2784", "05 Jun 2026", "Cancelled", "$0.00", Color(0xFFE53935)),
    OrderItem("#2760", "28 May 2026", "Delivered", "$45.00", OechSuccess),
)

@Composable
fun OrdersScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("All", "Active", "Delivered")

    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = OechBackground
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            // Header
            Box(
                modifier = Modifier.fillMaxWidth()
                    .background(brush = Brush.verticalGradient(colors = listOf(OechBlue, OechBlueDark)))
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Text("My Orders", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Color.White)
            }

            // Tabs
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = OechBlue
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(title, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal)
                        }
                    )
                }
            }

            val filteredOrders = when (selectedTab) {
                1 -> orders.filter { it.status == "On The Way" || it.status == "Processing" }
                2 -> orders.filter { it.status == "Delivered" }
                else -> orders
            }

            LazyColumn(contentPadding = PaddingValues(vertical = 12.dp)) {
                items(filteredOrders) { order ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp)
                            .clickable { navController.navigate(Screen.Tracking.route) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(OechOrangeLight),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.LocalShipping, null, tint = OechBlue, modifier = Modifier.size(22.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Order ${order.id}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = OechTextPrimary)
                                Text(order.date, style = MaterialTheme.typography.bodyMedium, color = OechTextSecondary)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(order.amount, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = OechTextPrimary)
                                Box(
                                    modifier = Modifier.clip(RoundedCornerShape(6.dp))
                                        .background(order.statusColor.copy(alpha = 0.1f))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(order.status, style = MaterialTheme.typography.labelMedium, color = order.statusColor, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
