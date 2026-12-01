-- F1. Lệnh CREATE TABLE refunds (xem đề). Chỉ tạo bảng refunds, không sửa bảng có sẵn.
create table refunds (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL UNIQUE,
    amount BIGINT NOT NULL CHECK (amount > 0),
    reason VARCHAR(200) NOT NULL,
    status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);