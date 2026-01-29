# Hướng Dẫn Cài Đặt Project

## Yêu cầu hệ thống
- JDK 25 hoặc cao hơn
- PostgreSQL 17.x
- Maven 3.6+

## Các bước cài đặt

### 1. Cài đặt JDK 25
- Tải JDK 25 từ trang chủ Oracle hoặc OpenJDK
- Cài đặt và thiết lập biến môi trường `JAVA_HOME`

### 2. Cài đặt PostgreSQL
- Tải và cài đặt PostgreSQL từ https://www.postgresql.org/download/
- Trong quá trình cài đặt, nhớ username và password (mặc định: `admin`/`password`)

### 3. Tạo Database
Mở PostgreSQL command line (psql) và chạy:
```sql
CREATE USER admin WITH PASSWORD 'password';
CREATE DATABASE postgres;
GRANT ALL PRIVILEGES ON DATABASE postgres TO admin;
```

### 4. Import Database
```bash
psql -U admin -d postgres -f SQL_Script_CongNgheJaVa_Nhom3_UngDungQuanLyCuaHang.sql
```

### 5. Cấu hình kết nối Database
Mở file `src/main/java/dataprovider/DataProvider.java` và kiểm tra:
```java
String strServer = "localhost";
String strDatabase = "postgres";
// username: admin
// password: password
```
Nếu bạn dùng username/password khác, hãy sửa lại trong file này.

### 6. Build và chạy Project

#### Cách 1: Dùng Maven Command
```bash
# Build project
mvn clean install

# Chạy ứng dụng
mvn exec:java
```

#### Cách 2: Dùng IDE (NetBeans/IntelliJ/Eclipse)
- Mở IDE
- Import project dưới dạng Maven Project
- Chọn file `pom.xml`
- Chạy class `com.main.Main.java`

## Xử lý lỗi thường gặp

### Lỗi kết nối database
- Kiểm tra PostgreSQL đã chạy chưa
- Kiểm tra username/password trong `DataProvider.java`
- Kiểm tra port 5432

### Lỗi Maven
```bash
mvn clean
mvn install -U
```

### Lỗi JDK version
- Kiểm tra JDK version: `java -version`
- Đảm bảo dùng JDK 25

## Thông tin đăng nhập
(Nếu có màn hình login, thêm thông tin tài khoản mặc định ở đây)

---
Mọi thắc mắc liên hệ: Nhóm 3 - Công Nghệ Java
