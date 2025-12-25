package com.example.monitoring.domain.repositories

import com.example.monitoring.domain.entities.User
import com.example.monitoring.infrastructure.database.jpa.entities.UserJpaEntity

interface UserRepository {
     fun save(user: User): User
     fun findAll(): List<User>
     fun findById(id: Long): User?
     fun deleteById(id: Long)
     fun existsByEmail(email: String): Boolean
}