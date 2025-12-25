package com.example.monitoring.infrastructure.database.jpa.repositories

import com.example.monitoring.infrastructure.database.jpa.entities.UserJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface UserJpaRepository : JpaRepository<UserJpaEntity, Long> {
    fun existsByEmail(email: String): Boolean
}