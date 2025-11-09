package com.example.simpletodo

import java.time.LocalDateTime


object TodoManager {
    private val todoList= mutableListOf<Todo>()

    fun getAllTodo(): List<Todo>{
        return todoList
    }
    fun addTodo( title : String){
        todoList.add(Todo(System.currentTimeMillis().toInt(), title,createdAt = LocalDateTime.now()
        ))
    }
    fun updateTodo(id : Int, title : String){



    }
    fun deleteTodo(id : Int){
        todoList.removeIf {
            it.id==id
        }
    }

}