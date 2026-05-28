package ra.edu.session13.service;

import ra.edu.session13.entity.Book;
import ra.edu.session13.exception.BookNotFoundException;
import ra.edu.session13.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        log.debug("Lay danh sach tat ca sach");
        List<Book> books = bookRepository.findAll();
        log.info("Lay thanh cong {} sach", books.size());
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        log.debug("Tim sach voi ID: {}", id);
        return bookRepository.findById(id)
                .map(book -> {
                    log.info("Tim thay sach voi ID: {}", id);
                    return book;
                })
                .orElseThrow(() -> {
                    log.error("Khong tim thay sach voi ID: {}", id);
                    return new BookNotFoundException(id);
                });
    }

    @Override
    public Book createBook(Book book) {
        log.debug("Tao sach moi: {}", book.getTitle());
        Book savedBook = bookRepository.save(book);
        log.info("Tao thanh cong sach voi ID: {}", savedBook.getId());
        return savedBook;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        log.debug("Cap nhat toan bo sach voi ID: {}", id);
        Book existingBook = getBookById(id);
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setCategory(book.getCategory());
        existingBook.setQuantity(book.getQuantity());
        Book updatedBook = bookRepository.save(existingBook);
        log.info("Cap nhat thanh cong sach voi ID: {}", id);
        return updatedBook;
    }

    @Override
    public Book patchBook(Long id, Book book) {
        log.debug("Cap nhat mot phan sach voi ID: {}", id);
        Book existingBook = getBookById(id);
        if (book.getTitle() != null) {
            existingBook.setTitle(book.getTitle());
        }
        if (book.getAuthor() != null) {
            existingBook.setAuthor(book.getAuthor());
        }
        if (book.getCategory() != null) {
            existingBook.setCategory(book.getCategory());
        }
        if (book.getQuantity() != null) {
            existingBook.setQuantity(book.getQuantity());
        }
        Book patchedBook = bookRepository.save(existingBook);
        log.info("Cap nhat mot phan thanh cong sach voi ID: {}", id);
        return patchedBook;
    }

    @Override
    public void deleteBook(Long id) {
        log.debug("Xoa sach voi ID: {}", id);
        getBookById(id);
        bookRepository.deleteById(id);
        log.info("Xoa thanh cong sach voi ID: {}", id);
    }
}