package com.example.karunadavanya

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.karunadavanya.ui.state.AlertsUiState
import com.example.karunadavanya.ui.viewmodel.AlertsViewModel
import com.example.karunadavanya.util.LocationHelper

@Composable
fun AlertsScreen(
    onAlertClick: (String) -> Unit,
    viewModel: AlertsViewModel = viewModel()
) {
    val context = LocalContext.current
    val locationHelper = remember { LocationHelper(context) }
    var showBottomSheet by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsState()
    
    // Fetch location once on screen entry to filter nearby alerts
    LaunchedEffect(Unit) {
        val location = locationHelper.getCurrentLocation()
        viewModel.updateLocation(location)
    }

    // Filtered alerts are provided directly by the ViewModel's uiState
    val alerts = (uiState as? AlertsUiState.Success)?.alerts ?: emptyList()
    
    // Only show the banner if a HIGH priority alert is within the filtered (nearby) list
    val recentNearbyHighPriorityAlert = alerts.firstOrNull { it.priority == AlertPriority.HIGH }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showBottomSheet = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text(stringResource(R.string.btn_report_alert)) },
                shape = FloatingActionButtonDefaults.extendedFabShape
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header Section
                Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
                    Text(
                        text = stringResource(R.string.title_alerts),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.5).sp
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = stringResource(R.string.label_real_time_sightings),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Emergency Banner: Triggered only for nearby high-priority threats
                AnimatedVisibility(
                    visible = recentNearbyHighPriorityAlert != null,
                    enter = slideInVertically() + fadeIn(),
                    exit = slideOutVertically() + fadeOut()
                ) {
                    recentNearbyHighPriorityAlert?.let {
                        NearbyAlertBanner(
                            message = stringResource(R.string.msg_critical_nearby, it.animalType),
                            isVisible = true,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                }

                when (val state = uiState) {
                    is AlertsUiState.Loading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    is AlertsUiState.Error -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = state.message, color = MaterialTheme.colorScheme.error)
                        }
                    }
                    is AlertsUiState.Success -> {
                        if (state.alerts.isEmpty()) {
                            EmptyAlertsState()
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(bottom = 88.dp)
                            ) {
                                items(state.alerts, key = { it.id }) { alert ->
                                    AlertCard(
                                        alert = alert,
                                        onClick = { onAlertClick(alert.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (showBottomSheet) {
                ReportAlertBottomSheet(
                    onDismiss = { showBottomSheet = false },
                    onSubmit = { type, locName, note, lat, lon ->
                        viewModel.reportNewAlert(type, locName, note, lat, lon)
                        showBottomSheet = false
                    }
                )
            }
        }
    }
}
