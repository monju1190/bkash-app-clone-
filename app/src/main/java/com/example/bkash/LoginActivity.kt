package com.example.bkash

import android.content.Intent
import android.os.Bundle
import android.widget.RelativeLayout
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etPin = findViewById<android.widget.EditText>(R.id.etPin)
        val etAccountNumber = findViewById<android.widget.EditText>(R.id.etAccountNumber)
        val bottomBar = findViewById<RelativeLayout>(R.id.rlBottomBar)
        
        // Initial State: Disabled
        bottomBar.isEnabled = false
        bottomBar.setBackgroundColor(getColor(R.color.bottom_bar_gray))

        etPin.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Check if PIN is exactly 4 digits
                if (s != null && s.length == 4) {
                    bottomBar.isEnabled = true
                    bottomBar.setBackgroundColor(getColor(R.color.bkash_pink))
                } else {
                    bottomBar.isEnabled = false
                    bottomBar.setBackgroundColor(getColor(R.color.bottom_bar_gray))
                }
            }

            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        bottomBar.setOnClickListener {
            // Navigate to HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}
