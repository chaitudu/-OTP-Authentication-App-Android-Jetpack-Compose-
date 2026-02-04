package com.example.otpauthapp.analytics

import timber.log.Timber


/**
 * Centralized analytics logger
 * Using Timber as the external SDK (as allowed by assignment)
 */
object AnalyticsLogger {

    fun logOtpGenerated(email: String) {
        Timber.i("Analytics: OTP generated for email=$email")
    }

    fun logOtpSuccess(email: String) {
        Timber.i("Analytics: OTP validation SUCCESS for email=$email")
    }

    fun logOtpFailure(email: String) {
        Timber.w("Analytics: OTP validation FAILED for email=$email")
    }

    fun logLogout(email: String) {
        Timber.i("Analytics: User LOGOUT email=$email")
    }
}
