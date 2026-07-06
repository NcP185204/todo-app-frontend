package com.example.todoapp.home.data.remote.dto

import com.example.todoapp.home.domain.model.Task
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


data class TaskResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val completed: Boolean,
    val createdAt: String,  // Thêm trường này
    val updatedAt: String?
)

data class TaskRequest(
    val title: String,
    val description: String?,
    val completed: Boolean? = null
)

data class PageResponse<T>(
    val content: List<T>,
    val totalPages: Int,
    val totalElements: Int
)
fun TaskResponse.toDomain(): Task {
    // Định dạng gốc từ Spring Boot (ISO_LOCAL_DATE_TIME)
    val inputFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
    // Định dạng mong muốn hiển thị trên điện thoại
    val outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

    // Định dạng thời gian tạo
    val formattedCreate = try {
        LocalDateTime.parse(this.createdAt, inputFormatter).format(outputFormatter)
    } catch (e: Exception) {
        this.createdAt // Nếu lỗi thì giữ nguyên chuỗi gốc
    }

    // Định dạng thời gian cập nhật (nếu có)
    val formattedUpdate = this.updatedAt?.let {
        try {
            LocalDateTime.parse(it, inputFormatter).format(outputFormatter)
        } catch (e: Exception) {
            it
        }
    }
    return Task(
        id = this.id,
        title = this.title,
        description = this.description ?: "",
        isCompleted = this.completed,
        createdAt = formattedCreate,
        updatedAt = formattedUpdate
    )
}