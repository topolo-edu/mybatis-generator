-- 데이터베이스 및 사용자 생성
CREATE DATABASE IF NOT EXISTS mybatis_gen_test;
CREATE USER IF NOT EXISTS 'goorm-gt'@'%' IDENTIFIED BY 'goorm1234';
GRANT ALL PRIVILEGES ON mybatis_gen_test.* TO 'goorm-gt'@'%';
FLUSH PRIVILEGES;

-- 생성된 데이터베이스 사용
USE mybatis_gen_test;