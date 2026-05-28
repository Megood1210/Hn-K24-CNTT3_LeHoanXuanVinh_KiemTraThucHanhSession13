package com.booklibrarymanagement.service;

import com.booklibrarymanagement.entity.Book;
import com.booklibrarymanagement.exception.BookNotFoundException;
import com.booklibrarymanagement.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.debug("Getting all books");

        List<Book> books = bookRepository.findAll();

        log.info("Fetched {} books", books.size());

        return books;
    }

    public Book getBookById(Long id) {
        log.debug("Getting book by id: {}", id);

        return bookRepository.findById(id).orElseThrow(() -> {
            log.error("Book not found: {}", id);

            return new BookNotFoundException("Book not found with id: " + id);
        });
    }

    public Book createBook(Book book) {
        log.debug("Creating book: {}", book);

        Book savedBook = bookRepository.save(book);

        log.info("Book created with id {}", savedBook.getId());

        return savedBook;
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);

        existingBook.setTitle(updatedBook.getTitle());

        existingBook.setAuthor(updatedBook.getAuthor());

        existingBook.setCategory(updatedBook.getCategory());

        existingBook.setQuantity(updatedBook.getQuantity());

        Book savedBook = bookRepository.save(existingBook);

        log.info("Book updated id={}", id);

        return savedBook;
    }

    public Book patchBook(Long id, Map<String, Object> updates) {
        Book book = getBookById(id);

        if (updates.containsKey("title")) {
            book.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            book.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("category")) {
            book.setCategory((String) updates.get("category"));
        }

        if (updates.containsKey("quantity")) {
            book.setQuantity((Integer) updates.get("quantity"));
        }

        Book savedBook = bookRepository.save(book);

        log.info("Book patched id={}", id);

        return savedBook;
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);

        bookRepository.delete(book);

        log.info("Deleted book id={}", id);
    }
}