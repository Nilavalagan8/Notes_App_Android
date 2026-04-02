package com.example.notes.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.notes.data.repository.NoteRepository
import com.example.notes.domain.useCase.AddNoteUseCase
import com.example.notes.domain.useCase.UpdateNoteUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch

class DetailViewModel(
    private val addNoteUseCase: AddNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val repository: NoteRepository
) : ViewModel() {

    var uiState by mutableStateOf(DetailUiState())
        private set

    fun loadNote(id: String?) {
        uiState = uiState.copy(isSaved = false)

        if (id == null) return

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            try {
                val note = repository.getNoteById(id)
                uiState = uiState.copy(
                    note = note,
                    title = note?.title ?: "",
                    content = note?.content ?: "",
                    isLoading = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    error = "Failed to load: ${e.message}",
                    isLoading = false
                )
            }
        }
    }

    fun onTitleChange(title: String) {
        uiState = uiState.copy(title = title)
    }

    fun onContentChange(content: String) {
        uiState = uiState.copy(content = content)
    }

    fun saveNote() {
        viewModelScope.launch(Dispatchers.IO) {
            uiState = uiState.copy(isLoading = true)
            try {
                val existingNote = uiState.note
                if (existingNote == null) {
                    addNoteUseCase(uiState.title, uiState.content)
                } else {
                    updateNoteUseCase(
                        existingNote.id,
                        uiState.title,
                        uiState.content
                    )
                }
                uiState = uiState.copy(
                    isSaved = true,
                    isLoading = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    error = "Failed to save: ${e.message}",
                    isLoading = false
                )
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }
}