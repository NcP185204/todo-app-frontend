package com.example.todoapp.home.data.repository

import com.example.todoapp.home.data.remote.TaskApi
import com.example.todoapp.home.data.remote.dto.TaskRequest
import com.example.todoapp.home.data.remote.dto.toDomain
import com.example.todoapp.home.domain.model.Task
import com.example.todoapp.home.domain.model.TaskPage
import com.example.todoapp.home.domain.repository.TaskRepository

class TaskRepositoryImpl(private val api: TaskApi) : TaskRepository {

    override suspend fun getTasks(keyword: String?, status: Boolean?, page: Int, size: Int): TaskPage {
        val response = api.getAllTasks(keyword, status, page, size)
        return TaskPage(
            content = response.content.map { it.toDomain() },
            totalPages = response.totalPages
        )
    }

    override suspend fun createTask(title: String, description: String?): Task {
        return api.createTask(TaskRequest(title, description)).toDomain()
    }

    override suspend fun updateTask(id: Long, title: String, description: String?): Task {
        return api.updateTask(id, TaskRequest(title, description)).toDomain()
    }

    override suspend fun changeStatus(id: Long, isCompleted: Boolean): Task {
        return api.changeTaskStatus(id, isCompleted).toDomain()
    }
    override suspend fun deleteTask(id: Long) {
        val response = api.deleteTask(id)

        // Nếu API trả về mã lỗi (như 404, 500) thì chủ động ném lỗi
        if (!response.isSuccessful) {
            throw Exception("Xóa thất bại với mã lỗi: ${response.code()}")
        }
        // Nếu thành công (như 204), hàm sẽ kết thúc êm đẹp và không văng lỗi nữa
    }
}