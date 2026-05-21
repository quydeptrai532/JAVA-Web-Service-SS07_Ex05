# Thiết kế Sơ đồ phân lớp - Cỗ máy giám sát tập trung

Để đảm bảo tầng Service sạch tuyệt đối, hệ thống được thiết kế qua 4 chốt chặn theo mô hình Hành tây (Onion Architecture / AOP Interceptor):

### Sơ đồ luồng dữ liệu (Data Flow)
1. **[Client]** -----(Gửi Request)-----> **[Controller]**
2. **[Controller]**: Chỉ làm nhiệm vụ mở cửa nhận HTTP Request, bóc tách tham số và gọi Service. Không chứa logic nghiệp vụ.
3. **[AOP - Aspect]**: "Lính gác" đứng trước Service. Mọi Request phải đi qua đây để:
    - *Bẫy dữ liệu:* Tiền âm? Ví ngắn? -> Chặn đứng, ném `InvalidAmountException` / `InvalidAddressException`.
    - *Kiểm soát rủi ro:* Tiền > 10,000$? -> Chặn đứng, ném `HighRiskException`.
    - *Ghi log:* Lưu vết toàn bộ thông tin giao dịch vào hệ thống.
4. **[Service]**: Chỉ được phép chạy khi "Lính gác AOP" mở cửa. Chứa duy nhất 1 dòng code cập nhật số dư/database.
5. **[GlobalExceptionHandler]**: "Thùng rác thông minh". Hứng mọi Exception bị ném ra từ AOP hoặc Service, bọc chúng lại thành một khối JSON chuẩn mực với HTTP Status 400 để trả về cho Client.