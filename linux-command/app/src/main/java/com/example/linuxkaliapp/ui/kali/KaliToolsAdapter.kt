package com.example.linuxkaliapp.ui.kali

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.linuxkaliapp.databinding.ItemKaliToolBinding
import com.example.linuxkaliapp.model.KaliTool

class KaliToolsAdapter(
    private val onItemClick: (KaliTool) -> Unit
) : ListAdapter<KaliTool, KaliToolsAdapter.ViewHolder>(ToolDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemKaliToolBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemKaliToolBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(tool: KaliTool) {
            binding.toolName.text = tool.name
            binding.toolDescription.text = tool.description
            binding.toolCategory.text = tool.category
        }
    }

    class ToolDiffCallback : DiffUtil.ItemCallback<KaliTool>() {
        override fun areItemsTheSame(oldItem: KaliTool, newItem: KaliTool): Boolean {
            return oldItem.name == newItem.name
        }

        override fun areContentsTheSame(oldItem: KaliTool, newItem: KaliTool): Boolean {
            return oldItem == newItem
        }
    }
}
