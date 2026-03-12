package com.example.linuxkaliapp.ui.linux

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.linuxkaliapp.R
import com.example.linuxkaliapp.data.LinuxCommandsData
import com.example.linuxkaliapp.databinding.FragmentLinuxCommandsBinding
import com.example.linuxkaliapp.model.LinuxCommand

class LinuxCommandsFragment : Fragment() {

    private var _binding: FragmentLinuxCommandsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: LinuxCommandsAdapter
    private var allCommands: List<LinuxCommand> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        try {
            _binding = FragmentLinuxCommandsBinding.inflate(inflater, container, false)
            return binding.root
        } catch (e: Exception) {
            Log.e("LinuxCommands", "Error: ${e.message}", e)
            return View(context)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {
            setupRecyclerView()
            setupCategorySpinner()
            setupSearch()

            loadCommands()
        } catch (e: Exception) {
            Log.e("LinuxCommands", "Error: ${e.message}", e)
        }
    }

    private fun setupRecyclerView() {
        adapter = LinuxCommandsAdapter { command ->
            // 点击显示详情
            showCommandDetail(command)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupCategorySpinner() {
        val categories = LinuxCommandsData.getCategories()
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.categorySpinner.adapter = spinnerAdapter

        binding.categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                filterCommands(position)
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
                searchCommands(newText ?: "")
                return true
            }
        })
    }

    private fun loadCommands() {
        allCommands = LinuxCommandsData.getAllCommands()
        adapter.submitList(allCommands)
    }

    private fun filterCommands(categoryPosition: Int) {
        val categories = LinuxCommandsData.getCategories()
        val selectedCategory = categories[categoryPosition]

        val filteredList = if (selectedCategory == "全部") {
            allCommands
        } else {
            allCommands.filter { it.category == selectedCategory }
        }

        adapter.submitList(filteredList)
    }

    private fun searchCommands(query: String) {
        val filteredList = allCommands.filter { command ->
            command.name.contains(query, ignoreCase = true) ||
                    command.description.contains(query, ignoreCase = true) ||
                    command.syntax.contains(query, ignoreCase = true)
        }
        adapter.submitList(filteredList)
    }

    private fun showCommandDetail(command: LinuxCommand) {
        val dialog = CommandDetailDialogFragment.newInstance(command)
        dialog.show(childFragmentManager, "command_detail")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
