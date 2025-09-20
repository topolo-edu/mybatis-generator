-- 테스트용 기본 데이터만 (스키마는 Flyway가 생성)
INSERT INTO categories (category_id, category_name, category_code) VALUES
(1, '전자제품', 'ELECTRONICS'),
(2, '의류', 'CLOTHING');

INSERT INTO brands (brand_id, brand_name, brand_code) VALUES
(1, '삼성', 'SAMSUNG'),
(2, '애플', 'APPLE');

INSERT INTO users (user_id, username, email, password, full_name) VALUES
(1, 'testuser1', 'test1@example.com', 'password123', '테스트유저1'),
(2, 'testuser2', 'test2@example.com', 'password456', '테스트유저2');

INSERT INTO products (product_id, category_id, brand_id, product_name, product_code, price) VALUES
(1, 1, 1, '갤럭시 스마트폰', 'GALAXY001', 1000000),
(2, 1, 2, '아이폰', 'IPHONE001', 1200000),
(3, 2, 1, '스마트워치', 'WATCH001', 300000);