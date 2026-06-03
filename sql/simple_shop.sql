CREATE DATABASE IF NOT EXISTS simple_shop
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE simple_shop;

DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS member;

CREATE TABLE member (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(64) NOT NULL,
  address VARCHAR(150),
  phone VARCHAR(30),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE product (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  price INT NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  description VARCHAR(255)
);

-- 預設帳號：admin / 1234
INSERT INTO member(name, username, password, address, phone) VALUES
('管理員', 'admin', '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4', '台北市', '0912-345-678'),
('測試會員', 'test', '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4', '新北市', '0988-888-888');

INSERT INTO product(name, price, stock, description) VALUES
('白色 T 恤', 350, 20, '簡約百搭純棉 T 恤'),
('黑色外套', 1200, 10, '春秋薄款休閒外套'),
('牛仔褲', 890, 15, '直筒版型牛仔褲'),
('帆布鞋', 690, 30, '日常休閒帆布鞋'),
('後背包', 990, 12, '大容量上課通勤後背包');
