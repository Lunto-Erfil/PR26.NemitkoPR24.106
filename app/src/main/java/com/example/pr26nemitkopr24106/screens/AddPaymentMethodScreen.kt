package com.example.pr26nemitkopr24106.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pr26nemitkopr24106.ui.theme.*

data class PaymentOption(
    val id: Int,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val iconBg: Color,
    val iconTint: Color
)

private val paymentOptions = listOf(
    PaymentOption(
        id = 0,
        title = "Credit Card",
        subtitle = "Visa, Mastercard, Amex",
        icon = Icons.Filled.CreditCard,
        iconBg = Color(0xFFE3F2FD),
        iconTint = Color(0xFF1565C0)
    ),
    PaymentOption(
        id = 1,
        title = "Debit Card",
        subtitle = "Linked bank account",
        icon = Icons.Filled.CreditScore,
        iconBg = Color(0xFFE8F5E9),
        iconTint = Color(0xFF2E7D32)
    ),
    PaymentOption(
        id = 2,
        title = "PayPal",
        subtitle = "Pay via PayPal balance",
        icon = Icons.Filled.AccountBalanceWallet,
        iconBg = Color(0xFFFFF3E0),
        iconTint = Color(0xFFE65100)
    ),
    PaymentOption(
        id = 3,
        title = "Bank Transfer",
        subtitle = "Direct bank transfer",
        icon = Icons.Filled.AccountBalance,
        iconBg = Color(0xFFF3E5F5),
        iconTint = Color(0xFF6A1B9A)
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPaymentMethodScreen(navController: NavController) {
    var selectedOption by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Payment Method",
                        fontWeight = FontWeight.Bold,
                        color = OechTextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBackIosNew,
                            contentDescription = "Back",
                            tint = OechTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = OechBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Select your preferred payment method to top up your wallet or pay for deliveries.",
                style = MaterialTheme.typography.bodyMedium,
                color = OechTextSecondary,
                lineHeight = 22.sp
            )
            Spacer(modifier = Modifier.height(24.dp))

            paymentOptions.forEach { option ->
                PaymentOptionCard(
                    option = option,
                    isSelected = selectedOption == option.id,
                    onSelect = { selectedOption = option.id }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Card number input (shown when Credit or Debit selected)
            if (selectedOption == 0 || selectedOption == 1) {
                CardDetailsSection()
                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = OechBlue)
            ) {
                Icon(
                    imageVector = Icons.Filled.Save,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Save Payment Method",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PaymentOptionCard(
    option: PaymentOption,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect),
        shape = RoundedCornerShape(16.dp),
        border = if (isSelected) BorderStroke(2.dp, OechBlue) else BorderStroke(1.dp, OechDivider),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) OechOrangeLight else Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 4.dp else 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(option.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = option.icon,
                    contentDescription = null,
                    tint = option.iconTint,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = option.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = OechTextPrimary
                )
                Text(
                    text = option.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OechTextSecondary
                )
            }
            RadioButton(
                selected = isSelected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(
                    selectedColor = OechBlue,
                    unselectedColor = NavUnselected
                )
            )
        }
    }
}

@Composable
private fun CardDetailsSection() {
    Column {
        Text(
            text = "Card Details",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = OechTextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))
        var cardNumber by remember { mutableStateOf("") }
        var cardHolder by remember { mutableStateOf("") }
        var expiry by remember { mutableStateOf("") }
        var cvv by remember { mutableStateOf("") }

        OutlinedTextField(
            value = cardNumber,
            onValueChange = { if (it.length <= 16) cardNumber = it.filter { c -> c.isDigit() } },
            label = { Text("Card Number") },
            placeholder = { Text("1234 5678 9012 3456") },
            leadingIcon = {
                Icon(Icons.Filled.CreditCard, contentDescription = null, tint = OechBlue)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OechBlue,
                focusedLabelColor = OechBlue,
                cursorColor = OechBlue
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = cardHolder,
            onValueChange = { cardHolder = it },
            label = { Text("Card Holder Name") },
            placeholder = { Text("John Doe") },
            leadingIcon = {
                Icon(Icons.Filled.Person, contentDescription = null, tint = OechBlue)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OechBlue,
                focusedLabelColor = OechBlue,
                cursorColor = OechBlue
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = expiry,
                onValueChange = { if (it.length <= 5) expiry = it },
                label = { Text("MM/YY") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = OechBlue,
                    focusedLabelColor = OechBlue,
                    cursorColor = OechBlue
                ),
                singleLine = true
            )
            OutlinedTextField(
                value = cvv,
                onValueChange = { if (it.length <= 3) cvv = it.filter { c -> c.isDigit() } },
                label = { Text("CVV") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = OechBlue,
                    focusedLabelColor = OechBlue,
                    cursorColor = OechBlue
                ),
                singleLine = true
            )
        }
    }
}
