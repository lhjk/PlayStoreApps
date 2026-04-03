package com.tipcalculator.pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tipcalculator.pro.domain.model.DarkMode
import com.tipcalculator.pro.domain.model.RoundMode
import com.tipcalculator.pro.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val settings = uiState.settings

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Default Tip Section
                SettingsSection(title = "Default Tip Percentage") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Slider(
                            value = settings.defaultTipPercentage.toFloat(),
                            onValueChange = { viewModel.updateDefaultTipPercentage(it.toInt()) },
                            valueRange = 0f..30f,
                            steps = 29,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${settings.defaultTipPercentage}%",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                // Currency Section
                SettingsSection(title = "Currency") {
                    val currencies = listOf(
                        "USD" to "US Dollar ($)",
                        "EUR" to "Euro (€)",
                        "GBP" to "British Pound (£)",
                        "JPY" to "Japanese Yen (¥)",
                        "CAD" to "Canadian Dollar (C$)",
                        "AUD" to "Australian Dollar (A$)",
                        "CHF" to "Swiss Franc (Fr)",
                        "INR" to "Indian Rupee (₹)"
                    )
                    var expanded by remember { mutableStateOf(false) }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = it }
                    ) {
                        OutlinedTextField(
                            value = currencies.find { it.first == settings.currencyCode }?.second ?: settings.currencyCode,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Select Currency") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            currencies.forEach { (code, name) ->
                                DropdownMenuItem(
                                    text = { Text(name) },
                                    onClick = {
                                        viewModel.updateCurrencyCode(code)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                // Theme Section
                SettingsSection(title = "Theme") {
                    Column(Modifier.selectableGroup()) {
                        DarkMode.entries.forEach { mode ->
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .selectable(
                                        selected = (settings.darkMode == mode),
                                        onClick = { viewModel.updateDarkMode(mode) },
                                        role = Role.RadioButton
                                    )
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = (settings.darkMode == mode),
                                    onClick = null
                                )
                                Text(
                                    text = mode.name.lowercase().replaceFirstChar { it.uppercase() },
                                    modifier = Modifier.padding(start = 16.dp)
                                )
                            }
                        }
                    }
                }

                // Rounding Section
                SettingsSection(title = "Rounding") {
                    Column(Modifier.selectableGroup()) {
                        RoundMode.entries.forEach { mode ->
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .selectable(
                                        selected = (settings.roundMode == mode),
                                        onClick = { viewModel.updateRoundMode(mode) },
                                        role = Role.RadioButton
                                    )
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = (settings.roundMode == mode),
                                    onClick = null
                                )
                                Text(
                                    text = when (mode) {
                                        RoundMode.NONE -> "No rounding"
                                        RoundMode.UP -> "Round up"
                                        RoundMode.DOWN -> "Round down"
                                        RoundMode.NEAREST -> "Round to nearest"
                                    },
                                    modifier = Modifier.padding(start = 16.dp)
                                )
                            }
                        }
                    }
                }

                // About Section
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Tip Calculator Pro",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Version 1.0.0",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        content()
    }
}
