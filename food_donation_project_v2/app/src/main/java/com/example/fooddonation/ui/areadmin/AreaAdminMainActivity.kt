package com.example.fooddonation.ui.areadmin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddonation.data.model.DonationRequest
import com.example.fooddonation.databinding.ActivityAreaadminMainBinding
import com.example.fooddonation.ui.adapters.RequestAdapter
import com.example.fooddonation.viewmodel.RequestViewModel
import kotlinx.coroutines.launch

class AreaAdminMainActivity : AppCompatActivity(), RequestAdapter.OnDonateClick {
    private lateinit var binding: ActivityAreaadminMainBinding
    private val requestVM: RequestViewModel by viewModels()
    private lateinit var adapter: RequestAdapter
    private var userId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAreaadminMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        userId = intent.getIntExtra("USER_ID", 0)

        adapter = RequestAdapter(this)
        binding.rvRequests.layoutManager = LinearLayoutManager(this)
        binding.rvRequests.adapter = adapter

        binding.btnCreateRequest.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val desc = binding.etDesc.text.toString().trim()
            val loc = binding.etLocation.text.toString().trim()
            val qty = binding.etQty.text.toString().toIntOrNull() ?: 0
            if(title.isEmpty() || loc.isEmpty() || qty<=0) { Toast.makeText(this, "Fill fields", Toast.LENGTH_SHORT).show(); return@setOnClickListener }

            val req = DonationRequest(title = title, description = desc, location = loc, neededQuantity = qty, createdByAreaAdminId = userId)
            lifecycleScope.launch {
                requestVM.createRequest(req)
                Toast.makeText(this@AreaAdminMainActivity, "Request created", Toast.LENGTH_SHORT).show()
                loadRequests()
            }
        }

        loadRequests()
    }

    private fun loadRequests() {
        lifecycleScope.launch {
            val list = requestVM.allRequests()
            adapter.submitList(list)
        }
    }

    override fun onDonateClick(request: DonationRequest) {
        Toast.makeText(this, "Donate action is for donors", Toast.LENGTH_SHORT).show()
    }
}
