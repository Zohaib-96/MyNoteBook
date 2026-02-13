package com.example.mynotebook.Classes

import androidx.recyclerview.widget.DiffUtil
import com.example.mynotebook.RoomDB.NoteEntity

class NoteDiffCallback(
    private val oldList: List<NoteEntity>,
    private val newList: List<NoteEntity>
) : DiffUtil.Callback() {

    override fun getOldListSize(): Int {
        return oldList.size
    }

    override fun getNewListSize(): Int {
        return newList.size
    }

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
        return oldList[oldItemPosition].id == newList[newItemPosition].id
    }

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
        val oldItem = oldList[oldItemPosition]
        val newItem = newList[newItemPosition]
        return oldItem.noteTitle == newItem.noteTitle &&
                oldItem.noteDescription == newItem.noteDescription
    }
}
