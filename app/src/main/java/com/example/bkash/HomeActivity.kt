package com.example.bkash

import android.animation.ObjectAnimator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    private var isBalanceShown = false
    private var isGridExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Balance Logic
        val tvBalance = findViewById<TextView>(R.id.tvBalance)
        val flBalance = findViewById<View>(R.id.flBalance)
        
        flBalance.setOnClickListener {
            if (!isBalanceShown) {
                // Animate reveal
                tvBalance.text = "৳ 5,000.00"
                
                // Optional: Zoom in animation
                ObjectAnimator.ofFloat(tvBalance, "scaleX", 0.5f, 1f).setDuration(300).start()
                ObjectAnimator.ofFloat(tvBalance, "scaleY", 0.5f, 1f).setDuration(300).start()
                
                isBalanceShown = true
                
                // Auto hide
                Handler(Looper.getMainLooper()).postDelayed({
                    if (!isDestroyed) {
                        tvBalance.text = "Tap for Balance"
                        isBalanceShown = false
                    }
                }, 5000)
            }
        }

        // Grid Expansion Logic
        val tvSeeMore = findViewById<TextView>(R.id.tvSeeMore)
        val glServicesExpanded = findViewById<GridLayout>(R.id.glServicesExpanded)

        tvSeeMore.setOnClickListener {
            if (!isGridExpanded) {
                // Expand
                glServicesExpanded.visibility = View.VISIBLE
                tvSeeMore.text = "Close"
                tvSeeMore.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_up, 0)
                isGridExpanded = true
            } else {
                // Collapse
                glServicesExpanded.visibility = View.GONE
                tvSeeMore.text = "See More"
                tvSeeMore.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0)
                isGridExpanded = false
            }
        }
        
        setupGridItems()
    }

    private fun setupGridItems() {
        // Row 1
        setupItem(R.id.srvSendMoney, "Send Money", R.drawable.send_money)
        setupItem(R.id.srvRecharge, "Mobile Recharge", R.drawable.recharge)
        setupItem(R.id.srvCashOut, "Cash Out", R.drawable.cashout)
        setupItem(R.id.srvPayment, "Make Payment", R.drawable.payment)

        // Row 2
        setupItem(R.id.srvAddMoney, "Add Money", R.drawable.add_money)
        setupItem(R.id.srvPayBill, "Pay Bill", R.drawable.pay_bill)
        setupItem(R.id.srvSavings, "Savings", R.drawable.savings)
        setupItem(R.id.srvLoan, "Loan", R.drawable.loan)

        // Expanded Row 3
        setupItem(R.id.srvInsurance, "Insurance", R.drawable.insurance)
        setupItem(R.id.srvBank, "bKash to Bank", R.drawable.bkash_to_bank)
        setupItem(R.id.srvEdu, "Education Fee", R.drawable.education_fee)
        setupItem(R.id.srvMicro, "Microfinance", R.drawable.micro_finance)

        // Expanded Row 4
        setupItem(R.id.srvToll, "Bundle", R.drawable.bundle)
        setupItem(R.id.srvRequestMoney, "Request Money", R.drawable.request_money)
        setupItem(R.id.srvRemit, "Remittance", R.drawable.remittance)
        setupItem(R.id.srvDonation, "Donation", R.drawable.donation)
    }

    private fun setupItem(viewId: Int, name: String, iconId: Int, applyTint: Boolean = false) {
        val view = findViewById<View>(viewId)
        val tvName = view.findViewById<TextView>(R.id.tvServiceName)
        val ivIcon = view.findViewById<android.widget.ImageView>(R.id.ivServiceIcon)
        
        tvName.text = name
        ivIcon.setImageResource(iconId)
        
        if (applyTint) {
            ivIcon.setColorFilter(getColor(R.color.bkash_pink))
        } else {
            ivIcon.clearColorFilter()
            ivIcon.imageTintList = null
        }
    }
}
