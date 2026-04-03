package com.tipcalculator.pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tipcalculator.pro.domain.model.getCurrencySymbol
import com.tipcalculator.pro.ui.viewmodel.CalculatorViewModel
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val calculationResult = uiState.calculationResult

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tip Calculator Pro") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = {
                    IconButton(onClick = onNavigateToHistory) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Bill Amount Input
            OutlinedTextField(
                value = if (uiState.billAmount > 0) uiState.billAmount.toString() else "",
                onValueChange = viewModel::updateBillAmount,
                label = { Text("Bill Amount") },
                prefix = { Text(uiState.settings.getCurrencySymbol()) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Quick Tip Presets
            Text(
                text = "Quick Tip",
                style = MaterialTheme.typography.labelLarge
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                uiState.settings.quickTipPresets.forEach { preset ->
                    TipPresetButton(
                        percentage = preset,
                        isSelected = uiState.tipPercentage == preset,
                        onClick = { viewModel.updateTipPercentage(preset) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Custom Tip Slider
            Text(
                text = "Custom Tip: ${uiState.tipPercentage}%",
                style = MaterialTheme.typography.labelLarge
            )
            Slider(
                value = uiState.tipPercentage.toFloat(),
                onValueChange = { viewModel.updateTipPercentage(it.toInt()) },
                valueRange = 0f..30f,
                steps = 29
            )

            // Split Bill Section
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Split Bill",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        IconButton(onClick = viewModel::decrementSplit) {
                            Text("-", style = MaterialTheme.typography.headlineMedium)
                        }
                        Text(
                            text = "${uiState.splitCount} ${if (uiState.splitCount == 1) "person" else "people"}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        IconButton(onClick = viewModel::incrementSplit) {
                            Text("+", style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                }
            }

            // Results Card
            if (calculationResult != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ResultRow("Tip Amount", calculationResult.formattedTipAmount)
                        ResultRow("Total", calculationResult.formattedTotalAmount, isBold = true)
                        if (uiState.splitCount > 1) {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                            ResultRow("Per Person", calculationResult.formattedPerPersonAmount, isBold = true)
                        }
                    }
                }

                // Save Button
                Button(
                    onClick = viewModel::saveCalculation,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save to History")
                }
            }
        }
    }
}

@Composable
private fun TipPresetButton(
    percentage: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedButton(
        onClick = onClick,
        modifier = modifier,
        colors = if (isSelected) {
            ButtonDefaults.elevatedButtonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        } else {
            ButtonDefaults.elevatedButtonColors()
        }
    ) {
        Text("$percentage%")
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    isBold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal
            )
        )
    }
}
