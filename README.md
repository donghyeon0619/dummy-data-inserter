# Dummy Data Inserter

Spring Boot 기반 MySQL 더미 데이터 자동 삽입 프로젝트입니다.  
게시판 페이지네이션 성능 테스트를 위해 대규모 데이터를 자동 생성하고 반복 삽입할 수 있도록 구현했습니다.

---

## ✨ 주요 기능
- `CommandLineRunner` 기반 실행 → 애플리케이션 실행 시 자동 데이터 삽입
- `@Value` 설정값 활용 → 삽입 데이터 개수(`mysql.dummy`), 반복 횟수(`mysql.repeat`) 지정 가능
- `Random` 클래스를 이용한 게시글 데이터 자동 생성 (작성자, 제목, 내용 등)
- `StopWatch`를 이용한 삽입 성능 측정 로그 출력
- MyBatis를 통한 MySQL 연동 및 Batch Insert 처리

---

## 🛠 기술 스택
- Java 11
- Spring Boot 2.7.x
- MyBatis
- MySQL
- Lombok
- Log4jdbc

---

## ⚙️ 설정 방법
`application.properties` 또는 `application.yml`에 다음 설정을 추가합니다:

```properties
mysql.dummy=1000     # 한 번에 삽입할 데이터 개수
mysql.repeat=100     # 삽입 반복 횟수
