package com.example.notes.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.notes.data.dataSource.DatabaseDriverFactory
import com.example.notes.data.model.Note
import com.example.notes.db.NoteDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepository(
    driverFactory: DatabaseDriverFactory
) {
    private val database = NoteDatabase(driverFactory.createDriver())

    private val queries = database.notesQueries

    fun getAllNotes(): Flow<List<Note>> {
        return queries.getAllNotes()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map {list ->
                list.map { dbNote ->
                    Note(
                        id = dbNote.id,
                        title = dbNote.title,
                        content = dbNote.content,
                        createdAt = dbNote.createdAt
                    )
                }
            }
    }

    suspend fun getNoteById(id: String): Note? {
        return queries.getNoteById(id)
            .executeAsOneOrNull()
            ?.let { dbNote ->
                Note(
                    id = dbNote.id,
                    title = dbNote.title,
                    content = dbNote.content,
                    createdAt = dbNote.createdAt
                )
            }
    }

    suspend fun insertNote(note: Note){
        queries.insertNote(
            id = note.id,
            title = note.title,
            content = note.content,
            createdAt = note.createdAt
        )
    }


    suspend fun updateNote(id: String, title: String, content: String) {
        queries.updateNote(
            title = title,
            content = content,
            id = id
        )
    }

    suspend fun deleteNote(id: String) {
        queries.deleteNote(id)
    }



    suspend fun isEmpty(): Boolean {
        return queries.countNotes().executeAsOne() == 0L
    }
}