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

        val ivFingerprint = findViewById<android.widget.ImageView>(R.id.ivFingerprint)
        val includeFingerprintDialog = findViewById<android.view.View>(R.id.includeFingerprintDialog)
        
        // SinceflFingerprintContainer is the root of the include, we can use includeFingerprintDialog directly
        val flFingerprintContainer = includeFingerprintDialog
        val ivFingerprintCircle = includeFingerprintDialog.findViewById<android.widget.ImageView>(R.id.ivFingerprintCircle)
        val tvUsePin = includeFingerprintDialog.findViewById<android.widget.TextView>(R.id.tvUsePin)

        ivFingerprint.setOnClickListener {
            includeFingerprintDialog.visibility = android.view.View.VISIBLE
        }

        flFingerprintContainer?.setOnClickListener {
            includeFingerprintDialog.visibility = android.view.View.GONE
        }

        tvUsePin?.setOnClickListener {
            includeFingerprintDialog.visibility = android.view.View.GONE
        }

        ivFingerprintCircle?.setOnClickListener {
            navigateToHomeWithLoading()
        }

        bottomBar.setOnClickListener {
            // Hide Keyboard
            val imm = getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
            
            navigateToHomeWithLoading()
        }
    }

    private fun navigateToHomeWithLoading() {
        val includeFingerprintDialog = findViewById<android.view.View>(R.id.includeFingerprintDialog)
        includeFingerprintDialog.visibility = android.view.View.GONE

        // Show Loading
        val overlay = findViewById<android.widget.FrameLayout>(R.id.flLoadingOverlay)
        val card = findViewById<androidx.cardview.widget.CardView>(R.id.cvLoadingCard)
        
        overlay.visibility = android.view.View.VISIBLE
        
        // Animate Card Up/Down
        val animator = android.animation.ObjectAnimator.ofFloat(card, "translationY", 0f, -20f, 0f)
        animator.duration = 1000
        animator.repeatCount = android.animation.ValueAnimator.INFINITE
        animator.start()
        
        // Delay 2 seconds
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            animator.cancel()
            // Navigate to HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() 
        }, 2000)
    }
}
