package com.example.monitoring.application.user

import com.example.monitoring.domain.entities.User
import com.example.monitoring.domain.repositories.UserRepository
import com.example.monitoring.infrastructure.database.jpa.entities.UserJpaEntity
import com.example.monitoring.infrastructure.mappers.UserMapper
import com.example.monitoring.shared.dto.common.request.CreateUserRequest
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class CreateUserUseCase (private val userRepository: UserRepository) {
    //logger 사용
    private val logger: Logger = LoggerFactory.getLogger(CreateUserUseCase::class.java)

    fun execute(createUserRequest: CreateUserRequest): User {
        logger.info("Create user: $createUserRequest")

        //이미 사용중인 email인지 확인
        if(userRepository.existsByEmail(createUserRequest.email)){
            throw RuntimeException("이미 사용중인 이메일입니다.")
        }

        val user: User = User.createUser(createUserRequest.email, createUserRequest.password, createUserRequest.username)

        return userRepository.save(user)

    }
}