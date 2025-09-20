-- 테스트용 기본 데이터 (4개 테이블: User, Category, Brand, Product, Order)
-- 기존 데이터가 있을 수 있으므로 DELETE 후 INSERT
DELETE FROM orders;
DELETE FROM products;
DELETE FROM brands;
DELETE FROM categories;
DELETE FROM users;

-- AUTO_INCREMENT 초기화
ALTER TABLE categories AUTO_INCREMENT = 1;
ALTER TABLE brands AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE products AUTO_INCREMENT = 1;
ALTER TABLE orders AUTO_INCREMENT = 1;

INSERT INTO categories (category_name, category_code) VALUES
('전자제품', 'ELECTRONICS'),
('의류', 'CLOTHING');

INSERT INTO brands (brand_name, brand_code) VALUES
('삼성', 'SAMSUNG'),
('애플', 'APPLE');

INSERT INTO users (username, email, password, full_name, status) VALUES
('testuser1', 'test1@example.com', 'password123', '테스트유저1', 'ACTIVE'),
('testuser2', 'test2@example.com', 'password456', '테스트유저2', 'ACTIVE'),
('testuser3', 'test3@example.com', 'password789', '테스트유저3', 'INACTIVE');

-- FK 값은 1부터 시작하므로 알 수 있음
INSERT INTO products (category_id, brand_id, product_name, product_code, price, cost_price, sale_price, is_active, is_featured) VALUES
(1, 1, '갤럭시 스마트폰', 'GALAXY001', 1000000, 800000, 950000, true, true),
(1, 2, '아이폰', 'IPHONE001', 1200000, 1000000, 1150000, true, true),
(1, 1, '스마트워치', 'WATCH001', 300000, 200000, 280000, true, false),
(1, 1, '구형 핸드폰', 'OLD001', 100000, 80000, 90000, false, false);

INSERT INTO orders (user_id, order_number, order_status, payment_status, subtotal, tax_amount, shipping_amount, discount_amount, total_amount) VALUES
(1, 'ORD-20241201-001', 'PENDING', 'PENDING', 100000, 10000, 3000, 5000, 108000),
(2, 'ORD-20241201-002', 'CONFIRMED', 'PAID', 200000, 20000, 3000, 0, 223000);