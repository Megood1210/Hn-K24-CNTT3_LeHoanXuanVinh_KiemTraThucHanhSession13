package com.booklibrarymanagement.service;

import com.booklibrarymanagement.entity.Book;
import com.booklibrarymanagement.exception.BookNotFoundException;
import com.booklibrarymanagement.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_returnList() {
        List<Book> books = List.of(new Book(1L, "Java", "James", "Programming", 10), new Book(2L, "Spring", "Rod", "Programming", 5));

        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertThat(result).hasSize(2);

        verify(bookRepository).findAll();
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Java", "James", "Programming", 10);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(1L)).isInstanceOf(BookNotFoundException.class).hasMessage("Book not found with id: 1");
    }

    @Test
    void createBook_success() {
        Book book = new Book(null, "Java", "James", "Programming", 10);

        Book savedBook = new Book(1L, "Java", "James", "Programming", 10);

        when(bookRepository.save(book)).thenReturn(savedBook);

        Book result = bookService.createBook(book);

        assertThat(result.getId()).isEqualTo(1L);

        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.deleteBook(1L)).isInstanceOf(BookNotFoundException.class);

        verify(bookRepository, never()).delete(any());
    }
}