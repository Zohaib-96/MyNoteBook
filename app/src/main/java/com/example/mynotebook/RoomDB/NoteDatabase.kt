package com.example.mynotebook.RoomDB

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(entities = [NoteEntity::class], version = 1)
@TypeConverters(Converter::class)
abstract class NoteDatabase :RoomDatabase(){
    abstract fun noteDao(): UserDao

    companion object {
        private var INSTANCE: NoteDatabase? = null
        fun getDatabase(context: Context): NoteDatabase {
            if (INSTANCE == null) {
                synchronized(this) {
                    INSTANCE =
                        Room.databaseBuilder(context,NoteDatabase::class.java, "note_database")
                            .build()
                }
            }
            return INSTANCE!!
        }
    }

}