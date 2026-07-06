package com.example.todoapp.home.domain.model

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val createdAt: String,  // Thêm trường này
    val updatedAt: String?
)

// Khớp với chiếc "hộp thông minh" Page của Backend
data class TaskPage(
    val content: List<Task>,
    val totalPages: Int
)