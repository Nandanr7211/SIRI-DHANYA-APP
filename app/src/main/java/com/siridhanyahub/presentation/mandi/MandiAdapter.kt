package com.siridhanyahub.presentation.mandi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.siridhanyahub.databinding.ItemMandiPriceBinding
import com.siridhanyahub.domain.model.MandiPrice

class MandiAdapter : ListAdapter<MandiPrice, MandiAdapter.MandiViewHolder>(MandiDiffCallback) {

    class MandiViewHolder(private val binding: ItemMandiPriceBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(mandiPrice: MandiPrice) {
            binding.milletName.text = mandiPrice.milletName
            binding.marketLocation.text = mandiPrice.city
            binding.priceText.text = "₹ ${mandiPrice.price.toInt()}"
            binding.trendText.text = if (mandiPrice.trend == "up") "↑" else if (mandiPrice.trend == "down") "↓" else "—"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MandiViewHolder {
        val binding = ItemMandiPriceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MandiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MandiViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object MandiDiffCallback : DiffUtil.ItemCallback<MandiPrice>() {
        override fun areItemsTheSame(oldItem: MandiPrice, newItem: MandiPrice) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: MandiPrice, newItem: MandiPrice) = oldItem == newItem
    }
}
