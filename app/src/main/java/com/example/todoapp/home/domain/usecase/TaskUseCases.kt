package com.example.todoapp.home.domain.usecase

import com.example.todoapp.home.domain.model.TaskPage
import com.example.todoapp.home.domain.repository.TaskRepository

class GetTasksUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(keyword: String?, status: Boolean?, page: Int, size: Int): TaskPage {
        return repository.getTasks(keyword, status, page, size)
    }
}

class ChangeTaskStatusUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: Long, isCompleted: Boolean) {
        repository.changeStatus(id, isCompleted)
    }
}

class CreateTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(title: String, description: String?) {
        repository.createTask(title, description)
    }
}
class UpdateTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: Long, title: String, description: String?) {
        repository.updateTask(id, title, description)
    }
}
class DeleteTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(id: Long) {
        repository.deleteTask(id)
    }
}