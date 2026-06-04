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

## MVC Architecture

本專案採用 MVC 架構，將畫面顯示、請求處理、商業邏輯與資料存取分層，讓程式結構更清楚、方便維護。

```mermaid
flowchart TD
    A[User Browser] --> B[JSP View]

    B --> C[Servlet Controller]

    C --> D[DAO Interface]

    D --> E[DAO Implementation]

    E --> F[DbConnection]

    F --> G[(MySQL Database)]

    G --> F
    F --> E
    E --> D
    D --> C
    C --> B
    B --> A
```

### Layer Description

| Layer | Package / Files | Description |
|---|---|---|
| View | `src/main/webapp/frontEnd/*.jsp` | 負責頁面顯示，例如登入、註冊、商品列表與購物車頁面 |
| Controller | `backEnd.controller` | 接收使用者請求，呼叫 DAO 處理資料，最後轉發到 JSP |
| DAO Interface | `backEnd.dao` | 定義資料存取方法，例如會員與商品查詢 |
| DAO Implementation | `backEnd.dao.impl` | 實作 JDBC 資料庫操作 |
| Utility | `backEnd.util` | 提供資料庫連線、密碼加密與購物車工具 |
| Database | MySQL | 儲存會員與商品資料 |

### Request Flow

```text
User Browser
    ↓
JSP Page
    ↓
Servlet Controller
    ↓
DAO
    ↓
MySQL
    ↓
DAO
    ↓
Servlet Controller
    ↓
JSP Page
    ↓
User Browser
```

### Example Flow: Product List

```mermaid
sequenceDiagram
    participant User as User Browser
    participant JSP as products.jsp
    participant Controller as ProductListController
    participant DAO as ProductDaoImpl
    participant DB as MySQL

    User->>Controller: Request product list
    Controller->>DAO: findAll()
    DAO->>DB: SELECT * FROM product
    DB-->>DAO: Product data
    DAO-->>Controller: List<Product>
    Controller-->>JSP: Forward productList
    JSP-->>User: Display products
```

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
## Screenshots

### 1. Home Page（首頁）

![Home](images/home.png)

系統首頁，提供會員登入、商品瀏覽與功能導覽入口。

---

### 2. Login Page（會員登入）

![Login](images/login.png)

會員登入頁面，驗證帳號密碼並建立 Session。

功能：

* 會員登入
* 登入驗證
* Session 建立
* 登入失敗提示

---

### 3. Register Page（會員註冊）

![Register](images/register.png)

新會員註冊頁面。

功能：

* 建立會員帳號
* 輸入基本資料
* 密碼加密儲存
* 資料驗證

---

### 4. Product List（商品列表）

![Products](images/products.png)

顯示所有商品資訊。

功能：

* 商品瀏覽
* 商品價格顯示
* 商品描述顯示
* 加入購物車

---

### 5. Shopping Cart（購物車）

![Cart](images/cart.png)

購物車管理頁面。

功能：

* 查看購物車內容
* 修改商品數量
* 刪除商品
* 計算總金額
* 進行結帳

---

### 6. Checkout Success（結帳完成）

![Checkout](images/checkout-success.png)

完成購物流程後顯示的成功頁面。

功能：

* 顯示訂單完成訊息
* 清空購物車 Session
* 返回商品頁面

---

### 7. Member Form（會員資料維護）

![MemberForm](images/member-form.png)

新增與修改會員資料頁面。

功能：

* 新增會員
* 修改會員資料
* 表單驗證

---

### 8. Member Management（會員管理）

![MemberList](images/member-list.png)

會員資料管理頁面。

功能：

* 查詢會員
* 修改會員
* 刪除會員
* CRUD 管理

---

## System Flow

```text
首頁
 │
 ├── 會員登入
 │       │
 │       └── 商品列表
 │               │
 │               ├── 加入購物車
 │               │
 │               └── 購物車
 │                       │
 │                       └── 結帳完成
 │
 └── 會員註冊
```
images/
├── home.png
├── login.png
├── register.png
├── products.png
├── cart.png
├── checkout-success.png
├── member-form.png
└── member-list.png

## ER Diagram

目前資料庫包含兩個主要資料表：

- `member`：會員資料
- `product`：商品資料

```mermaid
erDiagram
    MEMBER {
        INT id PK
        VARCHAR name
        VARCHAR username UK
        VARCHAR password
        VARCHAR address
        VARCHAR phone
        TIMESTAMP created_at
    }

    PRODUCT {
        INT id PK
        VARCHAR name
        INT price
        INT stock
        VARCHAR description
    }
```

### Table Description

| Table | Description |
|---|---|
| `member` | 儲存會員基本資料、登入帳號與加密後密碼 |
| `product` | 儲存商品名稱、價格、庫存與商品描述 |

> Note:  
> 目前購物車資料是使用 Session 暫存，尚未建立 `cart` 或 `order` 資料表。

此專案為 Java Web MVC 架構學習作品，展示會員系統、商品管理與購物車功能的完整開發流程。
