# Mapper Interfaces

MyBatis Generator로 생성된 Mapper 인터페이스들이 저장되는 디렉토리입니다.

## 생성되는 파일들
- Mapper 인터페이스 (UserMapper.java, ProductMapper.java 등)

## 기능
- 기본 CRUD 메서드들 (insert, update, delete, select)
- Example을 이용한 동적 쿼리 메서드들
- Primary Key 기반 조회 메서드들

## 사용법
```bash
./gradlew mybatisGenerate
```
실행 후 이 디렉토리에 파일들이 생성됩니다.