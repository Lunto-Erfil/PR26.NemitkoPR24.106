package com.example.pr26nemitkopr24106.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pr26nemitkopr24106.navigation.Screen
import com.example.pr26nemitkopr24106.ui.theme.*

data class Transaction(
    val title: String,
    val subtitle: String,
    val amount: String,
    val isCredit: Boolean,
    val icon: ImageVector
)

private val sampleTransactions = listOf(
    Transaction("Top Up Balance", "From Bank Account", "+\$500.00", true, Icons.Filled.AddCard),
    Transaction("Package Delivery", "Order #2847", "-\$25.50", false, Icons.Filled.LocalShipping),
    Transaction("Package Delivery", "Order #2831", "-\$18.00", false, Icons.Filled.LocalShipping),
    Transaction("Refund", "Order #2799", "+\$18.00", true, Icons.Filled.Refresh),
    Transaction("Package Delivery", "Order #2815", "-\$32.00", false, Icons.Filled.LocalShipping),
    Transaction("Top Up Balance", "From Bank Account", "+\$200.00", true, Icons.Filled.AddCard),
)

@Composable
fun WalletScreen(navController: NavController) {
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
                WalletHeader(navController)
            }
            item {
                WalletBalanceCard(navController)
            }
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Recent Transactions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = OechTextPrimary,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            items(sampleTransactions) { tx ->
                TransactionItem(transaction = tx)
            }
        }
    }
}

@Composable
private fun WalletHeader(navController: NavController) {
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "My Wallet",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Manage your finances",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
            IconButton(
                onClick = { },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
            ) {
                Icon(
                    imageVector = Icons.Filled.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
private fun WalletBalanceCard(navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .offset(y = (-16).dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total Balance",
                style = MaterialTheme.typography.bodyMedium,
                color = OechTextSecondary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$500.00",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = OechTextPrimary,
                fontSize = 36.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Available Balance",
                style = MaterialTheme.typography.labelMedium,
                color = OechTextSecondary
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                WalletActionButton(
                    icon = Icons.Filled.Add,
                    label = "Top Up",
                    onClick = { navController.navigate(Screen.AddPayment.route) }
                )
                WalletActionButton(
                    icon = Icons.Filled.Send,
                    label = "Send",
                    onClick = { }
                )
                WalletActionButton(
                    icon = Icons.Filled.LocalShipping,
                    label = "Track",
                    onClick = { navController.navigate(Screen.Tracking.route) }
                )
                WalletActionButton(
                    icon = Icons.Filled.MoreHoriz,
                    label = "More",
                    onClick = { }
                )
            }
        }
    }
}

@Composable
private fun WalletActionButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(OechOrangeLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = OechBlue,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = OechTextSecondary
        )
    }
}

@Composable
private fun TransactionItem(transaction: Transaction) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (transaction.isCredit) Color(0xFFE8F5E9) else OechOrangeLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = transaction.icon,
                contentDescription = null,
                tint = if (transaction.isCredit) OechSuccess else OechBlue,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaction.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = OechTextPrimary
            )
            Text(
                text = transaction.subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = OechTextSecondary
            )
        }
        Text(
            text = transaction.amount,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = if (transaction.isCredit) OechSuccess else OechTextPrimary
        )
    }
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp),
        color = OechDivider,
        thickness = 0.5.dp
    )
}
