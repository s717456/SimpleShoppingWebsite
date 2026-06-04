# SimpleShoppingWebsite

Java Web 購物網站練習專案，使用 Servlet、JSP、JDBC、MySQL 與 MVC 架構實作。

本專案包含會員管理、登入註冊、商品瀏覽、購物車與結帳功能，適合作為 Java Web 開發學習與作品集展示。

---

## 專案特色

- MVC 架構設計
- DAO 資料存取層
- Servlet Controller
- JSP + JSTL 頁面開發
- MySQL 資料庫
- Session 登入驗證
- SHA-256 密碼加密
- 購物車功能
- Maven 專案管理
- Tomcat 10 部署

---

## 技術架構

### Backend

- Java 17
- Jakarta Servlet 5.0
- JSP
- JSTL

### Database

- MySQL 8.0

### Build Tool

- Maven

### Server

- Apache Tomcat 10

---

## 系統功能

### 會員管理

- 新增會員
- 查詢會員
- 修改會員資料
- 刪除會員

Controller：

```text
MemberCreateController
MemberListController
MemberUpdateController
MemberDeleteController
```

---

### 使用者驗證

- 會員註冊
- 會員登入
- Session 驗證
- 登出功能

Controller：

```text
RegisterController
LoginController
LogoutController
```

---

### 商品管理

- 商品列表瀏覽
- 商品資訊查詢

Controller：

```text
ProductListController
```

---

### 購物車功能

- 加入購物車
- 修改商品數量
- 刪除商品
- 查看購物車
- 結帳

Controller：

```text
CartAddController
CartRemoveController
CartUpdateController
CartViewController
CheckoutController
```

---

## 專案結構

```text
SimpleShoppingWebsite
│
├── sql
│   └── simple_shop.sql
│
├── src/main/java/backEnd
│
│   ├── controller
│   │   ├── CartAddController
│   │   ├── CartRemoveController
│   │   ├── CartUpdateController
│   │   ├── CartViewController
│   │   ├── CheckoutController
│   │   ├── LoginController
│   │   ├── LogoutController
│   │   ├── MemberCreateController
│   │   ├── MemberDeleteController
│   │   ├── MemberListController
│   │   ├── MemberUpdateController
│   │   ├── ProductListController
│   │   └── RegisterController
│   │
│   ├── dao
│   │   ├── MemberDao
│   │   ├── ProductDao
│   │   └── impl
│   │       ├── MemberDaoImpl
│   │       └── ProductDaoImpl
│   │
│   ├── entity
│   │   ├── Member
│   │   ├── Product
│   │   └── CartItem
│   │
│   └── util
│       ├── DbConnection
│       ├── CartUtil
│       └── PasswordUtil
│
├── src/main/resources
│   └── db.properties
│
└── src/main/webapp
    ├── index.jsp
    ├── frontEnd
    │   ├── login.jsp
    │   ├── register.jsp
    │   ├── products.jsp
    │   ├── cart.jsp
    │   ├── checkoutSuccess.jsp
    │   ├── memberForm.jsp
    │   ├── memberList.jsp
    │   └── common
    │       ├── header.jsp
    │       └── footer.jsp
    │
    └── WEB-INF
        └── web.xml
```

---

## 資料庫設計

### member

| 欄位 | 型別 |
|--------|--------|
| id | INT |
| name | VARCHAR(50) |
| username | VARCHAR(50) |
| password | VARCHAR(64) |
| address | VARCHAR(150) |
| phone | VARCHAR(30) |
| created_at | TIMESTAMP |

---

### product

| 欄位 | 型別 |
|--------|--------|
| id | INT |
| name | VARCHAR(100) |
| price | INT |
| stock | INT |
| description | VARCHAR(255) |

---

## 預設測試帳號

```text
帳號：admin
密碼：1234
```

```text
帳號：test
密碼：1234
```

---

## 安裝與執行

### 1. Clone 專案

```bash
git clone https://github.com/s717456/SimpleShoppingWebsite.git
```

---

### 2. 建立資料庫

執行：

```sql
sql/simple_shop.sql
```

會自動建立：

```sql
simple_shop
```

資料庫以及測試資料。

---

### 3. 修改資料庫連線

編輯：

```properties
src/main/resources/db.properties
```

範例：

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/simple_shop
db.user=root
db.password=your_password
```

---

### 4. Build 專案

```bash
mvn clean package
```

產生：

```text
target/SimpleShoppingWebsite.war
```

---

### 5. 部署到 Tomcat

將 WAR 放入：

```text
Tomcat/webapps
```

啟動 Tomcat。

---

### 6. 開啟網站

```text
http://localhost:8080/SimpleShoppingWebsite
```

---

## MVC 架構

```text
Browser
   │
   ▼
Servlet Controller
   │
   ▼
DAO Layer
   │
   ▼
MySQL Database
   │
   ▲
JSP View
```

---

## 學習重點

本專案練習了：

- Servlet 開發
- JSP/JSTL
- MVC 架構
- DAO Pattern
- JDBC 操作 MySQL
- Session 管理
- SHA-256 密碼加密
- 購物車實作
- Maven 建置
- Tomcat 部署

---

## 開發環境

| 項目 | 版本 |
|--------|--------|
| JDK | 17 |
| Tomcat | 10 |
| MySQL | 8.0 |
| Maven | 3.x |
| Servlet API | 5.0 |

---

## 作者

GitHub：

https://github.com/s717456

---

此專案為 Java Web MVC 架構學習作品，展示會員系統、商品管理與購物車功能的完整開發流程。
