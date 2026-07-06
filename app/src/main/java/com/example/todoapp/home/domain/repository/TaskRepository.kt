package com.example.todoapp.home.domain.repository


import com.example.todoapp.home.domain.model.Task;
import com.example.todoapp.home.domain.model.TaskPage;

interface TaskRepository {
    suspend fun getTasks(keyword: String?, status: Boolean?, page: Int, size: Int): TaskPage
    suspend fun createTask(title: String, description: String?): Task
    suspend fun updateTask(id: Long, title: String, description: String?): Task
    suspend fun changeStatus(id: Long, isCompleted: Boolean): Task
    suspend fun deleteTask(id: Long)
}