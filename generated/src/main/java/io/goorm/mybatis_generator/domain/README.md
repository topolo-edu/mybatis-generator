# Domain Entities

MyBatis Generator로 생성된 Domain Entity 클래스들이 저장되는 디렉토리입니다.

## 생성되는 파일들
- Entity 클래스 (User.java, Product.java 등)
- Example 클래스 (UserExample.java, ProductExample.java 등)
- WithBLOBs 클래스 (TEXT 필드가 있는 경우)

## 사용법
```bash
./gradlew mybatisGenerate
```
실행 후 이 디렉토리에 파일들이 생성됩니다.