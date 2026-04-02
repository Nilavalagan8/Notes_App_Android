package com.example.notes.di


import com.example.notes.data.dataSource.NoteRemoteDataSource
import com.example.notes.data.repository.NoteRepository
import com.example.notes.domain.useCase.AddNoteUseCase
import com.example.notes.domain.useCase.DeleteNoteUseCase
import com.example.notes.domain.useCase.GetAllNotesUseCase
import com.example.notes.domain.useCase.UpdateNoteUseCase
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val appModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }
    single { NoteRemoteDataSource(get()) }
    single { NoteRepository(get()) }
    single { GetAllNotesUseCase(get()) }
    single { AddNoteUseCase(get(),get()) }
    single { UpdateNoteUseCase(get(),get()) }
    single { DeleteNoteUseCase(get(),get()) }
}
