package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ui.MainViewModel

@Composable
fun DeveloperSettingsScreen(
    viewModel: MainViewModel,
    onDismiss: () -> Unit
) {
    var password by remember { mutableStateOf("") }
    val isAuthenticated by viewModel.isDeveloperAuthenticated.collectAsState()
    
    if (!isAuthenticated) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("قسم المطورين (للمطورين فقط)", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("كلمة المرور") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.authenticateDeveloper(password) }) {
                Text("دخول")
            }
        }
    } else {
        // Dev Settings Content
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            Text("إعدادات المطور", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            // Notification Badge Toggle
            val showNotifIcon by viewModel.showNotificationIcon.collectAsState()
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("إظهار علامات الإشعارات")
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = showNotifIcon,
                    onCheckedChange = { viewModel.setShowNotificationIcon(it) }
                )
            }
            
            // Channel Management... (to be added)
            
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.logoutDeveloper(); onDismiss() }) {
                Text("خروج من وضع المطور")
            }
        }
    }
}
