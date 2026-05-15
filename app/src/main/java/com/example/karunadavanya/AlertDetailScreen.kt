package com.example.karunadavanya

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.SubcomposeAsyncImage
import com.example.karunadavanya.ui.viewmodel.AlertDetailViewModel
import com.example.karunadavanya.util.Resource
import com.example.karunadavanya.util.WildlifeAssets
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertDetailScreen(
    alertId: String,
    onBackClick: () -> Unit,
    viewModel: AlertDetailViewModel = viewModel()
) {
    val alertState by viewModel.alertState.collectAsState()

    LaunchedEffect(alertId) {
        viewModel.fetchAlert(alertId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF0A0A0A) // Premium Dark UI
    ) { paddingValues ->
        when (val state = alertState) {
            is Resource.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
            is Resource.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red, modifier = Modifier.size(48.dp))
                        Text(text = state.message ?: "Error loading alert", color = Color.White)
                    }
                }
            }
            is Resource.Success -> {
                AlertDetailContent(state.data, onBackClick, Modifier.padding(paddingValues))
            }
        }
    }
}

@Composable
fun AlertDetailContent(
    alert: Alert,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    
    val animalLocation = remember(alert.latitude, alert.longitude) {
        LatLng(alert.latitude, alert.longitude)
    }
    
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(animalLocation, 16f)
    }

    LaunchedEffect(animalLocation) {
        cameraPositionState.animate(
            update = CameraUpdateFactory.newLatLngZoom(animalLocation, 16f),
            durationMs = 1500
        )
    }

    // Using verified Unsplash wildlife image URLs
    val displayImageUrl = WildlifeAssets.getImageUrl(alert.animalType)

    Column(modifier = modifier.fillMaxSize().verticalScroll(scrollState)) {
        // Hero Image Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        ) {
            SubcomposeAsyncImage(
                model = displayImageUrl,
                contentDescription = alert.animalType,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                loading = {
                    Box(
                        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(32.dp), strokeWidth = 2.dp)
                    }
                },
                error = {
                    Box(
                        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
                    }
                }
            )
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xFF0A0A0A)),
                            startY = 400f
                        )
                    )
            )

            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(16.dp)
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }

            val priorityRes = when (alert.priority) {
                AlertPriority.HIGH -> R.string.label_priority_high
                AlertPriority.MEDIUM -> R.string.label_priority_medium
                AlertPriority.LOW -> R.string.label_priority_low
            }
            val priorityColor = when (alert.priority) {
                AlertPriority.HIGH -> Color(0xFFD32F2F)
                AlertPriority.MEDIUM -> Color(0xFFF57C00)
                AlertPriority.LOW -> Color(0xFF388E3C)
            }
            Surface(
                color = priorityColor,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(24.dp)
            ) {
                Text(
                    text = stringResource(priorityRes),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    ),
                    color = Color.White
                )
            }
        }

        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            Text(
                text = alert.animalType,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-1).sp
                ),
                color = Color.White
            )

            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFFE57373), modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    text = alert.location,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
                Spacer(Modifier.width(16.dp))
                Icon(Icons.Default.Schedule, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    text = alert.getFormattedTime(context),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            Spacer(Modifier.height(24.dp))

            DangerWarningUI(alert.animalType)

            Spacer(Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.label_report_details),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = alert.description.ifEmpty { stringResource(R.string.label_no_details) },
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 26.sp),
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = stringResource(R.string.label_danger_map),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            Text(
                text = "Lat: ${alert.latitude}, Lon: ${alert.longitude}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
            
            Spacer(Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF1A1A1A))
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(
                        mapType = MapType.HYBRID,
                        isMyLocationEnabled = false,
                        isBuildingEnabled = true
                    ),
                    uiSettings = MapUiSettings(
                        zoomControlsEnabled = false,
                        mapToolbarEnabled = true
                    )
                ) {
                    Marker(
                        state = MarkerState(position = animalLocation),
                        title = alert.animalType,
                        snippet = alert.location
                    )
                    
                    Circle(
                        center = animalLocation,
                        radius = 400.0,
                        fillColor = Color.Red.copy(alpha = 0.2f),
                        strokeColor = Color.Red.copy(alpha = 0.6f),
                        strokeWidth = 3f
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            SafetyInstructionsSection(alert.animalType)

            Spacer(Modifier.height(48.dp))
        }
    }
}

@Composable
fun DangerWarningUI(animalType: String) {
    Surface(
        color = Color(0xFFFFEBEE).copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFD32F2F).copy(alpha = 0.5f))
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
                    .background(Color(0xFFD32F2F), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = Color.White)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = stringResource(R.string.label_danger_zone),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFD32F2F)
                    )
                )
                Text(
                    text = "Highly active area for $animalType. Proceed with extreme caution.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun SafetyInstructionsSection(animalType: String) {
    val tips = when {
        animalType.contains("Tiger", true) -> listOf(
            "Avoid isolated areas immediately.",
            "Stay inside your vehicle at all times.",
            "Inform nearby forest authorities."
        )
        animalType.contains("Elephant", true) -> listOf(
            "Keep a safe distance of at least 50m.",
            "Avoid making loud sounds or honking.",
            "Do not attempt to cross if they are on the road."
        )
        animalType.contains("Snake", true) -> listOf(
            "Do not approach or try to move the snake.",
            "Keep an eye on its movement from a distance.",
            "Contact the wildlife rescue team."
        )
        animalType.contains("Leopard", true) || animalType.contains("Panther", true) -> listOf(
            "Stay alert near forest edges and thickets.",
            "Avoid walking alone, especially after dusk.",
            "Keep children and pets close."
        )
        else -> listOf(
            "Maintain a safe distance from the animal.",
            "Do not feed or provoke the wildlife.",
            "Stay inside your vehicle."
        )
    }

    Column {
        Text(
            text = stringResource(R.string.label_safety_instructions),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Spacer(Modifier.height(16.dp))
        tips.forEach { tip ->
            Row(
                modifier = Modifier.padding(vertical = 4.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp).padding(top = 2.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = tip,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}
