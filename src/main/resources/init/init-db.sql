  -- 개발용 DB
  CREATE DATABASE IF NOT EXISTS mybatis_dev;
  -- 테스트용 DB
  CREATE DATABASE IF NOT EXISTS mybatis_test;

  CREATE USER IF NOT EXISTS 'goorm-gt'@'%' IDENTIFIED BY 'goorm1234';
  GRANT ALL PRIVILEGES ON mybatis_dev.* TO 'goorm-gt'@'%';
  GRANT ALL PRIVILEGES ON mybatis_test.* TO 'goorm-gt'@'%';
  FLUSH PRIVILEGES;