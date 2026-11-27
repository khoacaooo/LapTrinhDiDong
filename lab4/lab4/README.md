# Lab 3: Ứng dụng tính tiền Tip (Tip Time App)

Dự án Android mô phỏng giao diện tính tiền Tip (Calculate Tip) theo giáo trình **Android Basics with Compose (Google)** bằng ngôn ngữ **Kotlin** và **Jetpack Compose**.

---

## 📸 Giao diện ứng dụng
- **Calculate Tip**: Tiêu đề ứng dụng
- **Bill Amount**: Ô nhập số tiền hóa đơn kèm biểu tượng tờ tiền
- **Tip Percentage**: Ô nhập phần trăm tiền tip kèm biểu tượng `%`
- **Round up tip?**: Nút gạt Switch bật/tắt làm tròn số tiền tip lên số nguyên gần nhất
- **Tip Amount: $0.00**: Hiển thị số tiền tip được định dạng tiền tệ USD (`$0.00`)

---

## 📂 Danh sách file đã tạo
- [lab3.kt](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/lab3.kt): File mã nguồn Kotlin hoàn chỉnh theo yêu cầu.
- [MainActivity.kt](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/MainActivity.kt): Mã nguồn sẵn sàng dán vào `MainActivity.kt` trong Android Studio.
- [res/drawable/money.xml](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/res/drawable/money.xml): Vector biểu tượng tờ tiền mặt.
- [res/drawable/percent.xml](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/res/drawable/percent.xml): Vector biểu tượng phần trăm.
- [res/values/strings.xml](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/res/values/strings.xml): Khai báo chuỗi tài nguyên.

---

## 🚀 Hướng dẫn mở và chạy trên Android Studio

### Cách 1: Dán trực tiếp vào dự án Jetpack Compose có sẵn
1. Mở dự án Android Studio của bạn (chọn loại **Empty Activity** với Jetpack Compose).
2. Mở file `MainActivity.kt`.
3. Sao chép toàn bộ nội dung từ file [lab3.kt](file:///C:/Users/ADMIN/.gemini/antigravity/scratch/lab3/lab3.kt) (chú ý giữ lại dòng `package ...` ở đầu file cho khớp với package dự án của bạn).
4. Nhấn nút **Split** hoặc **Design** ở góc trên bên phải để xem màn hình Preview (`TipTimeLayoutPreview`).
5. Bấm nút **Run** (biểu tượng tam giác xanh) để chạy ứng dụng trên máy ảo hoặc thiết bị thật.

### Cách 2: Tạo dự án mới trong Android Studio
1. Chọn **New Project** -> **Empty Activity** (có logo Compose).
2. Đặt tên: `Tip Time` hoặc `Lab 3`.
3. Language: **Kotlin**.
4. Minimum SDK: **API 24** (hoặc cao hơn).
5. Sau khi Gradle tải xong, copy code trong `lab3.kt` vào `MainActivity.kt`.
