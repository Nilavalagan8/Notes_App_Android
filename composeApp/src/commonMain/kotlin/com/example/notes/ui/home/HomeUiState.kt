package com.example.notes.ui.home

import com.example.notes.data.model.Note

data class HomeUiState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val syncMessage: String? = null
)