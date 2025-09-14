package com.example.assessment1

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CafesViewModel : ViewModel() {
    private val initialCafes = listOf(
        Cafe("Guilty Pleasure", "A Korean dessert cafe that offers a wide range of beverages, cube toasts, croffles and cakes", "Northbridge", R.drawable.guiltypleasure),
        Cafe("Camellia Cafe", "A dessert cafe with a variety of different drinks and specialise in honey bread, croffles and bingsu", "Northbridge", R.drawable.camellia_cafe),
        Cafe("Tiara Cafe", "A cute cafe hidden in Northbridge that specialises in honey bread, croffles, cakes and bingsu", "Northbridge", R.drawable.tiara_cafe),
        Cafe("20Twenty", "A cafe that specialises in all things cake and coffee!", "Northbridge", R.drawable.twentytwenty),
        Cafe("Brown Spoon", "Perth's FIRST Korean dessert cafe has everything from pancakes and bagels to bingsu and honey toast bread.", "Victoria Park", R.drawable.brown_spoon),
        Cafe("Matcha Garden", "A perfect spot for matcha lovers!", "Victoria Park", R.drawable.matcha_garden),
        Cafe("Cafe Eighty2", "A Korean fusion cafe that serves lunch options alongside breakfast and dessert ", "Victoria Park", R.drawable.cafe_eighty2),
        Cafe("Hinata Cafe", "An authentic Japanese cafe that offers traditional home-style cooking, with seasonal menus ", "Fremantle", R.drawable.hinata_cafe),
        Cafe("Moore & Moore", "A charming cafe in an old merchant's warehouse that not only is a cafe but a popular event venue!", "Fremantle", R.drawable.moore_and_moore),
        Cafe("Cheol's Cafe", "A cozy, friendly cafe that reimagines the breakfast scene with Asian fusions", "Mount Lawley", R.drawable.cheols_cafe)
    )

    private val _cafes = MutableLiveData<List<Cafe>>(initialCafes)
    val cafes: LiveData<List<Cafe>> get() = _cafes

    private val _filteredCafes = MutableLiveData<List<Cafe>>()
    val filteredCafes: LiveData<List<Cafe>> get() = _filteredCafes

    // To store the last query, useful if the underlying list changes (e.g., favourite toggle)
    private var currentSearchQuery: String = ""

    init {
        // Initialize filteredCafes with all cafes initially
        _filteredCafes.value = initialCafes
    }

    fun searchCafes(query: String) {
        currentSearchQuery = query // Store the query
        val currentMasterList = _cafes.value.orEmpty() // Always filter from the master list

        val filtered = if (query.isBlank()) {
            currentMasterList
        } else {
            currentMasterList.filter { cafe ->
                cafe.title.contains(query, ignoreCase = true) ||
                        cafe.description.contains(query, ignoreCase = true) ||
                        cafe.category.contains(query, ignoreCase = true)
            }
        }
        _filteredCafes.value = filtered
    }

    fun toggleFavourite(cafeToToggle: Cafe) {
        val currentMasterList = _cafes.value.orEmpty()
        val updatedMasterList = currentMasterList.map { cafe ->
            if (cafe.title == cafeToToggle.title) { // Use name for comparison
                cafe.copy(isFavourited = !cafe.isFavourited)
            } else {
                cafe
            }
        }
        _cafes.value = updatedMasterList

        // Re-apply the current search filter to the updated master list
        // so that the filtered list also reflects the favourite change.
        searchCafes(currentSearchQuery)
    }
}
