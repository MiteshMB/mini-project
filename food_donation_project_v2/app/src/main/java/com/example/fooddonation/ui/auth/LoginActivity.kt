package com.example.fooddonation.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.fooddonation.databinding.ActivityLoginBinding
import com.example.fooddonation.ui.admin.AdminMainActivity
import com.example.fooddonation.ui.areadmin.AreaAdminMainActivity
import com.example.fooddonation.ui.donor.DonorMainActivity
import com.example.fooddonation.util.Constants
import com.example.fooddonation.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val authVM: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Fill email & password", Toast.LENGTH_SHORT).show(); return@setOnClickListener
            }
            lifecycleScope.launch {
                val user = authVM.login(email, pass)
                if (user == null) {
                    Toast.makeText(this@LoginActivity, "Invalid credentials", Toast.LENGTH_SHORT).show()
                } else {
                    when (user.role) {
                        Constants.ROLE_DONOR -> startActivity(Intent(this@LoginActivity, DonorMainActivity::class.java).apply { putExtra("USER_ID", user.id) })
                        Constants.ROLE_AREA_ADMIN -> startActivity(Intent(this@LoginActivity, AreaAdminMainActivity::class.java).apply { putExtra("USER_ID", user.id) })
                        Constants.ROLE_ADMIN -> startActivity(Intent(this@LoginActivity, AdminMainActivity::class.java).apply { putExtra("USER_ID", user.id) })
                    }
                    finish()
                }
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
