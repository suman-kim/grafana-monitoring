plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	id("org.springframework.boot") version "3.5.4"
	id("io.spring.dependency-management") version "1.1.7"
    kotlin("plugin.jpa") version "1.9.0" // JPA용 no-args 생성자 생성
    kotlin("plugin.allopen") version "1.9.0" // 엔티티 자동 open 처리
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-webflux")
    //GET /actuator                    # 사용 가능한 엔드포인트 목록
    //GET /actuator/health            # 헬스 체크
    //GET /actuator/info              # 애플리케이션 정보
    //GET /actuator/metrics           # 메트릭 목록
    //GET /actuator/metrics/{name}    # 특정 메트릭
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("io.micrometer:micrometer-registry-prometheus")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("org.jetbrains.kotlin:kotlin-reflect")


    runtimeOnly("com.mysql:mysql-connector-j") // MySQL 드라이버
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // Spring Boot Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")



    // 이 2개면 충분해요!
    testImplementation("org.springframework.boot:spring-boot-starter-test")  // ✅ 필수
    testImplementation("io.mockk:mockk:1.13.8")                            // ✅ 필수
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}
