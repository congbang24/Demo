# Student Management

Ứng dụng quản lý sinh viên bằng Java, chạy trên console. Dự án cho phép nhập, hiển thị và lưu trữ thông tin sinh viên vào file CSV.

## Mục tiêu

Dự án này nhằm minh họa cách xây dựng một ứng dụng Java quản lý dữ liệu đơn giản theo kiến trúc phân lớp:
- Model: đại diện cho đối tượng sinh viên
- DAO: thao tác với dữ liệu
- Service: xử lý nghiệp vụ
- Menu: điều hướng giao diện console

## Tính năng hiện có

- Hiển thị danh sách sinh viên
- Thêm sinh viên mới
- Kiểm tra dữ liệu nhập vào: số điện thoại, email, GPA
- Lưu dữ liệu vào file CSV tại [data/students.csv](data/students.csv)

## Cấu trúc thư mục

- [src/main](src/main): lớp khởi động chương trình
- [src/menu](src/menu): các menu điều hướng
- [src/model](src/model): lớp Student và enum Gender
- [src/dao](src/dao): truy cập dữ liệu
- [src/service](src/service): xử lý logic nghiệp vụ
- [src/util](src/util): các lớp tiện ích như nhập liệu, validate, file I/O
- [data](data): dữ liệu lưu trữ dưới dạng CSV

## Cách chạy

### Với IDE
- Mở project trong VS Code hoặc Eclipse
- Chạy file [src/main/Main.java](src/main/Main.java)

### Với terminal
- Biên dịch project bằng Java Compiler
- Chạy lớp Main

Ví dụ:
```bash
javac -d bin $(find src -name "*.java")
java -cp bin main.Main
```

> Nếu bạn đang dùng Windows và IDE hỗ trợ Java, cách chạy đơn giản nhất là chạy file Main.java trực tiếp.

## Ghi chú

Một số mục trong menu như tìm kiếm, sắp xếp và thống kê hiện đang chưa được triển khai đầy đủ, nhưng cấu trúc dự án đã sẵn sàng để mở rộng.
