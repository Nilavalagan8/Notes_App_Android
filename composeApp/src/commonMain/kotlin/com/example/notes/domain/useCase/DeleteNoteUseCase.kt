package com.example.notes.domain.useCase

import com.example.notes.data.dataSource.NoteRemoteDataSource
import com.example.notes.data.repository.NoteRepository

class DeleteNoteUseCase(private val repository: NoteRepository,val remoteDataSource: NoteRemoteDataSource) {

    suspend operator fun invoke(id: String) {
        repository.deleteNote(id)
        remoteDataSource.deleteNote(id)
    }
}