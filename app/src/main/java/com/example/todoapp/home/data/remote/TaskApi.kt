package com.example.todoapp.home.data.remote

import com.example.todoapp.home.data.remote.dto.PageResponse
import com.example.todoapp.home.data.remote.dto.TaskRequest
import com.example.todoapp.home.data.remote.dto.TaskResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface TaskApi {

    @GET("api/tasks")
    suspend fun getAllTasks(
        @Query("keyword") keyword: String?,
        @Query("status") status: Boolean?,
        @Query("page") page: Int,
        @Query("size") size: Int
    ): PageResponse<TaskResponse>

    @POST("api/tasks")
    suspend fun createTask(@Body request: TaskRequest): TaskResponse

    @PUT("api/tasks/{id}")
    suspend fun updateTask(@Path("id") id: Long, @Body request: TaskRequest): TaskResponse

    @PATCH("api/tasks/{id}/status")
    suspend fun changeTaskStatus(
        @Path("id") id: Long,
        @Query("completed") completed: Boolean // Khớp với @RequestParam bên Spring
    ): TaskResponse

    @DELETE("api/tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Long): Response<Unit>
}