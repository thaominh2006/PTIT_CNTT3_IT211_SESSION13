package ra.edu.session13.service;

import ra.edu.session13.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    Book patchBook(Long id, Book book);
    void deleteBook(Long id);
}