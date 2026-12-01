package vn.rikkei.cinemabox.booking;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateBookingRequest(
        @NotNull(message = "Khách hàng là bắt buộc") Long customerId,
        @NotNull(message = "Suất chiếu là bắt buộc") Long showtimeId,
        @NotNull(message = "Số vé là bắt buộc")
        @Min(value = 1, message = "Số vé tối thiểu là 1")
        @Max(value = 5, message = "Số vé tối đa là 5")
        Integer quantity) {
}
