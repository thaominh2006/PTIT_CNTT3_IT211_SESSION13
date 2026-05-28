package ra.edu.session13.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Khong tim thay sach voi ID: " + id);
    }

    public BookNotFoundException(String message) {
        super(message);
    }
}