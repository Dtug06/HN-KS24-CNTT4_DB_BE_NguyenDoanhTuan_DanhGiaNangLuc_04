package vn.rikkei.cinemabox.customer;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException() {
        super("Email đã tồn tại");
    }
}
