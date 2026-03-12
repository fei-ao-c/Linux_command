package com.example.linuxkaliapp.ui.records

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.example.linuxkaliapp.databinding.DialogRecordEditBinding
import com.example.linuxkaliapp.model.Record

class RecordEditDialogFragment : DialogFragment() {

    private var _binding: DialogRecordEditBinding? = null
    private val binding get() = _binding!!

    private var onSaveListener: ((String, String) -> Unit)? = null

    companion object {
        private const val ARG_TITLE = "title"
        private const val ARG_CONTENT = "content"

        fun newInstance(record: Record?): RecordEditDialogFragment {
            return RecordEditDialogFragment().apply {
                arguments = Bundle().apply {
                    record?.let {
                        putString(ARG_TITLE, it.title)
                        putString(ARG_CONTENT, it.content)
                    }
                }
            }
        }
    }

    fun setOnSaveListener(listener: (String, String) -> Unit) {
        onSaveListener = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogRecordEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 填充已有数据
        arguments?.getString(ARG_TITLE)?.let { binding.titleEdit.setText(it) }
        arguments?.getString(ARG_CONTENT)?.let { binding.contentEdit.setText(it) }

        binding.saveButton.setOnClickListener {
            val title = binding.titleEdit.text.toString().trim()
            val content = binding.contentEdit.text.toString().trim()

            if (title.isEmpty()) {
                binding.titleEdit.error = "标题不能为空"
                return@setOnClickListener
            }

            onSaveListener?.invoke(title, content)
            dismiss()
        }

        binding.cancelButton.setOnClickListener {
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
