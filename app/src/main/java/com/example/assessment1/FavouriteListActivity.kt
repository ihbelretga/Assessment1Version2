package com.example.assessment1

import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavouritesActivity : AppCompatActivity() {

    private val vm: CafesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favourites)

        val backBtn = findViewById<Button>(R.id.btnBack)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewFaves)

        backBtn.setOnClickListener {
            finish()
        }

        val favouriteCafes = intent.getParcelableArrayListExtra<Cafe>("favourites") ?: arrayListOf()
        val adapter = CafeAdapter(favouriteCafes.toMutableList(), vm)

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter
    }
}