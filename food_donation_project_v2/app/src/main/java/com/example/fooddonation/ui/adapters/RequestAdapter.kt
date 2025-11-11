package com.example.fooddonation.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddonation.R
import com.example.fooddonation.data.model.DonationRequest

class RequestAdapter(private val listener: OnDonateClick) : ListAdapter<DonationRequest, RequestAdapter.VH>(DIFF) {
    interface OnDonateClick { fun onDonateClick(request: DonationRequest) }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_request, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = getItem(position)
        holder.bind(r)
    }

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvLocation: TextView = itemView.findViewById(R.id.tvLocation)
        private val tvQty: TextView = itemView.findViewById(R.id.tvQty)
        private val btnDonate: Button = itemView.findViewById(R.id.btnDonate)

        fun bind(r: DonationRequest) {
            tvTitle.text = r.title
            tvLocation.text = r.location
            tvQty.text = "Needed: ${r.neededQuantity} | Donated: ${r.donatedQuantity}"
            btnDonate.setOnClickListener { listener.onDonateClick(r) }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<DonationRequest>() {
            override fun areItemsTheSame(oldItem: DonationRequest, newItem: DonationRequest) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: DonationRequest, newItem: DonationRequest) = oldItem == newItem
        }
    }
}
