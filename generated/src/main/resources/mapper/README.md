# XML Mapper Files

MyBatis Generator로 생성된 XML 매퍼 파일들이 저장되는 디렉토리입니다.

## 생성되는 파일들
- XML 매퍼 파일 (UserMapper.xml, ProductMapper.xml 등)

## 내용
- ResultMap 정의
- SQL 쿼리문들 (INSERT, UPDATE, DELETE, SELECT)
- 동적 SQL을 위한 Example 기반 쿼리들

## 사용법
```bash
./gradlew mybatisGenerate
```
실행 후 이 디렉토리에 파일들이 생성됩니다.