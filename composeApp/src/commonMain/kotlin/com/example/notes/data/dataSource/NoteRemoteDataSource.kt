package com.example.notes.data.dataSource

import com.example.notes.data.model.Note
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

sealed class NetworkResult<T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error<T>(val message: String) : NetworkResult<T>()
    class Loading<T> : NetworkResult<T>()
}

class NoteRemoteDataSource(private val client: HttpClient) {

    private val baseUrl = "https://69ca5c1aba5984c44bf3017d.mockapi.io/notes"

    suspend fun getAllNotes(): NetworkResult<List<Note>> {
        return try {
            val notes = client
                .get(baseUrl)
                .body<List<Note>>()
//            println("API--get"+notes)
            NetworkResult.Success(notes)
        } catch (e: Exception) {
//            println("API--"+e)
            NetworkResult.Error(e.message ?: "Failed to fetch notes")
        }
    }

    suspend fun syncNote(note: Note): NetworkResult<Note> {
        return try {
            val result = client.post(baseUrl) {
                contentType(ContentType.Application.Json)
                setBody(note)
            }.body<Note>()
//            println("API--post"+result)
            NetworkResult.Success(result)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Failed to sync note")
        }
    }

    suspend fun updateNote(id: String, title: String, content: String): NetworkResult<Note>{
        return try{
            val result = client.put("$baseUrl/$id"){
                contentType(ContentType.Application.Json)
                setBody(
                    mapOf(
                        "title" to title,
                        "content" to content
                    )
                )
            }.body<Note>()
            NetworkResult.Success(result)
        } catch (e: Exception){
            NetworkResult.Error(e.message ?: "Failed to update")

        }
    }

    suspend fun deleteNote(id: String): NetworkResult<Unit> {
        return try {
            client.delete("$baseUrl/$id")
            NetworkResult.Success(Unit)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Failed to delete note")
        }
    }
}