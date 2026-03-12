package com.example.linuxkaliapp.ui.kali

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.linuxkaliapp.R
import com.example.linuxkaliapp.data.KaliToolsData
import com.example.linuxkaliapp.databinding.FragmentKaliToolsBinding
import com.example.linuxkaliapp.model.KaliTool

class KaliToolsFragment : Fragment() {

    private var _binding: FragmentKaliToolsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: KaliToolsAdapter
    private var allTools: List<KaliTool> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKaliToolsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupCategorySpinner()
        setupSearch()

        loadTools()
    }

    private fun setupRecyclerView() {
        adapter = KaliToolsAdapter { tool ->
            showToolDetail(tool)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupCategorySpinner() {
        val categories = KaliToolsData.getCategories()
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.categorySpinner.adapter = spinnerAdapter

        binding.categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                filterTools(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                searchTools(newText ?: "")
                return true
            }
        })
    }

    private fun loadTools() {
        allTools = KaliToolsData.getAllTools()
        adapter.submitList(allTools)
    }

    private fun filterTools(categoryPosition: Int) {
        val categories = KaliToolsData.getCategories()
        val selectedCategory = categories[categoryPosition]

        val filteredList = if (selectedCategory == "全部") {
            allTools
        } else {
            allTools.filter { it.category == selectedCategory }
        }

        adapter.submitList(filteredList)
    }

    private fun searchTools(query: String) {
        val filteredList = allTools.filter { tool ->
            tool.name.contains(query, ignoreCase = true) ||
                    tool.description.contains(query, ignoreCase = true) ||
                    tool.category.contains(query, ignoreCase = true)
        }
        adapter.submitList(filteredList)
    }

    private fun showToolDetail(tool: KaliTool) {
        val dialog = ToolDetailDialogFragment.newInstance(tool)
        dialog.show(childFragmentManager, "tool_detail")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
