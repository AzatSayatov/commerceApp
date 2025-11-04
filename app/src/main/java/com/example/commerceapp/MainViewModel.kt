package com.example.commerceapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState

    fun selectTab(tab: MainTab) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }
}

enum class MainTab {
    HOME, SEARCH, LIKED, BAG, PROFILE,
}
data class MainUiState(
    val selectedTab: MainTab = MainTab.HOME
)