package com.example.otpauthapp.data

import timber.log.Timber
import kotlin.random.Random

data class OtpData(
    val otp: String,
    val createdAt: Long,
    var attempts: Int = 0
)

class OtpManager {

    private val otpMap = mutableMapOf<String, OtpData>()
    private val expiryTime = 60_000L
    private val maxAttempts = 3

    fun generateOtp(email: String): Long {
        val otp = Random.nextInt(100000, 999999).toString()
        otpMap[email] = OtpData(otp, System.currentTimeMillis())

        Timber.d("OTP for $email = $otp")

        return System.currentTimeMillis() + expiryTime
    }


    fun validateOtp(email: String, input: String): Pair<Boolean, Int> {
        val data = otpMap[email] ?: return false to maxAttempts

        if (System.currentTimeMillis() - data.createdAt > expiryTime) {
            otpMap.remove(email)
            return false to maxAttempts
        }

        if (data.attempts >= maxAttempts) {
            otpMap.remove(email)
            return false to 0
        }

        data.attempts++

        return if (data.otp == input) {
            true to (maxAttempts - data.attempts)
        } else {
            false to (maxAttempts - data.attempts)
        }
    }
}
