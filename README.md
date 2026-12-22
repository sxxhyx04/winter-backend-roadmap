# ☕ Winter Backend Roadmap

> 겨울방학(2026.12 ~ 2027.02) 동안 **Java → Spring → 프로젝트**까지 완주하며 백엔드 개발자로 성장하는 과정을 기록하는 저장소입니다.

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Status](https://img.shields.io/badge/status-in%20progress-blue)

---

## 🎯 목표

1. **Java** 기본기를 다지고, 객체지향 설계를 코드로 설명할 수 있다.
2. **Spring Boot**로 REST API 서버를 처음부터 끝까지 만들 수 있다.
3. 직접 기획한 **프로젝트**를 배포까지 완성하고, 과정을 문서로 남긴다.

## 🗺️ 로드맵

```mermaid
gantt
    dateFormat  YYYY-MM-DD
    title Winter Backend Roadmap
    section Phase 1 · Java
    Java 심화           :p1, 2026-12-15, 2026-12-22
    section Phase 2 · Spring
    Spring Core / Boot  :p2, 2026-12-22, 2026-12-26
    JPA / REST API      :p3, 2026-12-26, 2026-12-29
    section Phase 3 · Project
    기획 · 설계          :p4, 2026-12-29, 2027-01-05
    개발 · 배포          :p5, 2027-01-05, 2027-02-10
```

| Phase | 기간 | 주제 | 결과물 | 진행 |
|---|---|---|---|---|
| 1 | 12/15 ~ 12/22 | Java 심화 (OOP, 컬렉션, 스트림, 예외, 스레드) | [01-java](./01-java) 정리 노트 + 실습 코드 | ⬜ |
| 2 | 12/22 ~ 12/29 | Spring Core, Spring Boot, JPA, REST API | [02-spring](./02-spring) 실습 프로젝트 | ⬜ |
| 3 | 12/29 ~ 2/10 | 개인 프로젝트 기획 → 개발 → 배포 | [03-project](./03-project) 설계 문서 + 서비스 | ⬜ |

> ⬜ 예정 · 🟨 진행 중 · ✅ 완료

## 📁 구조

```
winter-backend-roadmap
├── 01-java/        # Java 개념 정리 + 실습 코드
├── 02-spring/      # Spring / Spring Boot 학습 + 미니 실습
├── 03-project/     # 개인 프로젝트 기획·설계 문서
└── docs/
    └── study-log.md   # 주간 학습 기록 (회고)
```

## 📝 학습 기록

- 매주 [docs/study-log.md](./docs/study-log.md)에 **배운 것 · 막힌 것 · 다음 주 목표**를 남깁니다.
- 주간 목표는 GitHub Issue(`주간 목표` 템플릿)로 만들고, 끝나면 닫습니다.

## ✍️ 커밋 규칙

| 타입 | 의미 | 예시 |
|---|---|---|
| `study` | 개념 정리 | `study: 제네릭과 와일드카드 정리` |
| `feat` | 실습·기능 코드 | `feat: 회원 가입 API 구현` |
| `fix` | 버그 수정 | `fix: 중복 이메일 검사 누락` |
| `docs` | 문서·회고 | `docs: 2주차 회고 작성` |
| `refactor` | 리팩터링 | `refactor: Service 계층 분리` |

## 🧑‍💻 About

- 🎓 (호서대학교 : 26.12월 기준 2학년 겨울방학)
- 관심 분야: 백엔드 (Java · Spring)
- 학기 중 경험: Java 기초, Servlet/JSP, MVC 패턴, JDBC, 자료구조·알고리즘
