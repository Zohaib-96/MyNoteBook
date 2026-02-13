package com.example.mynotebook.RoomDB

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "note_table")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val noteTitle:String?,
    val noteDescription:String?,
    val creationDate: Date?,
    val modificationDate: Date?
)
