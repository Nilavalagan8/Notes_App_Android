package com.example.notes.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.notes.data.dataSource.NetworkResult
import com.example.notes.data.dataSource.NoteRemoteDataSource
import com.example.notes.data.repository.NoteRepository
import com.example.notes.domain.useCase.DeleteNoteUseCase
import com.example.notes.domain.useCase.GetAllNotesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getAllNotesUseCase: GetAllNotesUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val remoteDataSource: NoteRemoteDataSource,
    private val repository: NoteRepository
) : ViewModel() {

    var uiState by mutableStateOf(HomeUiState())
        private set

    init {
        observeNotes()
        syncFromServer()
    }

    private fun observeNotes() {
        viewModelScope.launch {
            getAllNotesUseCase().collect { notes ->
                uiState = uiState.copy(
                    notes = notes,
                    isLoading = false
                )
//                println("API -- viewmodel"+uiState.notes)
            }
        }
    }

    fun syncFromServer() {
        viewModelScope.launch(Dispatchers.IO) {
            uiState = uiState.copy(isLoading = true)
            when (val result = remoteDataSource.getAllNotes()) {
                is NetworkResult.Success -> {
                    result.data.forEach { note ->
                        repository.insertNote(note)
                    }
                    uiState = uiState.copy(
                        syncMessage = "Synced!",
                        isLoading = false
                    )
                }
                is NetworkResult.Error -> {
                    uiState = uiState.copy(
                        error = result.message,
                        isLoading = false
                    )
                }
                is NetworkResult.Loading -> {
                    uiState = uiState.copy(isLoading = true)
                }
            }
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                deleteNoteUseCase(id)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    error = "Failed to delete: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }

    fun clearSyncMessage() {
        uiState = uiState.copy(syncMessage = null)
    }
}