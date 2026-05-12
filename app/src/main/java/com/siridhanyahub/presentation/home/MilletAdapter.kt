package com.siridhanyahub.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.siridhanyahub.databinding.ItemMilletCardBinding
import com.siridhanyahub.domain.model.Millet

class MilletAdapter(private val onItemClick: (Millet) -> Unit) :
    ListAdapter<Millet, MilletAdapter.MilletViewHolder>(MilletDiffCallback) {

    class MilletViewHolder(private val binding: ItemMilletCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(millet: Millet, onItemClick: (Millet) -> Unit) {
            binding.milletName.text = millet.name
            binding.milletScientificName.text = millet.scientificName
            binding.root.setOnClickListener { onItemClick(millet) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MilletViewHolder {
        val binding = ItemMilletCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MilletViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MilletViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClick)
    }

    companion object MilletDiffCallback : DiffUtil.ItemCallback<Millet>() {
        override fun areItemsTheSame(oldItem: Millet, newItem: Millet) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Millet, newItem: Millet) = oldItem == newItem
    }
}
