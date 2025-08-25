package com.pkm.onboardingscreen

import android.content.res.Resources
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.pkm.onboardingscreen.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: OnboardingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Data untuk onboarding
        val onboardingItems = listOf(
            OnboardingItem(
                imageRes = R.drawable.onboarding_1, // Glide akan handle ini
                title = "Cek Asupan Harian",
                desc = "Lihat berapa banyak kalori, gula, lemak, karbo, dan protein yang kamu konsumsi tiap hari"
            ),
            OnboardingItem(
                imageRes = R.drawable.onboarding_2,
                title = "Scan Makanan",
                desc = "Foto makanan kamu, biar AI kasih tahu nilai gizinya dalam hitungan detik"
            ),
            OnboardingItem(
                imageRes = R.drawable.onboarding_3,
                title = "Edukasi Kesehatan",
                desc = "Cari artikel, event, dan berita kesehatan yang menarik dan bermanfaat"
            )
        )

        // 2. Setup Adapter + ViewPager2
        adapter = OnboardingAdapter(this, onboardingItems)
        binding.viewPagerContent.adapter = adapter

        // 3. TabLayout (dot indicator)
        TabLayoutMediator(binding.tabLayoutDots, binding.viewPagerContent) { _, _ -> }.attach()

        val tabs = binding.tabLayoutDots.getChildAt(0) as LinearLayout
        for (i in 0 until tabs.childCount) {
            val tab = tabs.getChildAt(i)
            val params = tab.layoutParams as LinearLayout.LayoutParams
            params.width = 8.dpToPx()
            params.height = 8.dpToPx()
            params.marginStart = 6.dpToPx()
            params.marginEnd = 6.dpToPx()
            tab.layoutParams = params
        }
        binding.tabLayoutDots.requestLayout()

        // 4. Tombol Next
        binding.buttonNext.setOnClickListener {
            val currentItem = binding.viewPagerContent.currentItem
            if (currentItem < onboardingItems.lastIndex) {
                binding.viewPagerContent.currentItem = currentItem + 1
            } else {
                // pindah ke HomeActivity / LoginActivity
            }
        }
    }

    fun Int.dpToPx(): Int = (this * Resources.getSystem().displayMetrics.density).toInt()
}
