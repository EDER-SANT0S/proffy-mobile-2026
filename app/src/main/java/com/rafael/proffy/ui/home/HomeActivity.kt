package com.rafael.proffy.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.login.LoginActivity
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.cardStudy.setOnClickListener {
            val intent = Intent(this, TeacherListActivity::class.java)
            startActivity(intent)
        }

        binding.cardGiveClasses.setOnClickListener {
            Toast.makeText(
                this,
                "Funcionalidade 'Dar aulas' em desenvolvimento!",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}