package com.example.mynotebook.Repository

import androidx.lifecycle.LiveData
import com.example.mynotebook.RoomDB.NoteEntity
import com.example.mynotebook.RoomDB.UserDao

class NoteRepository(private val noteDao: UserDao) {

    fun getNotes(): LiveData<List<NoteEntity>> {
        return noteDao.getNotes()
    }

    fun loadSingle(id:Int):LiveData<NoteEntity>{
        return noteDao.loadSingle(id)
    }

    fun sortByDate():LiveData<List<NoteEntity>>{
        return noteDao.getNotesSortedByCreationDate()
    }
    fun sortByTitle():LiveData<List<NoteEntity>>{
        return noteDao.getNotesSortedByTitle()
    }
    fun sortByModify():LiveData<List<NoteEntity>>{
        return noteDao.getNotesSortedByModificationDate()
    }

    suspend fun insert(note: NoteEntity) {
        noteDao.insert(note)
    }

    suspend fun delete(noteId: Int) {
        noteDao.delete(noteId)
    }

    suspend fun update(note: NoteEntity){
        noteDao.update(note)
    }

}