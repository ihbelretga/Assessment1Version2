package com.example.assessment1

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
// It's good practice to use the specific AppCompat SearchView if your XML uses it
import androidx.appcompat.widget.SearchView // Changed from android.widget.SearchView
import android.widget.EditText
import android.content.Intent
import com.example.assessment1.R

class MainActivity : AppCompatActivity() {

    private val viewModel: CafesViewModel by viewModels()
    private lateinit var adapter: CafeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = CafeAdapter(mutableListOf(), viewModel)

        val intent = Intent(this, FavouritesActivity::class.java)
        intent.putParcelableArrayListExtra(
            "favourites",
            ArrayList(viewModel.cafes.value?.filter { it.isFavourited } ?: emptyList())
        )
        startActivity(intent)

        val searchView = findViewById<SearchView>(R.id.searchView)

        if (searchView == null) {
            Log.e("MainActivity", "SearchView with ID R.id.searchView not found in layout.")
        } else {
            // Customize search text appearance
            val searchEditTextId = androidx.appcompat.R.id.search_src_text
            val searchEditText = searchView.findViewById<EditText>(searchEditTextId)

            if (searchEditText != null) {
                searchEditText.setTextColor(Color.BLACK)
                searchEditText.setHintTextColor(Color.GRAY)
            } else {
                Log.e("MainActivity", "Could not find EditText inside SearchView.")
            }

            searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String?): Boolean {
                    viewModel.searchCafes(query.orEmpty())
                    return true
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    viewModel.searchCafes(newText.orEmpty())
                    return true
                }
            })
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter

        viewModel.filteredCafes.observe(this) { cafes ->
            adapter.updateList(cafes)
        }
    }
}

