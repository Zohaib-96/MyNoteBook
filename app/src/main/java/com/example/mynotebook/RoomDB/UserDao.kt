package com.example.mynotebook.RoomDB

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {

    @Insert
    suspend fun insert(note:NoteEntity)

    @Update
    suspend fun update(note: NoteEntity)

    @Query("DELETE FROM note_table WHERE id = :id")
    suspend fun delete(id:Int)

    @Query("select * from note_table")
    fun getNotes():LiveData<List<NoteEntity>>

    @Query("SELECT * FROM note_table WHERE id = :id")
    fun loadSingle(id:Int): LiveData<NoteEntity>

    @Query("SELECT * FROM note_table ORDER BY creationDate DESC")
    fun getNotesSortedByCreationDate(): LiveData<List<NoteEntity>>

    @Query("SELECT * FROM note_table ORDER BY noteTitle ASC")
    fun getNotesSortedByTitle(): LiveData<List<NoteEntity>>

    @Query("SELECT * FROM note_table ORDER BY modificationDate DESC")
    fun getNotesSortedByModificationDate(): LiveData<List<NoteEntity>>

}

