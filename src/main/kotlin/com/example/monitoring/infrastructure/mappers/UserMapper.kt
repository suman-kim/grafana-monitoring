package com.example.monitoring.infrastructure.mappers

import com.example.monitoring.domain.entities.User
import com.example.monitoring.infrastructure.database.jpa.entities.UserJpaEntity
import com.example.monitoring.shared.dto.common.request.CreateUserRequest
import org.springframework.stereotype.Component

@Component
class UserMapper {

    fun toDomain(entity: UserJpaEntity): User {
        return User(
            id = entity.id ?: 0L,
            email = entity.email,
            password = entity.password,
            username = entity.username,
            createdDate = entity.createdDate,
            lastModifiedDate = entity.lastModifiedDate
        )
    }

    fun toEntity(user: User): UserJpaEntity {
        return UserJpaEntity(
            id = if (user.id == 0L) null else user.id,
            email = user.email,
            password = user.password,
            username = user.username,
            createdDate = user.createdDate,
            lastModifiedDate = user.lastModifiedDate
        )
    }

    fun createUser(createUserRequest: CreateUserRequest): User {
        return User(
            id = 0L,
            email = createUserRequest.email,
            password = createUserRequest.password,
            username = createUserRequest.username,
            createdDate = "",
            lastModifiedDate = ""
        )
    }

    fun toDomainList(entities: List<UserJpaEntity>): List<User> {
        return entities.map { toDomain(it) }
    }

    fun toEntityList(users: List<User>): List<UserJpaEntity> {
        return users.map { toEntity(it) }
    }
}