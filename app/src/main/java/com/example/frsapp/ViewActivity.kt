package com.example.frsapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.example.frsapp.adapter.PageAdapter
import com.example.frsapp.databinding.ActivityViewBinding
import com.example.frsapp.screens.FirstFragment
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        binding = ActivityViewBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initial()

    }

    private fun initial() {
            binding.viewPager.adapter = PageAdapter(this)
            binding.tabLayout.tabIconTint = null
            TabLayoutMediator(binding.tabLayout, binding.viewPager) {
                    tab, pos ->
                when(pos) {
                    0 -> {
                        tab.setIcon(R.drawable.baseline_person_24)

                    }

                    1 -> {
                        tab.setIcon(R.drawable.baseline_home_24)
                        tab.icon?.alpha = 120

                    }

                    2 -> {
                        tab.setIcon(R.drawable.baseline_info)
                        tab.icon?.alpha = 120

                    }
                }
            }.attach()

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener{
            override fun onTabSelected(tab: TabLayout.Tab) {
                tab.icon?.alpha = 250
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
                tab.icon?.alpha = 120
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }

        })
    }
}