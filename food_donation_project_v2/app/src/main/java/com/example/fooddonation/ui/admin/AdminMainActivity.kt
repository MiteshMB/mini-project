package com.example.fooddonation.ui.admin

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.fooddonation.databinding.ActivityAdminMainBinding
import com.example.fooddonation.viewmodel.DonationViewModel
import com.example.fooddonation.viewmodel.RequestViewModel
import kotlinx.coroutines.launch

class AdminMainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminMainBinding
    private val donationVM: DonationViewModel by viewModels()
    private val requestVM: RequestViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadStats()
    }

    private fun loadStats() {
        lifecycleScope.launch {
            val total = donationVM.totalDonated()
            val requests = requestVM.allRequests()
            val reqCount = requests.size
            binding.tvTotalDonated.text = "Total donated units: $total"
            binding.tvRequestsCount.text = "Total requests: $reqCount"
        }
    }
}
