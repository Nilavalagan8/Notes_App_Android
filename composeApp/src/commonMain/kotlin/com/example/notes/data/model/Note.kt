package com.example.notes.data.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.Serializable
import kotlin.time.Clock

@Immutable
@Serializable
data class Note(
    val id: String,
    val title: String,
    val content: String,
    val createdAt: Long = Clock.System.now().toEpochMilliseconds()
)