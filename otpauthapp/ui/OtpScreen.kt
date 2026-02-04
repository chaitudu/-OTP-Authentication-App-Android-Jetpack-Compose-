package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun OtpScreen(vm: AuthViewModel) {

    var otp by rememberSaveable { mutableStateOf("") }
    var remainingTime by remember { mutableStateOf(0L) }

    LaunchedEffect(vm.state.otpExpiryAt) {
        while (true) {
            remainingTime =
                (vm.state.otpExpiryAt - System.currentTimeMillis()) / 1000
            if (remainingTime <= 0) break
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Verify OTP",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    text = "Sent to ${vm.state.email}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                if (remainingTime > 0) {
                    Text(
                        text = "Expires in ${remainingTime}s",
                        color = Color.Red
                    )
                } else {
                    Text(
                        text = "OTP expired",
                        color = Color.Red
                    )
                }

                OutlinedTextField(
                    value = otp,
                    onValueChange = { otp = it },
                    label = { Text("6 digit OTP") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                vm.state.error?.let {
                    Text(it, color = Color.Red)
                }

                Button(
                    onClick = { vm.verifyOtp(otp) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = remainingTime > 0
                ) {
                    Text("Verify OTP")
                }

                //  RESEND OTP UI
                if (remainingTime <= 0) {

                    Divider()

                    Text(
                        text = "Resend attempts left: ${3 - vm.state.resendCount}",
                        style = MaterialTheme.typography.bodySmall
                    )

                    OutlinedButton(
                        onClick = {
                            vm.sendOtp(vm.state.email, isResend = true)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Resend OTP")
                    }
                }
            }
        }
    }
}
