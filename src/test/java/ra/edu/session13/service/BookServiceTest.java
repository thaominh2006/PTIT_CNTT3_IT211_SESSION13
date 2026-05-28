package ra.edu.session13.service;

import ra.edu.session13.entity.Book;
import ra.edu.session13.exception.BookNotFoundException;
import ra.edu.session13.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = new Book(1L, "Java Basic", "Nguyen Van A", "Programming", 10);
        book2 = new Book(2L, "Spring Boot", "Tran Thi B", "Framework", 5);
    }

    @Test
    void getAllBooks_returnList() {
        List<Book> expectedBooks = Arrays.asList(book1, book2);
        when(bookRepository.findAll()).thenReturn(expectedBooks);

        List<Book> actualBooks = bookService.getAllBooks();

        assertThat(actualBooks).hasSize(2);
        assertThat(actualBooks).containsExactly(book1, book2);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Book foundBook = bookService.getBookById(1L);

        assertThat(foundBook).isNotNull();
        assertThat(foundBook.getId()).isEqualTo(1L);
        assertThat(foundBook.getTitle()).isEqualTo("Java Basic");
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(999L))
                .isInstanceOf(BookNotFoundException.class)
                .hasMessage("Khong tim thay sach voi ID: 999");
        verify(bookRepository, times(1)).findById(999L);
    }

    @Test
    void createBook_success() {
        Book newBook = new Book(null, "Python", "Le Van C", "Programming", 8);
        Book savedBook = new Book(3L, "Python", "Le Van C", "Programming", 8);

        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        Book result = bookService.createBook(newBook);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(3L);
        assertThat(result.getTitle()).isEqualTo("Python");
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.deleteBook(999L))
                .isInstanceOf(BookNotFoundException.class)
                .hasMessage("Khong tim thay sach voi ID: 999");
        verify(bookRepository, never()).deleteById(anyLong());
    }
}