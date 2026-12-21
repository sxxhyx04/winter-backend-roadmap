# Phase 2 · Spring (12/22 ~ 12/29)

Servlet/JSP로 직접 만들었던 MVC를 Spring이 어떻게 대신해 주는지 이해하고, REST API 서버를 만듭니다.

## ✅ 체크리스트

### 4주차 · Spring Core
- [ ] IoC 컨테이너 · Bean · DI (생성자 주입)
- [ ] `@Component` / `@Configuration` / `@Bean`
- [ ] Bean 스코프 · 생명주기
- [ ] AOP 개념

### 5주차 · Spring Boot & MVC
- [ ] Spring Boot 프로젝트 구조 · `application.yml`
- [ ] `DispatcherServlet` 흐름 (Servlet 시절 Front Controller와 비교)
- [ ] `@RestController`, `@RequestMapping`, `@PathVariable`, `@RequestBody`
- [ ] Controller → Service → Repository 계층 구조
- [ ] 예외 처리 (`@RestControllerAdvice`)
- [ ] 입력 검증 (`@Valid`)

### 6주차 · 데이터
- [ ] Spring Data JPA · Entity · 연관관계
- [ ] 트랜잭션 (`@Transactional`)
- [ ] N+1 문제와 fetch join
- [ ] MySQL 연동

### 7주차 · 마무리
- [ ] Spring Security + JWT 로그인
- [ ] 테스트 (`@SpringBootTest`, `@WebMvcTest`)
- [ ] Swagger(springdoc)로 API 문서화

## 🛠️ 미니 실습
- [ ] 게시판 CRUD REST API (회원 · 게시글 · 댓글)

## 📂 폴더 규칙
```
02-spring/
├── notes/        # 주제별 정리
└── board-api/    # 미니 실습 프로젝트
```
