package com.example.linuxkaliapp.ui.linux

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.linuxkaliapp.databinding.ItemLinuxCommandBinding
import com.example.linuxkaliapp.model.LinuxCommand

class LinuxCommandsAdapter(
    private val onItemClick: (LinuxCommand) -> Unit
) : ListAdapter<LinuxCommand, LinuxCommandsAdapter.ViewHolder>(CommandDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLinuxCommandBinding.inflate(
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
        private val binding: ItemLinuxCommandBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(command: LinuxCommand) {
            binding.commandName.text = command.name
            binding.commandDescription.text = command.description
            binding.commandCategory.text = command.category
        }
    }

    class CommandDiffCallback : DiffUtil.ItemCallback<LinuxCommand>() {
        override fun areItemsTheSame(oldItem: LinuxCommand, newItem: LinuxCommand): Boolean {
            return oldItem.name == newItem.name
        }

        override fun areContentsTheSame(oldItem: LinuxCommand, newItem: LinuxCommand): Boolean {
            return oldItem == newItem
        }
    }
}
