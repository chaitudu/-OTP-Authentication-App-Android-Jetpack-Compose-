package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SessionScreen(vm: AuthViewModel) {

    var elapsed by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            elapsed =
                (System.currentTimeMillis() - vm.state.sessionStart) / 1000
            delay(1000)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Session Active ",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = "Duration",
                    color = Color.Gray
                )

                Text(
                    text = "${elapsed / 60} min ${elapsed % 60} sec",
                    style = MaterialTheme.typography.headlineMedium
                )

                Button(
                    onClick = { vm.logout() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Logout")
                }
            }
        }
    }
}
