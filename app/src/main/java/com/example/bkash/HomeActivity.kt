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
    private val sliderHandler = Handler(Looper.getMainLooper())
    private lateinit var sliderRunnable: Runnable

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
        val viewGradient = findViewById<View>(R.id.viewGradient)
        val llServicesContainer = findViewById<android.widget.LinearLayout>(R.id.llServicesContainer)

        tvSeeMore.setOnClickListener {
            // Animate layout changes on the parent to slide the button
            val parent = llServicesContainer.parent as android.view.ViewGroup
            val glServices = findViewById<GridLayout>(R.id.glServices)
            
            // Custom transition for smoother effect
            val transition = android.transition.AutoTransition()
            transition.duration = 300 
            transition.interpolator = android.view.animation.AccelerateDecelerateInterpolator()
            
            android.transition.TransitionManager.beginDelayedTransition(parent, transition)

            val params = glServices.layoutParams
            if (!isGridExpanded) {
                // Expand
                glServicesExpanded.visibility = View.VISIBLE
                viewGradient.visibility = View.GONE
                
                params.height = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
                glServices.layoutParams = params

                // Add padding for Close button
                val padding = (80 * resources.displayMetrics.density).toInt()
                llServicesContainer.setPadding(llServicesContainer.paddingLeft, llServicesContainer.paddingTop, llServicesContainer.paddingRight, padding)
                
                tvSeeMore.text = "Close"
                tvSeeMore.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_up, 0)
                isGridExpanded = true
            } else {
                // Collapse
                glServicesExpanded.visibility = View.GONE
                viewGradient.visibility = View.VISIBLE
                
                // Show 2 rows fully + half of 3rd row (approx 210dp)
                params.height = (210 * resources.displayMetrics.density).toInt()
                glServices.layoutParams = params

                // Reset padding
                val padding = (12 * resources.displayMetrics.density).toInt()
                llServicesContainer.setPadding(llServicesContainer.paddingLeft, llServicesContainer.paddingTop, llServicesContainer.paddingRight, padding)
                
                tvSeeMore.text = "See More"
                tvSeeMore.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0)
                isGridExpanded = false
            }
        }
        
        // Initial state: collapse the grid height to show partial row
        val glServices = findViewById<GridLayout>(R.id.glServices)
        val params = glServices.layoutParams
        params.height = (210 * resources.displayMetrics.density).toInt()
        glServices.layoutParams = params
        
        setupGridItems()
        setupSlider()
        setupSuggestions()
        setupQuickContacts()
        setupDrawer()
    }

    private fun setupQuickContacts() {
        setupContactItem(R.id.contact1, "0197725...", R.drawable.recharge)
        setupContactItem(R.id.contact2, "Dot Internet", R.drawable.ic_discover)
        setupContactItem(R.id.contact3, "Samia", R.drawable.send_money)
    }

    private fun setupContactItem(viewId: Int, name: String, iconId: Int) {
        val view = findViewById<View>(viewId)
        val tvName = view.findViewById<TextView>(R.id.tvContactName)
        val ivIcon = view.findViewById<android.widget.ImageView>(R.id.ivContactIcon)
        tvName.text = name
        ivIcon.setImageResource(iconId)
    }

    private fun setupDrawer() {
        val drawerLayout = findViewById<androidx.drawerlayout.widget.DrawerLayout>(R.id.drawerLayout)
        val ivMenu = findViewById<android.view.View>(R.id.ivMenu)

        ivMenu.setOnClickListener {
            drawerLayout.openDrawer(androidx.core.view.GravityCompat.END)
        }

        setupDrawerItem(R.id.menuHome, "Home", R.drawable.ic_home)
        setupDrawerItem(R.id.menuStatement, "Statements", R.drawable.ic_statements)
        setupDrawerItem(R.id.menuLimit, "Limit", R.drawable.ic_limit)
        setupDrawerItem(R.id.menuSupport, "Customer Service", R.drawable.ic_customer_service)
        setupDrawerItem(R.id.menuMap, "bKash Map", R.drawable.ic_map)
        setupDrawerItem(R.id.menuInfo, "Information Update", R.drawable.ic_info)
        setupDrawerItem(R.id.menuNominee, "Nominee Update", R.drawable.ic_nominee)
        setupDrawerItem(R.id.menuDiscover, "Discover bKash", R.drawable.ic_discover, true)
        setupDrawerItem(R.id.menuRefer, "Refer bKash App", R.drawable.ic_refer)
        setupDrawerItem(R.id.menuLogout, "Log out", R.drawable.ic_logout)
    }

    private fun setupDrawerItem(viewId: Int, title: String, iconId: Int, showBadge: Boolean = false) {
        val view = findViewById<android.view.View>(viewId)
        val tvTitle = view.findViewById<android.widget.TextView>(R.id.tvMenuTitle)
        val ivIcon = view.findViewById<android.widget.ImageView>(R.id.ivMenuIcon)
        val tvBadge = view.findViewById<android.widget.TextView>(R.id.tvBadge)

        tvTitle.text = title
        ivIcon.setImageResource(iconId)
        if (showBadge) {
            tvBadge.visibility = android.view.View.VISIBLE
        } else {
            tvBadge.visibility = android.view.View.GONE
        }
    }

    private fun setupSlider() {
        val viewPager = findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.vpOfferSlider)
        val tabLayout = findViewById<com.google.android.material.tabs.TabLayout>(R.id.tlSliderIndicator)
        
        val images = listOf(R.drawable.britti, R.drawable.hamza, R.drawable.dps)
        val adapter = SliderAdapter(images)
        viewPager.adapter = adapter

        // Link Dots
        com.google.android.material.tabs.TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()

        sliderRunnable = Runnable {
            var nextItem = viewPager.currentItem + 1
            if (nextItem >= adapter.itemCount) {
                nextItem = 0
            }
            viewPager.setCurrentItem(nextItem, true)
            sliderHandler.postDelayed(sliderRunnable, 3000)
        }
    }

    private fun setupSuggestions() {
        setupSuggestionItem(R.id.suggShareTrip, "ShareTrip", R.drawable.sharetrip)
        setupSuggestionItem(R.id.suggGamestar, "Gamestar", R.drawable.gamestar)
        setupSuggestionItem(R.id.suggShikho, "Shikho", R.drawable.shikho)
        setupSuggestionItem(R.id.suggQuizgiri, "Quizgiri", R.drawable.quizgiri)
        setupSuggestionItem(R.id.suggGozayaan, "GoZayaan", R.drawable.gozayaan)
    }

    private fun setupSuggestionItem(viewId: Int, name: String, iconId: Int) {
        val view = findViewById<View>(viewId)
        val tvName = view.findViewById<TextView>(R.id.tvSuggestionName)
        val ivIcon = view.findViewById<android.widget.ImageView>(R.id.ivSuggestionIcon)
        
        tvName.text = name
        ivIcon.setImageResource(iconId)
    }

    override fun onResume() {
        super.onResume()
        // Only start if initialized
        if (::sliderRunnable.isInitialized) {
             sliderHandler.removeCallbacks(sliderRunnable)
             sliderHandler.postDelayed(sliderRunnable, 3000)
        }
    }

    override fun onPause() {
        super.onPause()
        if (::sliderRunnable.isInitialized) {
            sliderHandler.removeCallbacks(sliderRunnable)
        }
    }

    private fun setupGridItems() {
        // ... (Rows 1-4 omitted for brevity, logic remains same) ...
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
        
        // Setup Quick Features (Vertical Cards)
        // Icons: myoffers.png, coupon.png, reward.png
        setupVerticalCard(R.id.cardMyOffers, "My Offers", R.drawable.myoffers, R.color.card_orange_pastel)
        setupVerticalCard(R.id.cardCoupons, "Coupons", R.drawable.coupon, R.color.card_teal_pastel)
        setupVerticalCard(R.id.cardRewards, "Rewards", R.drawable.reward, R.color.card_yellow_pastel)
    }

    private fun setupVerticalCard(viewId: Int, name: String, iconId: Int, colorRes: Int) {
        val view = findViewById<View>(viewId)
        val tvName = view.findViewById<TextView>(R.id.tvFeatureName)
        val ivIcon = view.findViewById<android.widget.ImageView>(R.id.ivFeatureIcon)
        val card = view as androidx.cardview.widget.CardView
        
        tvName.text = name
        ivIcon.setImageResource(iconId)
        ivIcon.clearColorFilter()
        ivIcon.imageTintList = null
        card.setCardBackgroundColor(getColor(colorRes))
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

    // Slider Adapter Class
    inner class SliderAdapter(private val images: List<Int>) : androidx.recyclerview.widget.RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {
        
        inner class SliderViewHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
            val imageView: android.widget.ImageView = itemView.findViewById(R.id.ivSliderImage)
        }

        override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): SliderViewHolder {
            val view = android.view.LayoutInflater.from(parent.context).inflate(R.layout.item_slider_image, parent, false)
            return SliderViewHolder(view)
        }

        override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
            holder.imageView.setImageResource(images[position])
        }

        override fun getItemCount(): Int = images.size
    }
}
