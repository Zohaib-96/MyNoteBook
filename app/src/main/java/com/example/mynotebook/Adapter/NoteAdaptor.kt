package com.example.mynotebook.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.mynotebook.Activities.DetailActivity
import com.example.mynotebook.Classes.NoteDiffCallback
import com.example.mynotebook.R
import com.example.mynotebook.RoomDB.NoteEntity
import com.example.mynotebook.databinding.NotesDisplayLayoutBinding
import java.util.Locale
class NoteAdaptor(private val context: Context, var noteList: List<NoteEntity>) :
    RecyclerView.Adapter<NoteAdaptor.NoteHolder>(), Filterable {
    private var originalNoteList: List<NoteEntity> = noteList

    private val colors = intArrayOf(
        R.color.color1,
        R.color.color2,
        R.color.color3,
        R.color.color4,
        R.color.color5,
        R.color.color6
    )

    inner class NoteHolder(val itemBinding: NotesDisplayLayoutBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        fun bind(list: NoteEntity) {
            itemBinding.setNoteTitle.text = list.noteTitle ?: ""
            itemBinding.setNoteDescription.text = list.noteDescription ?: ""

            itemBinding.noteCardView.setOnClickListener {
                val intent = Intent(context, DetailActivity::class.java)
                intent.putExtra("NOTE_ID", list.id)
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteHolder {
        val itemBinding =
            NotesDisplayLayoutBinding.inflate(LayoutInflater.from(context), parent, false)
        return NoteHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: NoteHolder, position: Int) {
        val notes = noteList[position]
        val colorResId = colors[position % colors.size]
        holder.itemBinding.noteCardView.setCardBackgroundColor(
            ContextCompat.getColor(
                holder.itemView.context,
                colorResId
            )
        )
        holder.bind(notes)
    }

    fun getNoteIdAtPosition(position: Int): NoteEntity {
        return noteList[position]
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateNote(newItems: List<NoteEntity>) {
        noteList = newItems
        originalNoteList = newItems
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = noteList.size

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(charSequence: CharSequence?): FilterResults {
                val filterResults = FilterResults()
                if (charSequence.isNullOrEmpty()) {
                    filterResults.values = originalNoteList
                } else {
                    val searchQuery = charSequence.toString().lowercase(Locale.ROOT)
                    val tempList = originalNoteList.filter {
                        it.noteTitle?.lowercase(Locale.ROOT)?.contains(searchQuery) == true ||
                                it.noteDescription?.lowercase(Locale.ROOT)?.contains(searchQuery) == true
                    }
                    filterResults.values = tempList
                }
                return filterResults
            }

            @SuppressLint("NotifyDataSetChanged")
            override fun publishResults(charSequence: CharSequence?, filterResults: FilterResults?) {
                noteList = filterResults?.values as List<NoteEntity>
                notifyDataSetChanged()
            }
        }
    }
}
