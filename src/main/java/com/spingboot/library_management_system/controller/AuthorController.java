package com.spingboot.library_management_system.controller;

import com.spingboot.library_management_system.dto.response.BookResponseDTO;
import com.spingboot.library_management_system.entity.Author;
import com.spingboot.library_management_system.entity.Book;
import com.spingboot.library_management_system.service.AuthorService;
import com.spingboot.library_management_system.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private AuthorService authorService;
    private BookService bookService;

    public AuthorController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Author> addAuthor(@RequestBody Author author) {
        Author response = authorService.saveAuthor(author);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{authorId}")
    public ResponseEntity<Author> getAuthor(@PathVariable("authorId") Long authorId) {
        Author author = authorService.getAuthorById(authorId);
        return ResponseEntity.status(HttpStatus.OK).body(author);
    }

    @GetMapping("/{authorId}/books")
    public ResponseEntity<Page<BookResponseDTO>> getBooksByAuthorId(@PathVariable("authorId") Long authorId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortOrder) {
        Sort.Direction direction = sortOrder.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page,size,Sort.by(direction, sortBy));

        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBooksByAuthorId(authorId,pageable));
    }

}
