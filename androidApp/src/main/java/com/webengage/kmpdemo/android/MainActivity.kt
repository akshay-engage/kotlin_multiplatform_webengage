package com.webengage.kmpdemo.android

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.webengage.kmpdemo.LoginManager
import com.webengage.sdk.android.WebEngage

class MainActivity : ComponentActivity() {
    private val loginManager = LoginManager()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        Log.d("MainActivity", "onCreate called")
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen(loginManager)
                }
            }
        }
    }
}

@Composable
fun LoginScreen(loginManager: LoginManager) {
    Log.d("LoginScreen", "Composing UI")
    var username by remember { mutableStateOf("") }
    var trackText by remember { mutableStateOf("") }
    var isLoggedIn by remember { mutableStateOf(loginManager.isUserLoggedIn()) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isLoggedIn) {
            ProfileSection(
                onLogout = {
                    Log.d("LoginScreen", "Logout requested")
                    loginManager.logout()
                    WebEngage.get().user().logout()
                    isLoggedIn = false
                }
            )
        } else {
            LoginSection(
                username = username,
                onUsernameChange = { username = it },
                onLogin = {
                    Log.d("LoginScreen", "Login requested")
                    if (username.isNotBlank()) {
                        loginManager.login(username)
                        WebEngage.get().user().login(username)
                        isLoggedIn = true
                    }
                }
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        TrackingSection(
            trackText = trackText,
            onTrackTextChange = { trackText = it },
            onTrack = {
                Log.d("LoginScreen", "Track event requested")
                if (trackText.isNotBlank()) {
                    loginManager.trackEvent(trackText)
                    WebEngage.get().analytics().track(trackText)
                }
            }
        )
    }
}

@Composable
fun LoginSection(
    username: String,
    onUsernameChange: (String) -> Unit,
    onLogin: () -> Unit
) {
    OutlinedTextField(
        value = username,
        onValueChange = onUsernameChange,
        label = { Text("Username") },
        modifier = Modifier.fillMaxWidth()
    )
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Button(onClick = onLogin) {
        Text("Login")
    }
}

@Composable
fun ProfileSection(onLogout: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    
    OutlinedTextField(
        value = email,
        onValueChange = { email = it },
        label = { Text("Email") },
        modifier = Modifier.fillMaxWidth()
    )
    
    Spacer(modifier = Modifier.height(16.dp))
    
    OutlinedTextField(
        value = phoneNumber,
        onValueChange = { phoneNumber = it },
        label = { Text("Phone Number") },
        modifier = Modifier.fillMaxWidth()
    )
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Button(
        onClick = {
            Log.d("ProfileSection", "Update profile requested")
            if (email.isNotBlank()) {
                WebEngage.get().user().setEmail(email)
            }
            if (phoneNumber.isNotBlank()) {
                WebEngage.get().user().setPhoneNumber(phoneNumber)
            }
        }
    ) {
        Text("Update Profile")
    }
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Button(onClick = onLogout) {
        Text("Logout")
    }
}

@Composable
fun TrackingSection(
    trackText: String,
    onTrackTextChange: (String) -> Unit,
    onTrack: () -> Unit
) {
    OutlinedTextField(
        value = trackText,
        onValueChange = onTrackTextChange,
        label = { Text("Event to track") },
        modifier = Modifier.fillMaxWidth()
    )
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Button(onClick = onTrack) {
        Text("Track")
    }
}
