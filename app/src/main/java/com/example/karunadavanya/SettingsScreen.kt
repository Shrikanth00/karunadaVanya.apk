package com.example.karunadavanya

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.karunadavanya.util.LanguageManager

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val currentLang = remember { mutableStateOf(LanguageManager.getSelectedLanguage(context)) }
    val isKannada = currentLang.value == "kn"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = stringResource(R.string.title_settings),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        ListItem(
            headlineContent = { Text(stringResource(R.string.settings_language)) },
            supportingContent = { 
                Text(if (isKannada) stringResource(R.string.settings_kannada) else stringResource(R.string.settings_english)) 
            },
            trailingContent = { 
                Switch(
                    checked = isKannada, 
                    onCheckedChange = { checked ->
                        val newLang = if (checked) "kn" else "en"
                        LanguageManager.setLanguage(context, newLang)
                        currentLang.value = newLang
                    }
                ) 
            }
        )
        HorizontalDivider()
        ListItem(
            headlineContent = { Text(stringResource(R.string.settings_notifications)) },
            trailingContent = { Switch(checked = true, onCheckedChange = {}) }
        )
        HorizontalDivider()
        ListItem(
            headlineContent = { Text(stringResource(R.string.settings_dark_mode)) },
            trailingContent = { Switch(checked = false, onCheckedChange = {}) }
        )
        HorizontalDivider()
        ListItem(
            headlineContent = { Text(stringResource(R.string.settings_location_alerts)) },
            trailingContent = { Switch(checked = true, onCheckedChange = {}) }
        )
    }
}
