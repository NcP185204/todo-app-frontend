package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.presentation.ui.TaskScreen
import com.example.todoapp.presentation.viewmodel.TaskViewModel
import com.example.todoapp.presentation.viewmodel.TaskViewModelFactory
// Chú ý dòng này

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // 1. Gói toàn bộ app trong Theme mặc định của Material 3
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 2. Khởi tạo ViewModel thông qua Factory chúng ta vừa tự viết
                    val viewModel: TaskViewModel = viewModel(
                        factory = TaskViewModelFactory()
                    )

                    // 3. Hiển thị màn hình chính và truyền ViewModel vào
                    TaskScreen(viewModel = viewModel)
                }
            }
        }
    }
}