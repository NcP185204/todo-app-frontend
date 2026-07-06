package com.example.todoapp.home.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // ⚠️ QUAN TRỌNG:
    // Nếu dùng máy ảo Android Studio (Emulator), phải dùng 10.0.2.2
    // Nếu dùng điện thoại thật cắm cáp, phải đổi thành IP LAN của máy tính (VD: 192.168.1.x)
    private const val BASE_URL = "http://10.0.2.2:8080/"

    // Bộ ghi log: Giúp bạn xem trực tiếp trên cửa sổ Logcat lúc chạy app xem API gửi gì, nhận gì
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    // Khởi tạo Retrofit và liên kết với interface TaskApi của bạn
    val api: TaskApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create()) // Dùng Gson để parse JSON
            .build()
            .create(TaskApi::class.java)
    }
}