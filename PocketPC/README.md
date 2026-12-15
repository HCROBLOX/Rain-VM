# PocketPC – máy ảo x86 cho Android

Ứng dụng Android chạy máy ảo x86 ngay trên điện thoại, **không cần mạng, không cần root, miễn phí**.
Bên trong là một WebView nạp bộ giả lập [v86](https://github.com/copy/v86) (BSD-2) và giao diện
đặt sẵn trong `app/src/main/assets/`, nên mọi thứ chạy cục bộ và không gửi dữ liệu đi đâu.

## Build APK bằng GitHub Actions

1. Tạo repository mới trên GitHub, đẩy toàn bộ thư mục này lên nhánh `main`.
2. Mở tab **Actions** → workflow **Build APK** sẽ tự chạy (hoặc bấm *Run workflow*).
3. Khi chạy xong, mở lần chạy đó, tải **PocketPC-apk** ở mục *Artifacts*, giải nén ra `PocketPC.apk`.
4. Chép `PocketPC.apk` vào điện thoại, mở và cho phép *Cài ứng dụng không rõ nguồn gốc*.

Muốn có bản trong mục **Releases**, đẩy một tag:

```bash
git tag v1.0 && git push origin v1.0
```

## Build trên máy tính (tùy chọn)

Cần JDK 17, Android SDK 34 và Gradle 8.7:

```bash
gradle assembleRelease
# kết quả: app/build/outputs/apk/release/app-release.apk
```

## Cách dùng

1. Mở app, chọn tệp **ISO** (hoặc ổ cứng `.img`, đĩa mềm).
2. Chọn RAM, bấm **Chạy máy ảo**.
3. Chạm một ngón để di chuột, chạm nhanh để bấm trái, chạm hai ngón để bấm phải.
   Nút **Bàn phím** hiện bàn phím cùng các phím đặc biệt.

## Hệ điều hành chạy được

v86 là máy x86 **32-bit**, giả lập bằng phần mềm nên không nhanh.

| Chạy tốt | Chạy chậm | Không chạy |
|---|---|---|
| Windows 95/98/ME/2000, DOS, KolibriOS, Linux 32-bit nhẹ (Tiny Core, Alpine x86) | Windows XP, ReactOS | Windows 10/11, Ubuntu hiện đại (cần CPU 64-bit) |

## Giới hạn

- Tệp ISO được nạp hết vào RAM, nên dùng ISO dưới khoảng 700 MB.
- Dữ liệu trong máy ảo mất khi thoát app. “Lưu nhanh” chỉ giữ trong lúc app còn mở.
- Chưa có mạng cho máy ảo.
- APK ký bằng khóa debug. Muốn đăng lên cửa hàng, hãy tạo keystore riêng.

## Giấy phép bên thứ ba

v86 (BSD-2-Clause), Font Awesome Free (SIL OFL / CC BY 4.0 / MIT), Be Vietnam Pro (SIL OFL).
Tệp giấy phép nằm trong `app/src/main/assets/`.
