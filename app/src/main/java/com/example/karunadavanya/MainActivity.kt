package com.example.karunadavanya

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.karunadavanya.ui.theme.KarunadaVanyaTheme
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Install Splash Screen before super.onCreate()
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Initialize Firebase
        try {
            FirebaseApp.initializeApp(this)
            val db = FirebaseFirestore.getInstance()
            Log.d("FirebaseSetup", "Firebase initialized successfully: ${db.app.name}")
        } catch (e: Exception) {
            Log.e("FirebaseSetup", "Firebase not initialized. Ensure google-services.json is present.", e)
        }

        enableEdgeToEdge()
        setContent {
            KarunadaVanyaTheme {
                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestMultiplePermissions()
                ) { permissions ->
                    val isGranted = permissions.values.all { it }
                    if (isGranted) {
                        Log.d("Location", "Permissions granted")
                    } else {
                        Log.d("Location", "Permissions denied")
                    }
                }

                LaunchedEffect(Unit) {
                    val permissions = arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                    if (permissions.any { ContextCompat.checkSelfPermission(this@MainActivity, it) != PackageManager.PERMISSION_GRANTED }) {
                        permissionLauncher.launch(permissions)
                    }
                }

                MainScreen()
            }
        }
    }
}
