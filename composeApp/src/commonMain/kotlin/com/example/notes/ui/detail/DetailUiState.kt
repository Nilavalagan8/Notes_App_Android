package com.example.notes.ui.detail

import com.example.notes.data.model.Note

data class DetailUiState(
    val note: Note? = null,
    val title: String = "",
    val content: String = "",
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val error: String? = null
)