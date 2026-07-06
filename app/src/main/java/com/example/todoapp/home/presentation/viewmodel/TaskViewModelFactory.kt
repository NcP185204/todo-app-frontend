package com.example.todoapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todoapp.home.data.remote.RetrofitInstance
import com.example.todoapp.home.data.repository.TaskRepositoryImpl
import com.example.todoapp.home.domain.usecase.ChangeTaskStatusUseCase
import com.example.todoapp.home.domain.usecase.CreateTaskUseCase
import com.example.todoapp.home.domain.usecase.DeleteTaskUseCase
import com.example.todoapp.home.domain.usecase.GetTasksUseCase
import com.example.todoapp.home.domain.usecase.UpdateTaskUseCase


class TaskViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Kiểm tra an toàn: Đảm bảo Android đang yêu cầu tạo đúng TaskViewModel
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {

            // 1. Khởi tạo trạm phát sóng mạng
            val api = RetrofitInstance.api

            // 2. Tiêm API vào Repository (Cổng giao tiếp dữ liệu)
            val repository = TaskRepositoryImpl(api)

            // 3. Tiêm Repository vào các UseCase và trả về ViewModel hoàn chỉnh
            return TaskViewModel(
                getTasksUseCase = GetTasksUseCase(repository),
                createTaskUseCase = CreateTaskUseCase(repository),
                changeTaskStatusUseCase = ChangeTaskStatusUseCase(repository),
                updateTaskUseCase = UpdateTaskUseCase(repository),
                deleteTaskUseCase = DeleteTaskUseCase(repository)
            ) as T
        }

        // Ném lỗi nếu Android yêu cầu tạo một ViewModel lạ chưa được định nghĩa
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}