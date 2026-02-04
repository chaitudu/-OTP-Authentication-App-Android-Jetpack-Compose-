package com.example.otpauthapp.viewmodel

data class AuthState(
    val email: String = "",
    val otpSent: Boolean = false,
    val loggedIn: Boolean = false,
    val sessionStart: Long = 0L,
    val error: String? = null,

    // OTP related
    val otpExpiryAt: Long = 0L,
    val resendCount: Int = 0
)
