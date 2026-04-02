package com.example.notes.domain.useCase

import com.example.notes.data.model.Note
import com.example.notes.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetAllNotesUseCase(private val repository: NoteRepository) {

    operator fun invoke(): Flow<List<Note>> {
        return repository.getAllNotes()
    }
}