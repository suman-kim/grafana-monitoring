package com.example.monitoring.presentation.controllers

import com.example.monitoring.application.user.CreateUserUseCase
import com.example.monitoring.domain.entities.User
import com.example.monitoring.shared.dto.common.ApiResponse
import com.example.monitoring.shared.dto.common.request.CreateUserRequest
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/users")
class UserController(private val createUserUseCase: CreateUserUseCase) {

    private val logger: Logger = LoggerFactory.getLogger(UserController::class.java)

    @PostMapping
    fun createUser(@RequestBody request: CreateUserRequest): ResponseEntity<ApiResponse<User>> {
        val user = createUserUseCase.execute(request)

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(user))
    }
}