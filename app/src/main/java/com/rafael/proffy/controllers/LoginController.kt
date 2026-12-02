package com.rafael.proffy.controllers

import android.content.SharedPreferences
import com.rafael.proffy.model.AuthRepository
import com.rafael.proffy.model.LoginRequest

class LoginController(
    private val repository: AuthRepository,
    private val sharedPreferences: SharedPreferences
) {
    fun login(email: String, password: String, callback: (Boolean, String?) -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            callback(false, "Preencha todos os campos")
            return
        }

        val request = LoginRequest(email, password)

        repository.login(request) { result ->
            result.onSuccess { response ->
                sharedPreferences.edit()
                    .putString("token", response.token)
                    .apply()

                callback(true, null)
            }

            result.onFailure { error ->
                callback(false, error.message)
            }
        }
    }
}