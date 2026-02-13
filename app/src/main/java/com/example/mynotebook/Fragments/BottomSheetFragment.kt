package com.example.mynotebook.Fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.example.mynotebook.RoomDB.NoteEntity
import com.example.mynotebook.ViewModel.NoteViewModel
import com.example.mynotebook.databinding.BottomSheetLayoutBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.util.Date

class BottomSheetFragment:  BottomSheetDialogFragment() {
    private lateinit var binding: BottomSheetLayoutBinding
    private val noteViewModel: NoteViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = BottomSheetLayoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSave.setOnClickListener {

            val title = binding.editTextTitle.text.toString()
            val description = binding.editTextNote.text.toString()

            val notes = NoteEntity(
                noteTitle = title,
                noteDescription = description,
                creationDate = Date(),
                modificationDate = Date()
            )
            noteViewModel.insert(notes)
            dismiss()
        }
    }
}