package com.composecraft.ui.templates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.cards.MetricCard
import com.composecraft.ui.lists.SettingsListItem
import com.composecraft.ui.theme.ComposeCraftTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.Savings

data class Transaction(val label: String, val amount: String, val positive: Boolean)

fun defaultTransactions() = listOf(
    Transaction("Salary deposit", "+$4,200", true),
    Transaction("Rent payment", "-$1,450", false),
    Transaction("Coffee shop", "-$5.80", false),
    Transaction("Freelance", "+$850", true),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceDashboardScreen(
    balance: String = "$12,480.50",
    transactions: List<Transaction> = defaultTransactions(),
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Wallet") }) },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Total balance", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(balance, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricCard("Income", "$5,050", delta = "+8%")
                    MetricCard("Expenses", "$1,456", delta = "-3%")
                }
            }
            item { Text("Recent", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 8.dp)) }
            items(transactions) { tx ->
                SettingsListItem(
                    title = tx.label,
                    subtitle = tx.amount,
                    icon = if (tx.positive) Icons.Rounded.Savings else Icons.Rounded.CreditCard,
                    onClick = {},
                )
            }
        }
    }
}

@Preview
@Composable
private fun FinanceDashboardScreenPreview() = ComposeCraftTheme { FinanceDashboardScreen() }
