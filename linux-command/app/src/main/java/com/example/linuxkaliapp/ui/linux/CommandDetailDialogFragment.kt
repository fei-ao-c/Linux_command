package com.example.linuxkaliapp.ui.linux

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.example.linuxkaliapp.databinding.DialogCommandDetailBinding
import com.example.linuxkaliapp.model.LinuxCommand
import org.json.JSONObject

class CommandDetailDialogFragment : DialogFragment() {

    private var _binding: DialogCommandDetailBinding? = null
    private val binding get() = _binding!!

    companion object {
        private const val ARG_COMMAND = "command"

        fun newInstance(command: LinuxCommand): CommandDetailDialogFragment {
            return CommandDetailDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_COMMAND, serializeCommand(command))
                }
            }
        }

        private fun serializeCommand(command: LinuxCommand): String {
            val json = JSONObject().apply {
                put("name", command.name)
                put("description", command.description)
                put("syntax", command.syntax)
                put("example", command.example)
                put("category", command.category)
                put("usage", command.usage)
                put("tutorial", command.tutorial)
            }
            return json.toString()
        }

        private fun deserializeCommand(data: String): LinuxCommand {
            val json = JSONObject(data)
            return LinuxCommand(
                name = json.optString("name", ""),
                description = json.optString("description", ""),
                syntax = json.optString("syntax", ""),
                example = json.optString("example", ""),
                category = json.optString("category", ""),
                usage = json.optString("usage", ""),
                tutorial = json.optString("tutorial", "")
            )
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogCommandDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.getString(ARG_COMMAND)?.let { data ->
            val command = deserializeCommand(data)
            displayCommand(command)
        }

        binding.closeButton.setOnClickListener {
            dismiss()
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.window?.requestFeature(Window.FEATURE_NO_TITLE)
        return dialog
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun displayCommand(command: LinuxCommand) {
        binding.commandName.text = command.name
        binding.commandCategory.text = command.category
        binding.commandDescription.text = command.description
        binding.commandSyntax.text = command.syntax
        binding.commandExample.text = command.example

        // 显示完整教程
        if (command.tutorial.isNotEmpty()) {
            binding.commandTutorial.visibility = View.VISIBLE
            binding.commandTutorial.text = command.tutorial
        } else {
            binding.commandTutorial.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
