# 🔍 MSA Grafana Monitoring

Spring Boot 기반의 마이크로서비스 모니터링 시스템입니다. Prometheus와 Grafana를 활용하여 애플리케이션 메트릭을 수집하고 시각화합니다.

---

## 📋 목차

- [기술 스택](#-기술-스택)
- [프로젝트 구조](#-프로젝트-구조)
- [시작하기](#-시작하기)
- [API 엔드포인트](#-api-엔드포인트)
- [모니터링 대시보드](#-모니터링-대시보드)
- [설정](#-설정)

---

## 🛠 기술 스택

| 분류 | 기술 |
|------|------|
| **Language** | Kotlin 1.9.25 |
| **Framework** | Spring Boot 3.5.4 |
| **Build Tool** | Gradle (Kotlin DSL) |
| **Database** | MySQL |
| **ORM** | Spring Data JPA |
| **Web** | Spring WebFlux |
| **Monitoring** | Prometheus, Grafana, Micrometer |
| **Test** | JUnit 5, MockK |

---

## 📁 프로젝트 구조

```
src/main/kotlin/com/example/monitoring/
├── MonitoringApplication.kt          # 애플리케이션 진입점
├── application/                      # 유스케이스 레이어
│   └── user/
│       └── CreateUserUseCase.kt      # 사용자 생성 유스케이스
├── config/                           # 설정 클래스
│   └── GlobalExceptionHandler.kt     # 전역 예외 처리
├── domain/                           # 도메인 레이어
│   ├── entities/
│   │   └── User.kt                   # 사용자 엔티티
│   └── repositories/
│       └── UserRepository.kt         # 사용자 레포지토리 인터페이스
├── infrastructure/                   # 인프라 레이어
│   ├── database/
│   │   └── jpa/                      # JPA 구현체
│   └── mappers/
│       └── UserMapper.kt             # 엔티티 매퍼
├── presentation/                     # 프레젠테이션 레이어
│   └── controllers/
│       └── UserController.kt         # 사용자 컨트롤러
└── shared/                           # 공통 모듈
    └── dto/
        └── common/                   # 공통 DTO
```

> 📌 **클린 아키텍처** 기반으로 설계되어 각 레이어가 명확히 분리되어 있습니다.

---

## 🚀 시작하기

### 사전 요구사항

- **Java 17** 이상
- **Docker & Docker Compose**
- **MySQL** (로컬 설치 또는 Docker)

### 1. 프로젝트 클론

```bash
git clone <repository-url>
cd msa-grafana-monitoring
```

### 2. MySQL 설정

로컬 MySQL에 데이터베이스를 생성합니다:

```sql
CREATE DATABASE onepass_pro;
```

### 3. 모니터링 인프라 실행

Prometheus와 Grafana를 Docker Compose로 실행합니다:

```bash
docker-compose up -d
```

### 4. 애플리케이션 실행

```bash
./gradlew bootRun
```

애플리케이션이 **http://localhost:8080** 에서 실행됩니다.

---

## 📡 API 엔드포인트

### User API

| Method | Endpoint | 설명 |
|--------|----------|------|
| `POST` | `/api/users` | 새 사용자 생성 |

#### 요청 예시

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "password123",
    "username": "testuser"
  }'
```

### Actuator 엔드포인트

| Endpoint | 설명 |
|----------|------|
| `GET /actuator` | 사용 가능한 엔드포인트 목록 |
| `GET /actuator/health` | 헬스 체크 |
| `GET /actuator/info` | 애플리케이션 정보 |
| `GET /actuator/metrics` | 메트릭 목록 |
| `GET /actuator/metrics/{name}` | 특정 메트릭 조회 |
| `GET /actuator/prometheus` | Prometheus 메트릭 |

---

## 📊 모니터링 대시보드

### 서비스 접속 정보

| 서비스 | URL | 기본 계정 |
|--------|-----|----------|
| **Spring Boot App** | http://localhost:8080 | - |
| **Prometheus** | http://localhost:9090 | - |
| **Grafana** | http://localhost:3000 | admin / admin |
| **MySQL Exporter** | http://localhost:9104 | - |

### Prometheus 타겟

Prometheus는 다음 타겟에서 메트릭을 수집합니다:

- `spring-boot-app` - Spring Boot 애플리케이션 (5초 간격)
- `mysql-local` - MySQL 데이터베이스 (10초 간격)
- `prometheus` - Prometheus 자체 메트릭

### Grafana 설정

1. Grafana에 접속 (http://localhost:3000)
2. **Data Sources** → **Add data source** → **Prometheus** 선택
3. URL에 `http://prometheus:9090` 입력
4. **Save & Test**

#### 추천 대시보드

- [Spring Boot Statistics](https://grafana.com/grafana/dashboards/11378) (ID: 11378)
- [JVM Micrometer](https://grafana.com/grafana/dashboards/4701) (ID: 4701)
- [MySQL Overview](https://grafana.com/grafana/dashboards/7362) (ID: 7362)

---

## ⚙️ 설정

### application.yml 주요 설정

```yaml
# 서버 포트
server:
  port: 8080

# 데이터베이스 설정
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/onepass_pro
    username: root
    password: root

# Actuator 메트릭 노출
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
```

### MySQL Exporter 설정

MySQL Exporter를 사용하려면 MySQL에 exporter 계정을 생성합니다:

```sql
CREATE USER 'exporter'@'%' IDENTIFIED BY 'exporter_password';
GRANT PROCESS, REPLICATION CLIENT, SELECT ON *.* TO 'exporter'@'%';
FLUSH PRIVILEGES;
```

---

## 🧪 테스트

```bash
# 전체 테스트 실행
./gradlew test

# 특정 테스트 클래스 실행
./gradlew test --tests "com.example.monitoring.unit.domain.entities.UserTest"
```

---

## 📝 라이선스

이 프로젝트는 MIT 라이선스 하에 배포됩니다.

---

## 🤝 기여하기

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

