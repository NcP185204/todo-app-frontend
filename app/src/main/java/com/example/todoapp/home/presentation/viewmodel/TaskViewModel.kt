package com.example.todoapp.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.home.domain.model.Task
import com.example.todoapp.home.domain.usecase.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel(
    private val getTasksUseCase: GetTasksUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val changeTaskStatusUseCase: ChangeTaskStatusUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    // --- STATE QUẢN LÝ DỮ LIỆU ---
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    // --- STATE QUẢN LÝ GIAO DIỆN ---
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage.asStateFlow()

    // --- STATE QUẢN LÝ PHÂN TRANG ---
    var currentPage = mutableStateOf(0)
    var totalPages = mutableStateOf(1)

    init {
        loadTasks()
    }

    // --- CÁC HÀM XỬ LÝ NGHIỆP VỤ ---

    fun loadTasks(keyword: String? = null, status: Boolean? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val result = getTasksUseCase(keyword, status, currentPage.value, size = 10)
                _tasks.value = result.content
                totalPages.value = result.totalPages
            } catch (e: Exception) {
                _errorMessage.value = "Không thể tải dữ liệu: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addTask(title: String, description: String?) {
        if (title.isBlank()) {
            _errorMessage.value = "Tiêu đề không được để trống!"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                createTaskUseCase(title, description)
                _successMessage.value = "Thêm công việc thành công!"
                loadTasks()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi thêm công việc: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun editTask(id: Long, title: String, description: String?) {
        if (title.isBlank()) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                updateTaskUseCase(id, title, description)
                _successMessage.value = "Cập nhật công việc thành công!"
                loadTasks()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi sửa công việc: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleTaskStatus(task: Task) {
        viewModelScope.launch {
            try {
                changeTaskStatusUseCase(task.id, !task.isCompleted)
                // Chú ý: Đổi trạng thái checkbox ta không cần hiện thông báo để tránh làm phiền UX
                loadTasks()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi cập nhật trạng thái: ${e.localizedMessage}"
            }
        }
    }

    fun removeTask(id: Long) {
        viewModelScope.launch {
            try {
                deleteTaskUseCase(id)
                _successMessage.value = "Đã xóa công việc!"
                loadTasks()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi xóa công việc: ${e.localizedMessage}"
            }
        }
    }

    // --- CÁC HÀM XÓA THÔNG BÁO SAU KHI HIỂN THỊ ---

    fun clearError() {
        _errorMessage.value = null
    }

    fun clearSuccessMessage() {
        _successMessage.value = null
    }
}