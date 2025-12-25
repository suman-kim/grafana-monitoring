package com.example.monitoring.infrastructure.database.jpa.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table


@Entity
@Table(name = "users")
data class UserJpaEntity (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(unique = true, nullable = false, length = 100)
    val email: String,

    @Column(nullable = false, length = 100)
    var password: String,

    @Column(nullable = true, length = 50)
    var username: String,

    @Column(name = "created_date", nullable = false, length = 50)
    val createdDate: String,

    @Column(name = "last_modified_date", nullable = false, length = 50)
    val lastModifiedDate: String
)