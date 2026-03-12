package com.example.linuxkaliapp.ui.records

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.linuxkaliapp.MyApplication
import com.example.linuxkaliapp.R
import com.example.linuxkaliapp.databinding.FragmentRecordsBinding
import com.example.linuxkaliapp.model.Record
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class RecordsFragment : Fragment() {

    private var _binding: FragmentRecordsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: RecordsAdapter
    private lateinit var repository: com.example.linuxkaliapp.data.RecordRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecordsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repository = (requireActivity().application as MyApplication).repository

        setupRecyclerView()
        setupFab()
        setupSearch()
        loadRecords()
    }

    private fun setupRecyclerView() {
        adapter = RecordsAdapter(
            onItemClick = { record ->
                showEditDialog(record)
            },
            onDeleteClick = { record ->
                showDeleteConfirmation(record)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAdd.setOnClickListener {
            showAddDialog()
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    loadRecords()
                } else {
                    searchRecords(newText)
                }
                return true
            }
        })
    }

    private fun loadRecords() {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.allRecords.collectLatest { records ->
                adapter.submitList(records)
                updateEmptyState(records.isEmpty())
            }
        }
    }

    private fun searchRecords(query: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.searchRecords(query).collectLatest { records ->
                adapter.submitList(records)
                updateEmptyState(records.isEmpty())
            }
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            binding.emptyView.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.emptyView.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

    private fun showAddDialog() {
        val dialog = RecordEditDialogFragment.newInstance(null)
        dialog.setOnSaveListener { title, content ->
            saveRecord(title, content)
        }
        dialog.show(childFragmentManager, "add_record")
    }

    private fun showEditDialog(record: Record) {
        val dialog = RecordEditDialogFragment.newInstance(record)
        dialog.setOnSaveListener { title, content ->
            updateRecord(record, title, content)
        }
        dialog.show(childFragmentManager, "edit_record")
    }

    private fun showDeleteConfirmation(record: Record) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.delete_record)
            .setMessage("确定要删除这条记录吗？")
            .setPositiveButton("删除") { _, _ ->
                deleteRecord(record)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun saveRecord(title: String, content: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            val record = Record(title = title, content = content)
            repository.insert(record)
        }
    }

    private fun updateRecord(record: Record, title: String, content: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            val updatedRecord = record.copy(
                title = title,
                content = content,
                updatedAt = System.currentTimeMillis()
            )
            repository.update(updatedRecord)
        }
    }

    private fun deleteRecord(record: Record) {
        viewLifecycleOwner.lifecycleScope.launch {
            repository.delete(record)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
