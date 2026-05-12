package com.siridhanyahub.presentation.ai

import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.siridhanyahub.R
import com.siridhanyahub.databinding.ItemChatMessageBinding

class ChatAdapter : ListAdapter<ChatMessage, ChatAdapter.ChatViewHolder>(DiffCallback) {

    class ChatViewHolder(private val binding: ItemChatMessageBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(message: ChatMessage) {
            binding.messageText.text = message.content
            val context = binding.root.context
            
            if (message.isUser) {
                binding.messageContainer.gravity = Gravity.END
                binding.messageText.background = ContextCompat.getDrawable(context, R.drawable.bg_chat_bubble_user)
                binding.messageText.setTextColor(ContextCompat.getColor(context, R.color.md_theme_onPrimary))
            } else {
                binding.messageContainer.gravity = Gravity.START
                binding.messageText.background = ContextCompat.getDrawable(context, R.drawable.bg_chat_bubble_ai)
                binding.messageText.setTextColor(ContextCompat.getColor(context, R.color.md_theme_onSurface))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        return ChatViewHolder(
            ItemChatMessageBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object DiffCallback : DiffUtil.ItemCallback<ChatMessage>() {
        override fun areItemsTheSame(oldItem: ChatMessage, newItem: ChatMessage): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: ChatMessage, newItem: ChatMessage): Boolean {
            return oldItem.content == newItem.content
        }
    }
}
