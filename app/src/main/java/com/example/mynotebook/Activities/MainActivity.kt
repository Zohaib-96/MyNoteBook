package com.example.mynotebook.Activities

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.MenuInflater
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mynotebook.Adapter.NoteAdaptor
import com.example.mynotebook.Classes.SearchHelper
import com.example.mynotebook.Classes.SwipeToDelete
import com.example.mynotebook.Fragments.BottomSheetFragment
import com.example.mynotebook.R
import com.example.mynotebook.Repository.NoteRepository
import com.example.mynotebook.RoomDB.NoteDatabase
import com.example.mynotebook.ViewModel.NoteViewModel
import com.example.mynotebook.ViewModel.NoteViewModelFactory
import com.example.mynotebook.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    private var selectedItemId: Int? = null
    private var selectedItemId2: Int? = null

    private lateinit var noteViewModel: NoteViewModel
    private lateinit var adapter: NoteAdaptor
    private lateinit var searchView: SearchView
    private lateinit var sharedPref: SharedPreferences

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        sharedPref = getPreferences(Context.MODE_PRIVATE)

        // Initialize ViewModel
        val noteDao = NoteDatabase.getDatabase(this).noteDao()
        val repository = NoteRepository(noteDao)
        val factory = NoteViewModelFactory(repository)
        noteViewModel = ViewModelProvider(this, factory).get(NoteViewModel::class.java)

        // Initialize adapter
        adapter = NoteAdaptor(this, listOf())

        // Set up Toolbar
        val toolbar = binding.toolbar.customToolbar
        setSupportActionBar(toolbar)

        // Initialize SearchHelper
        searchView = binding.toolbar.searchView
        val toolbarView = listOf(
            binding.toolbar.noteSorting, binding.toolbar.layoutToggle, binding.toolbar.notebookTitle

        )
        SearchHelper(searchView, adapter, toolbarView)

        // Handle Grid/List Toggle Click
        binding.toolbar.layoutToggle.setOnClickListener {
            showLayoutOptions()
        }

        // Handle Sorting by Title/Created/Modify Date
        binding.toolbar.noteSorting.setOnClickListener {
            showSortingOptions()
        }

        // Handle Add Button Action
        binding.btnAdd.setOnClickListener {
            val bottomSheet = BottomSheetFragment()
            bottomSheet.show(supportFragmentManager, bottomSheet.tag)
        }

        // Observe data from ViewModel
        observeNotes()

        // Initialize RecyclerView
        setupRecyclerView()
    }

    private fun observeNotes() {
        noteViewModel.allNotes.observe(this) { notes ->
            adapter.updateNote(notes)
            if (notes.isEmpty()) {
                binding.bgIcon.visibility = View.VISIBLE
            } else {
                binding.bgIcon.visibility = View.GONE
            }
        }
    }

    private fun setupRecyclerView() {
        binding.bgIcon.visibility = View.GONE
        binding.recView.layoutManager = LinearLayoutManager(this)
        binding.recView.adapter = adapter

        val swipeHandler = SwipeToDelete(noteViewModel, adapter, this)
        val itemTouchHelper = ItemTouchHelper(swipeHandler)
        itemTouchHelper.attachToRecyclerView(binding.recView)
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun showLayoutOptions() {
        val popupMenu = PopupMenu(this, binding.toolbar.layoutToggle)
        val inflater: MenuInflater = popupMenu.menuInflater
        inflater.inflate(R.menu.layout_options, popupMenu.menu)

        selectedItemId?.let {
            popupMenu.menu.findItem(it).isChecked = true
        }

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.list_view -> {
                    binding.toolbar.layoutToggle.text = item.title
                    selectedItemId = item.itemId

                    binding.recView.layoutManager = LinearLayoutManager(this)
                    binding.recView.adapter?.notifyDataSetChanged()
                    true
                }

                R.id.grid_view -> {
                    binding.toolbar.layoutToggle.text = item.title
                    selectedItemId = item.itemId

                    binding.recView.layoutManager = GridLayoutManager(this, 2)
                    binding.recView.adapter?.notifyDataSetChanged()
                    true
                }

                else -> false
            }
        }
        popupMenu.show()
    }

    private fun showSortingOptions() {
        val popupMenu = PopupMenu(this, binding.toolbar.noteSorting)
        val inflater: MenuInflater = popupMenu.menuInflater
        inflater.inflate(R.menu.sorting_menu, popupMenu.menu)

        selectedItemId2?.let {
            popupMenu.menu.findItem(it).isChecked = true
        }

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.title_sort -> {
                    // Handle Title sort selection
                    selectedItemId2 = item.itemId
                    binding.toolbar.noteSorting.text = item.title
                    noteViewModel.sortByTitle.observe(this) {
                        adapter.updateNote(it)
                    }
                    true
                }

                R.id.created_date_sort -> {
                    // Handle Created Date sort selection
                    binding.toolbar.noteSorting.text = item.title
                    selectedItemId2 = item.itemId
                    noteViewModel.sortByDate.observe(this) { notes ->
                        adapter.updateNote(notes)
                    }
                    true
                }

                R.id.modify_date_sort -> {
                    // Handle Modify Date sort selection
                    binding.toolbar.noteSorting.text = item.title
                    selectedItemId2 = item.itemId
                    noteViewModel.sortByModify.observe(this) {
                        adapter.updateNote(it)
                    }
                    true
                }

                else -> false
            }
        }
        popupMenu.show()
    }

    override fun onBackPressed() {
        if (!searchView.isIconified) {
            searchView.isIconified = true
            searchView.clearFocus()
            return
        }
        super.onBackPressed()
    }
}