package com.example.otpauthapp.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.otpauthapp.data.OtpManager
import timber.log.Timber
import com.example.otpauthapp.analytics.AnalyticsLogger


class AuthViewModel : ViewModel() {

    private val otpManager = OtpManager()
    var state by mutableStateOf(AuthState())
        private set

    fun sendOtp(email: String, isResend: Boolean = false) {

        // If resend limit exceeded → back to login
        if (isResend && state.resendCount >= 3) {
            state = AuthState(error = "Resend limit exceeded. Please login again.")
            return
        }

        val expiryAt = otpManager.generateOtp(email)

        state = state.copy(
            email = email,
            otpSent = true,
            error = null,
            otpExpiryAt = expiryAt,
            resendCount = if (isResend) state.resendCount + 1 else 0
        )
    }

    fun verifyOtp(input: String) {

        val (success, attemptsLeft) =
            otpManager.validateOtp(state.email, input)

        if (success) {
            state = state.copy(
                loggedIn = true,
                sessionStart = System.currentTimeMillis(),
                error = null
            )
        } else {
            // If no attempts left → go back to login
            if (attemptsLeft <= 0) {
                state = AuthState(
                    error = "Too many wrong attempts. Please login again."
                )
            } else {
                state = state.copy(
                    error = "Invalid OTP",
                    // keep user on OTP screen
                )
            }
        }
    }


    fun logout() {
        state = AuthState()
    }



}
