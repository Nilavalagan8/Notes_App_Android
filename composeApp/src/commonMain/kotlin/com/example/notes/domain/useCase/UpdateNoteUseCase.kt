package com.example.notes.domain.useCase

import com.example.notes.data.dataSource.NoteRemoteDataSource
import com.example.notes.data.repository.NoteRepository

class UpdateNoteUseCase(private val repository: NoteRepository, val remoteDataSource: NoteRemoteDataSource) {

    suspend operator fun invoke(id: String, title: String, content: String) {
        if (title.isBlank() && content.isBlank()) return
        else {
            repository.updateNote(id, title.trim(), content.trim())
            remoteDataSource.updateNote(id,title.trim(),content.trim())
        }
    }
}