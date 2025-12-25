package com.example.monitoring.unit.domain.entities

import com.example.monitoring.domain.entities.User
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.assertj.core.api.Assertions.*

@DisplayName("User 도메인 엔티티 테스트")
class UserTest  {
    @Nested
    @DisplayName("User 팩토리 메서드")
    inner class UserFactoryMethodTest {

        @Test
        @DisplayName("유효한 정보로 사용자를 생성하면 올바른 User 객체가 생성된다")
        fun `Success Create User`() {
            // When
            val user = User.createUser(
                email = "test@example.com",
                password = "password123",
                username = "testuser"
            )

            // Then
            assertThat(user.email).isEqualTo("test@example.com")
            assertThat(user.password).isEqualTo("password123")
            assertThat(user.username).isEqualTo("testuser")
            assertThat(user.id).isEqualTo(0L)  // 새 사용자는 0L
            assertThat(user.createdDate).isEqualTo("")  // 현재는 빈 문자열
            assertThat(user.lastModifiedDate).isEqualTo("")  // 현재는 빈 문자열

            // And
            assertThat(user.isNewUser()).isTrue()
        }

        @Test
        @DisplayName("유효하지 않은 이메일로 사용자를 생성하면 오류 발생")
        fun `should fail when creating user with invalid email`() {
            // When & Then
            val exception = assertThrows<IllegalArgumentException> {
                User.createUser(
                    email = "test@example",  // .com 없음 - 유효하지 않은 이메일
                    password = "password123",
                    username = "testuser"
                )
            }

            assertThat(exception.message).isEqualTo("Invalid email address")
        }


        @Test
        @DisplayName("빈 비밀번호로 사용자를 생성하면 오류 발생")
        fun `should fail when creating user with empty password`() {
            // When & Then
            val exception = assertThrows<IllegalArgumentException> {
                User.createUser(
                    email = "test@example.com",
                    password = "",  // 빈 비밀번호
                    username = "testuser"
                )
            }

            assertThat(exception.message).isEqualTo("Password is required")
        }

        @Test
        @DisplayName("짧은 비밀번호로 사용자를 생성하면 오류 발생")
        fun `should fail when creating user with short password`() {
            // When & Then
            val exception = assertThrows<IllegalArgumentException> {
                User.createUser(
                    email = "test@example.com",
                    password = "123",  // 6자 미만
                    username = "testuser"
                )
            }

            assertThat(exception.message).isEqualTo("Password must be at least 6 characters")
        }

        @Test
        @DisplayName("빈 사용자명으로 사용자를 생성하면 오류 발생")
        fun `should fail when creating user with empty username`() {
            // When & Then
            val exception = assertThrows<IllegalArgumentException> {
                User.createUser(
                    email = "test@example.com",
                    password = "password123",
                    username = ""  // 빈 사용자명
                )
            }

            assertThat(exception.message).isEqualTo("Username is required")
        }

        @Test
        @DisplayName("유효하지 않은 사용자명으로 사용자를 생성하면 오류 발생")
        fun `should fail when creating user with invalid username`() {
            // When & Then
            val exception = assertThrows<IllegalArgumentException> {
                User.createUser(
                    email = "test@example.com",
                    password = "password123",
                    username = "ab"  // 3자 미만
                )
            }

            assertThat(exception.message).isEqualTo("Username must be 3-20 characters and contain only letters, numbers, and underscores")
        }


    }
}