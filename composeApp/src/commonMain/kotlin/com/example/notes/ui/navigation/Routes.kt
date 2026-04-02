package com.example.notes.ui.navigation

object Routes {

    const val HOME = "home"
    const val DETAIL = "detail"
    const val DETAIL_WITH_ID = "detail/{id}"

    fun detail(id: String): String {
        return "detail/$id"
    }
}