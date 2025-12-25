package com.example.monitoring.domain.entities


data class User (
    val id:Long,
    val email: String,
    val password: String,
    val username: String,
    val createdDate: String,
    val lastModifiedDate: String,
){

    companion object{
        fun createUser(email:String,password:String,username:String): User {
            require(email.isNotBlank()) { "이메일은 필수입니다." }
            require(password.isNotBlank()) { "비밀번호는 필수입니다."}
            require(username.isNotBlank()) { "사용자 이름은 필수입니다." }
            require(isValidEmail(email)) { "유효하지 않은 이메일 주소입니다." }
            require(isValidPassword(password)) { "비밀번호는 6자리 이상이여야 합니다." }
            require(isValidUsername(username)) { "유효하지 않은 사용자 이름입니다." }
            return User(
                id = 0L,
                email = email,
                password = password,
                username = username,
                createdDate = "",
                lastModifiedDate = ""
            )
        }

        private fun isValidEmail(email: String): Boolean {
            val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
            return email.matches(emailRegex)
        }

        private fun isValidPassword(password: String): Boolean {
            return password.length >= 6
        }

        private fun isValidUsername(username: String): Boolean {
            val usernameRegex = Regex("^[a-zA-Z0-9_]{3,20}$")
            return username.matches(usernameRegex)
        }

    }


    // 비즈니스 로직 메서드들 추가
    fun isNewUser(): Boolean = id == 0L
    fun isValidEmail(): Boolean = email.contains("@") && email.contains(".")
    fun isValidUsername(): Boolean = username.length >= 3 && username.matches(Regex("^[a-zA-Z0-9_]+$"))


}
