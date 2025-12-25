package com.example.monitoring.shared.dto.common.request

import jakarta.validation.constraints.*

data class CreateUserRequest (

    @field:Email(message = "올바른 이메일 형식이 아닙니다")
    val email: String,

    @field:NotBlank(message = "비밀번호는 필수입니다")
    @field:Size(min = 6, message = "비밀번호는 6자 이상이어야 합니다")
    val password: String,

    @field:NotBlank(message = "사용자명은 필수입니다")
    @field:Size(min = 3, max = 20, message = "사용자명은 3-20자여야 합니다")
    val username: String
)