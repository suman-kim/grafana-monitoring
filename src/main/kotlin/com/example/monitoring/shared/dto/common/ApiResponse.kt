package com.example.monitoring.shared.dto.common

import java.time.LocalDateTime

data class ApiResponse<T>(val success:Boolean,
                          val data: T? = null,
                          val message: String? = null,
                          val timestamp: String = LocalDateTime.now().toString()){
    companion object {
        fun <T> success(data: T? = null, message: String? = null): ApiResponse<T> {
            return ApiResponse(true, data, message)
        }

        fun <T> error(message: String? = null): ApiResponse<T> {
            return ApiResponse(false, message = message)
        }
    }

}