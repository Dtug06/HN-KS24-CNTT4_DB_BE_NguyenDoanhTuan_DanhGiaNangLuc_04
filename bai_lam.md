# Bài làm CinemaBox – Database + Backend

Họ tên:Nguyễn Doanh Tuấn 
Mã sinh viên
Lớp:CNTT4

## Pha 1 (không dùng AI)

Tự đánh dấu phần đã xong trước mốc 1 (chỉ để GV tham khảo, không thay cho kết quả chấm):

- [ ] I1  - [x] I2  - [x] I3  - [ ] Endpoint GET /api/movies/{id}/showtimes
- [ ] F1  - [x] F2  - [x] F3  - [ ] API khách hàng (tạo, xem, danh sách, validate, lỗi)

Ghi chú (nếu có):

## Pha 2 (được dùng AI)

### Cách bạn chống bán vượt số ghế khi nhiều người đặt cùng lúc

Tôi dùng `PESSIMISTIC_WRITE` để khóa dòng suất chiếu trước khi kiểm tra số ghế trống. Yêu cầu đặt vé tiếp theo cho cùng suất chiếu sẽ chờ giao dịch trước kết thúc rồi mới đọc số ghế còn lại. Khi thử ba yêu cầu cùng mua một vé lúc chỉ còn hai ghế, hai yêu cầu thành công, một yêu cầu nhận lỗi 409 và số ghế còn lại bằng 0.

### Cách bạn hoàn tác khi thanh toán lỗi

Tôi đặt phần xử lý đặt vé trong một phương thức có `@Transactional` và gọi cổng thanh toán trước khi trừ ghế, lưu vé. Nếu thanh toán thất bại, cổng ném `PaymentFailedException`, giao dịch được hoàn tác và API trả `402 PAYMENT_FAILED`. Trong ca thử đặt 5 vé với tổng tiền 1.250.000 đồng, số ghế trống và số lượt đặt sau yêu cầu bằng với trước khi đặt.

### Test bạn đã viết (tên lớp, tên test, mỗi test kiểm tra điều gì)

Tôi nhờ AI viết và chạy tạm bốn test trong lớp `BookingVerificationTest`. Cả bốn đều đạt.

- `createsBookingAndAppliesGoldRate` kiểm tra việc tạo vé, trừ ghế, trả mã thanh toán và tính giá GOLD. Vé giá 85.001 đồng sau khi giảm 5% còn 80.750 đồng.
- `rejectsInvalidRequests` kiểm tra lỗi 400 khi thiếu trường hoặc đặt quá 5 vé, lỗi 404 khi thiếu khách hoặc suất chiếu, và lỗi 409 khi hết ghế.
- `refusedPaymentLeavesDataUnchanged` đối chiếu số ghế và số lượt đặt trước và sau khi cổng thanh toán từ chối.
- `concurrentRequestsDoNotOversell` kiểm tra ba yêu cầu đặt đồng thời khi suất chiếu chỉ còn hai ghế.

### Nhật ký dùng AI

| # | Bạn hỏi AI điều gì | AI gợi ý gì | Bạn giữ / sửa / bỏ, vì sao |
|---|---|---|---|
| 1 | Tôi nhờ AI đối chiếu mục 4.1 và 4.2 với đề 04. | AI sửa điều kiện lọc phim ở I1, chỉnh ràng buộc ở F1 và bổ sung API suất chiếu, khách hàng. | Tôi giữ cách lọc theo hai mã `T16` và `T18`. Khi chạy trên H2, kết quả có đủ ba phim và phim T18 đứng đầu theo yêu cầu. |
| 2 | Tôi nhờ AI làm API đặt vé theo cách cơ bản và giải thích cách kiểm tra. | AI dùng một transaction, khóa dòng suất chiếu và gọi cổng thanh toán trước khi ghi vé. | Tôi giữ cách này vì kết quả thử cho thấy chỉ hai trong ba yêu cầu mua được hai ghế cuối. Khi thanh toán thất bại, số ghế và số lượt đặt đều giữ nguyên. |
| 3 |  |  |  |
