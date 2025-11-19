package com.spingboot.library_management_system.controller;

import com.spingboot.library_management_system.dto.request.BookRequestDTO;
import com.spingboot.library_management_system.dto.response.BookResponseDTO;
import com.spingboot.library_management_system.entity.Book;
import com.spingboot.library_management_system.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_LIBRARIAN')")
    public ResponseEntity<Book> addBook(@Valid  @RequestBody BookRequestDTO bookRequestDTO) {
        Book response = bookService.saveBook(bookRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponseDTO> getBook(@PathVariable("bookId") Long bookId) {
        BookResponseDTO responseDTO = bookService.getBookByIdWithUsingJoinFetch(bookId);
        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }
}
