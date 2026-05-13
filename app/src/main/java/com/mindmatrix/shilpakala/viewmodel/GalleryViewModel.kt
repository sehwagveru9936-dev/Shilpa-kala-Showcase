package com.mindmatrix.shilpakala.viewmodel

import androidx.lifecycle.ViewModel
import com.mindmatrix.shilpakala.model.MockData
import com.mindmatrix.shilpakala.model.Sculpture
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GalleryViewModel : ViewModel() {

    private val allSculptures = MockData.sculptures

    private val _sculptures = MutableStateFlow(allSculptures)
    val sculptures: StateFlow<List<Sculpture>> = _sculptures.asStateFlow()

    private val _selectedFilter = MutableStateFlow("All")
    val selectedFilter: StateFlow<String> = _selectedFilter.asStateFlow()

    val availableFilters: List<String>
        get() {
            val filters = mutableListOf("All")
            // Add countries
            filters.addAll(allSculptures.map { it.country }.distinct())
            // Add states
            filters.addAll(allSculptures.map { it.state }.distinct())
            return filters
        }

    fun setFilter(filter: String) {
        _selectedFilter.update { filter }
        if (filter == "All") {
            _sculptures.update { allSculptures }
        } else {
            _sculptures.update { 
                allSculptures.filter { it.country == filter || it.state == filter } 
            }
        }
    }
}
