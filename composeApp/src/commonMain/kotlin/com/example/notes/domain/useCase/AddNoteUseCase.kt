package com.example.notes.domain.useCase

import com.example.notes.data.dataSource.NetworkResult
import com.example.notes.data.dataSource.NoteRemoteDataSource
import com.example.notes.data.model.Note
import com.example.notes.data.repository.NoteRepository
import kotlin.time.Clock

class AddNoteUseCase(
    private val repository: NoteRepository,
    private val remoteDataSource: NoteRemoteDataSource
) {
    suspend operator fun invoke(title: String, content: String) {
        if (title.isBlank() && content.isBlank()) return

        val note = Note(
            id = "",
            title = title.trim(),
            content = content.trim(),
            createdAt = Clock.System.now().toEpochMilliseconds()
        )

        when (val result = remoteDataSource.syncNote(note)) {
            is NetworkResult.Success -> {
                repository.insertNote(result.data)
            }
            is NetworkResult.Error -> {}
            is NetworkResult.Loading -> {}
        }
    }
}