package com.booklibrarymanagement.controller;

import com.booklibrarymanagement.entity.Book;
import com.booklibrarymanagement.exception.BookNotFoundException;
import com.booklibrarymanagement.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllBooks_success() throws Exception {
        List<Book> books = List.of(new Book(1L, "Java", "James", "Programming", 10));

        when(bookService.getAllBooks()).thenReturn(books);

        mockMvc.perform(get("/api/books")).andExpect(status().isOk()).andExpect(jsonPath("$[0].title").value("Java"));
    }

    @Test
    void getBookById_found() throws Exception {
        Book book = new Book(1L, "Java", "James", "Programming", 10);

        when(bookService.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/books/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getBookById_notFound() throws Exception {
        when(bookService.getBookById(1L)).thenThrow(new BookNotFoundException("Book not found with id: 1"));

        mockMvc.perform(get("/api/books/1")).andExpect(status().isNotFound());
    }

    @Test
    void createBook_success() throws Exception {
        Book requestBook = new Book(null, "Java", "James", "Programming", 10);

        Book responseBook = new Book(1L, "Java", "James", "Programming", 10);

        when(bookService.createBook(any(Book.class))).thenReturn(responseBook);

        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestBook))).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));
    }
}