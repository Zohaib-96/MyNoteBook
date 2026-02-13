package com.example.mynotebook.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotebook.Repository.NoteRepository
import com.example.mynotebook.RoomDB.NoteEntity
import kotlinx.coroutines.launch

class NoteViewModel(val repository: NoteRepository):ViewModel() {

    val allNotes: LiveData<List<NoteEntity>> = repository.getNotes()

    val sortByDate: LiveData<List<NoteEntity>> = repository.sortByDate()
    val sortByTitle: LiveData<List<NoteEntity>> = repository.sortByTitle()
    val sortByModify: LiveData<List<NoteEntity>> = repository.sortByModify()

    fun getNoteById(id: Int): LiveData<NoteEntity> {
        return repository.loadSingle(id)
    }

    fun insert(note: NoteEntity) = viewModelScope.launch {
        repository.insert(note)
    }

    fun update(note: NoteEntity) = viewModelScope.launch {
        repository.update(note)
    }

    fun delete(noteId: Int) = viewModelScope.launch {
        repository.delete(noteId)
    }
}