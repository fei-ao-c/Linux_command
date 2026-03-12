package com.example.linuxkaliapp.ui.kali

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.example.linuxkaliapp.databinding.DialogToolDetailBinding
import com.example.linuxkaliapp.model.KaliTool
import com.google.android.material.tabs.TabLayout
import org.json.JSONObject

class ToolDetailDialogFragment : DialogFragment() {

    private var _binding: DialogToolDetailBinding? = null
    private val binding get() = _binding!!

    private var tool: KaliTool? = null

    companion object {
        private const val ARG_TOOL = "tool"

        fun newInstance(tool: KaliTool): ToolDetailDialogFragment {
            return ToolDetailDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TOOL, serializeTool(tool))
                }
            }
        }

        private fun serializeTool(tool: KaliTool): String {
            val json = JSONObject().apply {
                put("name", tool.name)
                put("description", tool.description)
                put("category", tool.category)
                put("usage", tool.usage)
                put("examples", tool.examples.joinToString("\n"))
                put("tutorial", tool.tutorial)
            }
            return json.toString()
        }

        private fun deserializeTool(data: String): KaliTool {
            val json = JSONObject(data)
            return KaliTool(
                name = json.optString("name", ""),
                description = json.optString("description", ""),
                category = json.optString("category", ""),
                usage = json.optString("usage", ""),
                examples = json.optString("examples", "").split("\n").filter { it.isNotEmpty() },
                tutorial = json.optString("tutorial", "")
            )
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogToolDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.getString(ARG_TOOL)?.let { data ->
            tool = deserializeTool(data)
            tool?.let { setupView(it) }
        }

        binding.closeButton.setOnClickListener {
            dismiss()
        }

        setupTabs()
    }

    private fun setupView(tool: KaliTool) {
        binding.toolName.text = tool.name
        binding.toolCategory.text = tool.category
    }

    private fun setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> showDescription()
                    1 -> showUsage()
                    2 -> showTutorial()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        showDescription()
    }

    private fun showDescription() {
        tool?.let {
            binding.contentText.text = it.description
        }
    }

    private fun showUsage() {
        tool?.let {
            val content = buildString {
                append("用法: ${it.usage}\n\n")
                append("示例:\n")
                it.examples.forEachIndexed { index, example ->
                    append("${index + 1}. $example\n")
                }
            }
            binding.contentText.text = content
        }
    }

    private fun showTutorial() {
        tool?.let {
            binding.contentText.text = it.tutorial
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
