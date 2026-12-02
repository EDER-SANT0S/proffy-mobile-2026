package com.rafael.proffy.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.rafael.proffy.R
import com.rafael.proffy.controllers.LoginController
import com.rafael.proffy.databinding.ActivityLoginBinding
import com.rafael.proffy.model.AuthRepository
import com.rafael.proffy.ui.forgotPassword.ForgotPasswordActivity
import com.rafael.proffy.ui.register.RegisterStepOneActivity
import com.rafael.proffy.ui.teacherList.TeacherListActivity
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        val view = binding.root
        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonRegister = binding.buttonRegister
        val buttonLogin = binding.buttonLogin
        val textEditEmail = binding.textInputEditEmail
        val textEditPassword = binding.textInputEditPassword

        buttonRegister.setOnClickListener {
            handleRegister()
        }

        buttonLogin.setOnClickListener {
            val email = textEditEmail.text.toString()
            val password = textEditPassword.text.toString()
            handleLogin(email, password)
        }

        buttonRegister.setOnClickListener {
            handleRegister()
        }

        binding.buttonForgot.setOnClickListener {
            handleForgotPassword()
        }
    }

    private fun handleRegister() {
        val intent = Intent(this, RegisterStepOneActivity::class.java)
        startActivity(intent)
    }

    private fun handleLogin(email: String, password: String) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://1cbd-200-198-19-154.ngrok-free.app")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val repository = AuthRepository (retrofit)
        val prefs = getSharedPreferences("auth", MODE_PRIVATE)
        val controller = LoginController(repository, sharedPreferences = prefs)

        controller.login(email, password) { success, message ->
            runOnUiThread {
                if (success) {
                    startActivity(Intent( this, TeacherListActivity::class.java))
                    finish()
                } else {
                    Toast.makeText( this, message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun handleForgotPassword() {
        val intent = Intent(this, ForgotPasswordActivity::class.java)
        startActivity(intent)
    }
}
