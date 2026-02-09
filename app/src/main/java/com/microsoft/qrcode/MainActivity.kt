package com.microsoft.qrcode

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {
    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var passwordLayout: TextInputLayout
    private lateinit var loginButton: Button
    private lateinit var createAccountButton: Button
    private lateinit var forgotPasswordText: TextView
    private var isPasswordVisible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initViews()
        setupListeners()
    }
    private fun initViews() {
        emailEditText           = findViewById(R.id.emailEditText)
        passwordEditText        = findViewById(R.id.passwordEditText)
        passwordLayout          = findViewById(R.id.passwordLayout)
        loginButton             = findViewById(R.id.loginButton)
        createAccountButton     = findViewById(R.id.createAccountButton)
        forgotPasswordText      = findViewById(R.id.forgotPasswordText)
    }
    private fun setupListeners() {
        // Password visibility toggle (ICON INSIDE FIELD)
        passwordLayout.setEndIconOnClickListener {
            isPasswordVisible = !isPasswordVisible
            togglePasswordVisibility()
        }
        // Login button
        loginButton.setOnClickListener {
            // TODO: Validate input & login
            startActivity(Intent(this, DashboardActivity::class.java))
        }
        // Forgot password
        forgotPasswordText.setOnClickListener {
            // TODO: Handle forgot password
        }
        // Create account
        createAccountButton.setOnClickListener {
            // TODO: Navigate to signup
        }
    }
    private fun togglePasswordVisibility() {
        if (isPasswordVisible) {
            // Hide password
            passwordEditText.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            passwordLayout.setEndIconDrawable(R.drawable.ic_visibility_off)
        } else {
            // Show password
            passwordEditText.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            passwordLayout.setEndIconDrawable(R.drawable.ic_visibility_on)
        }
        passwordEditText.setSelection(passwordEditText.text?.length ?: 0)
    }
}
