package com.example.mynotebook.Classes

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.SearchView
import com.example.mynotebook.Adapter.NoteAdaptor

class SearchHelper(
    private val searchView: SearchView,
    private val adapter: NoteAdaptor,
    private val toolbarView: List<TextView>,
) {

    init {
        setUpSearch()
    }

    private fun setUpSearch() {

        searchView.setOnSearchClickListener {
            toolbarView.forEach { it.visibility = View.GONE }
            searchView.visibility = View.VISIBLE
        }

        searchView.setOnCloseListener {
            searchView.setQuery("", false)
            toolbarView.forEach { it.visibility = View.VISIBLE }
            searchView.visibility = View.GONE
            false
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchView.visibility = View.GONE
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter.filter(newText)
                return true
            }
        })
    }
}

