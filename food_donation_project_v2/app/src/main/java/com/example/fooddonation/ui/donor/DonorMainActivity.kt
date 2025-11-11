package com.example.fooddonation.ui.donor

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddonation.data.model.Donation
import com.example.fooddonation.data.model.DonationRequest
import com.example.fooddonation.databinding.ActivityDonorMainBinding
import com.example.fooddonation.databinding.DialogDonateBinding
import com.example.fooddonation.ui.adapters.RequestAdapter
import com.example.fooddonation.viewmodel.DonationViewModel
import com.example.fooddonation.viewmodel.RequestViewModel
import kotlinx.coroutines.launch

class DonorMainActivity : AppCompatActivity(), RequestAdapter.OnDonateClick {
    private lateinit var binding: ActivityDonorMainBinding
    private val requestVM: RequestViewModel by viewModels()
    private val donationVM: DonationViewModel by viewModels()
    private lateinit var adapter: RequestAdapter
    private var userId = 0
    private var currentPickingRequestId: Int = 0
    private var pickedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            pickedImageUri = data?.data
            // show thumbnail in dialog if present
            val iv = findViewById<ImageView>(com.example.fooddonation.R.id.dialogImagePreview)
            iv?.setImageURI(pickedImageUri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDonorMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        userId = intent.getIntExtra("USER_ID", 0)

        adapter = RequestAdapter(this)
        binding.rvRequests.layoutManager = LinearLayoutManager(this)
        binding.rvRequests.adapter = adapter

        loadRequests()
    }

    private fun loadRequests() {
        lifecycleScope.launch {
            val list = requestVM.allRequests()
            adapter.submitList(list)
        }
    }

    override fun onDonateClick(request: DonationRequest) {
        // Open dialog to enter quantity and optionally pick an image
        currentPickingRequestId = request.id
        pickedImageUri = null
        val dialogBinding = DialogDonateBinding.inflate(LayoutInflater.from(this))
        val dialog = AlertDialog.Builder(this)
            .setTitle("Donate to: ${request.title}")
            .setView(dialogBinding.root)
            .setPositiveButton("Donate") { _, _ ->
                val qtyStr = dialogBinding.etQuantity.text.toString()
                val qty = qtyStr.toIntOrNull() ?: 0
                val note = dialogBinding.etNote.text.toString().takeIf { it.isNotBlank() }
                if (qty <= 0) {
                    Toast.makeText(this, "Enter a valid quantity", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                lifecycleScope.launch {
                    val donation = Donation(donorId = userId, requestId = request.id, quantity = qty, note = note, imageUri = pickedImageUri?.toString())
                    donationVM.donate(donation)
                    val updated = request.copy(donatedQuantity = request.donatedQuantity + qty)
                    requestVM.updateRequest(updated)
                    Toast.makeText(this@DonorMainActivity, "Thank you for donating", Toast.LENGTH_SHORT).show()
                    loadRequests()
                }
            }
            .setNegativeButton("Cancel", null)
            .create()

        // image pick action
        dialogBinding.btnPickImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            pickImageLauncher.launch(intent)
        }

        dialog.show()
    }
}
