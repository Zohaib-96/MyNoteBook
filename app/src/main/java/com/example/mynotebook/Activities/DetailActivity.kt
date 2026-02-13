package com.example.mynotebook.Activities

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mynotebook.R
import com.example.mynotebook.Repository.NoteRepository
import com.example.mynotebook.RoomDB.NoteDatabase
import com.example.mynotebook.RoomDB.NoteEntity
import com.example.mynotebook.ViewModel.NoteViewModel
import com.example.mynotebook.ViewModel.NoteViewModelFactory
import com.example.mynotebook.databinding.ActivityDetailBinding
import java.util.Date

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var noteViewModel: NoteViewModel
    private lateinit var originalTitle: String
    private lateinit var originalDescription: String

    // private var originalNote:NoteEntity? = null
    private var noteId: Int = 0
    private lateinit var createdDate: Date
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // get ID of note from Adapter
        noteId = intent.getIntExtra("NOTE_ID", 0)

        // Set ActionBar backButton And Title
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = getString(R.string.notebook)
        binding.toolbar.setNavigationIcon(R.drawable.baseline_arrow_back_24)

        // Initialize ViewModel
        val noteDao = NoteDatabase.getDatabase(this).noteDao()
        val repository = NoteRepository(noteDao)
        val factory = NoteViewModelFactory(repository)
        noteViewModel = ViewModelProvider(this@DetailActivity, factory)[NoteViewModel::class.java]


        noteViewModel.getNoteById(noteId).observe(this) { note ->
            createdDate = note.creationDate!!

            binding.setNoteTitle.setText(note.noteTitle)
            binding.setNoteDescription.setText(note.noteDescription)

            originalTitle = note.noteTitle.toString()
            originalDescription = note.noteDescription.toString()
        }

        // On back Press
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                updateNoteIfChanged()
                finish()
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)

        binding.toolbar.setNavigationOnClickListener {
            updateNoteIfChanged()
            finish()
        }

        /* binding.btnUndo.setOnClickListener {
             binding.setNoteTitle.setText(originalNote?.noteTitle)
             binding.setNoteDescription.setText(originalNote?.noteDescription)
         }

         binding.setNoteTitle.addTextChangedListener { showUndoButton() }
         binding.setNoteDescription.addTextChangedListener { showUndoButton() }*/
    }

    /*private fun showUndoButton() {
        binding.btnUndo.visibility = View.VISIBLE
    }*/

    private fun updateNoteIfChanged() {
        val currentTitle = binding.setNoteTitle.text.toString()
        val currentDescription = binding.setNoteDescription.text.toString()
        if (currentTitle != originalTitle || currentDescription != originalDescription) {

            noteViewModel.update(
                NoteEntity(
                    id = noteId,
                    noteTitle = currentTitle,
                    noteDescription = currentDescription,
                    creationDate = createdDate,
                    modificationDate = Date()
                )
            )
        }
    }
}