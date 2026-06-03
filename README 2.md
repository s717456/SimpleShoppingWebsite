# SimpleShoppingWebsite 簡易購物網站

這是一個適合初學者練習的 Java Web 購物網站專案，使用 **JDK 17 + MySQL 8.0 + Eclipse Dynamic Web Project + Tomcat 10.0**，架構依照 **MVC + DAO Pattern**。

## 一、功能

- 會員註冊
- 會員登入 / 登出
- 會員管理 CRUD
  - 新增會員
  - 查詢會員列表
  - 修改會員
  - 刪除會員
- 商品列表
- 購物車
  - 加入購物車
  - 修改數量
  - 移除商品
  - 結帳後清空購物車

## 二、專案結構

```text
SimpleShoppingWebsite
├── pom.xml
├── sql
│   └── simple_shop.sql
└── src
    └── main
        ├── java
        │   └── backEnd
        │       ├── entity
        │       │   ├── Member.java
        │       │   ├── Product.java
        │       │   └── CartItem.java
        │       ├── dao
        │       │   ├── MemberDao.java
        │       │   ├── ProductDao.java
        │       │   └── impl
        │       │       ├── MemberDaoImpl.java
        │       │       └── ProductDaoImpl.java
        │       ├── controller
        │       │   ├── LoginController.java
        │       │   ├── RegisterController.java
        │       │   ├── MemberListController.java
        │       │   ├── MemberCreateController.java
        │       │   ├── MemberUpdateController.java
        │       │   ├── MemberDeleteController.java
        │       │   ├── ProductListController.java
        │       │   ├── CartAddController.java
        │       │   ├── CartViewController.java
        │       │   ├── CartUpdateController.java
        │       │   ├── CartRemoveController.java
        │       │   └── CheckoutController.java
        │       └── util
        │           ├── DbConnection.java
        │           ├── PasswordUtil.java
        │           └── CartUtil.java
        ├── resources
        │   └── db.properties
        └── webapp
            ├── index.jsp
            ├── assets
            │   └── style.css
            ├── WEB-INF
            │   └── web.xml
            └── frontEnd
                ├── products.jsp
                ├── login.jsp
                ├── register.jsp
                ├── memberList.jsp
                ├── memberForm.jsp
                ├── cart.jsp
                ├── checkoutSuccess.jsp
                └── common
                    ├── header.jsp
                    └── footer.jsp
```

## 三、資料庫設定

1. 打開 MySQL Workbench 或 phpMyAdmin。
2. 執行：

```sql
sql/simple_shop.sql
```

3. 修改資料庫連線設定：

檔案位置：

```text
src/main/resources/db.properties
```

預設內容：

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/simple_shop?useSSL=false&serverTimezone=Asia/Taipei&characterEncoding=utf8&allowPublicKeyRetrieval=true
db.user=root
db.password=1234
```

如果你的 MySQL 密碼不是 `1234`，請改成你自己的密碼。

## 四、Eclipse 匯入方式

建議使用 Maven 匯入，因為專案已經包含 `pom.xml`，會自動下載 MySQL Driver 與 Servlet API。

1. Eclipse 選擇：`File` → `Import`
2. 選擇：`Maven` → `Existing Maven Projects`
3. 選擇本專案資料夾 `SimpleShoppingWebsite`
4. 等待 Maven 下載套件
5. 對專案按右鍵：`Run As` → `Run on Server`
6. 選擇 Tomcat 10.0

## 五、執行網址

```text
http://localhost:8080/SimpleShoppingWebsite/
```

或：

```text
http://localhost:8080/SimpleShoppingWebsite/products
```

## 六、測試帳號

```text
帳號：admin
密碼：1234
```

另一組：

```text
帳號：test
密碼：1234
```

## 七、MVC 對應說明

### Model

`backEnd/entity`

- `Member.java`
- `Product.java`
- `CartItem.java`

### DAO Pattern

`backEnd/dao`

- `MemberDao.java`
- `ProductDao.java`

`backEnd/dao/impl`

- `MemberDaoImpl.java`
- `ProductDaoImpl.java`

### Controller

`backEnd/controller`

- Servlet Controller，負責接收請求、呼叫 DAO、轉發 JSP。

### View

`src/main/webapp/frontEnd`

- JSP 頁面，負責顯示資料與表單。

## 八、注意事項

- Tomcat 10 使用 `jakarta.servlet.*`，不是舊版 `javax.servlet.*`。
- 本範例密碼使用 SHA-256 雜湊，比純文字好，但正式專案建議使用 BCrypt。
- 本範例購物車存在 Session，重開瀏覽器或登出後資料可能消失。
- 本範例結帳只清空購物車，還沒有建立訂單與訂單明細資料表。
