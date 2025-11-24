# Bài 2: Gmail App

## Mô tả
Ứng dụng hiển thị danh sách email giống Gmail với:
- Danh sách email với avatar màu sắc
- Thông tin người gửi, tiêu đề, preview
- Thời gian nhận email
- Chức năng đánh dấu sao (star)
- Nút Compose (FAB)

## Chức năng chi tiết
1. **Hiển thị danh sách email**: RecyclerView với nhiều email
2. **Avatar tròn**: Hiển thị chữ cái đầu của tên người gửi với màu nền đa dạng
3. **Star email**: Nhấn vào icon sao để đánh dấu/bỏ đánh dấu
4. **Floating Action Button**: Nút compose ở góc phải dưới

## Cấu trúc dự án
```
Bai2_GmailApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/gmailapp/
│   │       │   ├── MainActivity.kt
│   │       │   ├── Email.kt
│   │       │   └── EmailAdapter.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   └── item_email.xml
│   │       │   ├── drawable/
│   │       │   │   ├── ic_star_outline.xml
│   │       │   │   ├── ic_star_filled.xml
│   │       │   │   ├── ic_edit.xml
│   │       │   │   └── circle_background.xml
│   │       │   └── values/
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## Cách chạy
1. Mở Android Studio
2. Chọn "Open an Existing Project"
3. Chọn thư mục `Bai2_GmailApp`
4. Đợi Gradle sync hoàn tất
5. Nhấn Run (Shift+F10)

## Yêu cầu hệ thống
- Android Studio Flamingo trở lên
- Gradle 8.1.0
- Kotlin 1.9.0
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
