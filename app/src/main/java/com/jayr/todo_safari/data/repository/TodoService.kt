package com.jayr.todo_safari.data.repository

import com.jayr.todo_safari.data.models.TodoModel

interface TodoService {
    suspend fun createTask(todo: TodoModel):TodoModel? // create task
    suspend fun getAllTasks(): List<TodoModel> // read all tasks
    suspend fun getTask(id:Int): TodoModel? // read one task
    suspend fun updateTask(todo: TodoModel):TodoModel? // update task
    suspend fun deleteTask(id:Int): Boolean // delete task and return true or false based on success
}