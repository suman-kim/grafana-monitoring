package com.example.monitoring.infrastructure.database.jpa.adapters

import com.example.monitoring.domain.repositories.UserRepository
import com.example.monitoring.infrastructure.database.jpa.repositories.UserJpaRepository
import org.springframework.stereotype.Repository
import com.example.monitoring.domain.entities.User
import com.example.monitoring.infrastructure.database.jpa.entities.UserJpaEntity
import com.example.monitoring.infrastructure.mappers.UserMapper

@Repository
class UserRepositoryAdapter (private val jpaRepository: UserJpaRepository,
                             private val userMapper: UserMapper) : UserRepository {
    override fun save(user: User): User {
        val userJpaEntity: UserJpaEntity = userMapper.toEntity(user);
        val userEntity: UserJpaEntity =  jpaRepository.save(userJpaEntity)
        return userMapper.toDomain(userEntity)
    }

    override fun findAll(): List<User> {
        jpaRepository.findAll().toList()
        return emptyList()
    }

    override fun findById(id: Long): User? {
        jpaRepository.findById(id).orElse(null)
        return null
    }
    override fun deleteById(id: Long) {
        jpaRepository.deleteById(id)
    }

    override fun existsByEmail(email: String): Boolean {
        val result:Boolean = jpaRepository.existsByEmail(email)
        return result
    }
}