package com.example.mynotebook.Classes

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.mynotebook.Adapter.NoteAdaptor
import com.example.mynotebook.R
import com.example.mynotebook.ViewModel.NoteViewModel


class SwipeToDelete(
    private val viewModel: NoteViewModel,
    private val adapter: NoteAdaptor,
    context: Context
) : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {

    private val deleteIcon: Drawable = ContextCompat.getDrawable(context, R.drawable.baseline_delete_24)!!
    private val intrinsicWidth: Int = deleteIcon.intrinsicWidth
    private val intrinsicHeight: Int = deleteIcon.intrinsicHeight

    init {
        deleteIcon.setColorFilter(Color.RED, android.graphics.PorterDuff.Mode.SRC_IN)
    }

    override fun onMove(
        recyclerView: RecyclerView,
        viewHolder: RecyclerView.ViewHolder,
        target: RecyclerView.ViewHolder
    ): Boolean {
        return false
    }

    override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
        val position = viewHolder.adapterPosition
        if (position != RecyclerView.NO_POSITION) {
            val note = adapter.getNoteIdAtPosition(position)
           viewModel.delete(note.id)
            adapter.notifyItemRemoved(position)
        }
    }

    override fun onChildDraw(
        c: Canvas,
        recyclerView: RecyclerView,
        viewHolder: RecyclerView.ViewHolder,
        dX: Float,
        dY: Float,
        actionState: Int,
        isCurrentlyActive: Boolean
    ) {
        super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)

        if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE) {
            val itemView = viewHolder.itemView
            val iconTop = itemView.top + (itemView.height - intrinsicHeight) / 2
            val iconBottom = iconTop + intrinsicHeight

            if (dX > 0) {
                val iconLeft = itemView.left + 50
                val iconRight = iconLeft + intrinsicWidth
                deleteIcon.setBounds(iconLeft, iconTop, iconRight, iconBottom)
                deleteIcon.draw(c)
            } else if (dX < 0) {
                val iconRight = itemView.right - 50
                val iconLeft = iconRight - intrinsicWidth
                deleteIcon.setBounds(iconLeft, iconTop, iconRight, iconBottom)
                deleteIcon.draw(c)
            }
        }
    }


}