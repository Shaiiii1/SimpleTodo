package com.example.simpletodo

import java.time.LocalDateTime

data class Todo(
    var id:Int,
    var title:String,
    var createdAt: LocalDateTime
)

fun getFakeTodo(): List<Todo> {
    return listOf(
        Todo(id = 1, title = "Todo 1", createdAt = LocalDateTime.now()),
        Todo(id = 2, title = "Todo 2", createdAt = LocalDateTime.now()),
        Todo(id = 3, title = "Todo 3", createdAt = LocalDateTime.now()),
        Todo(id = 4, title = "Todo 4", createdAt = LocalDateTime.now())
    )
}
