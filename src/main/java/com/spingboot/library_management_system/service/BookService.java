package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.dto.request.BookRequestDTO;
import com.spingboot.library_management_system.dto.response.BookResponseDTO;
import com.spingboot.library_management_system.entity.Author;
import com.spingboot.library_management_system.entity.Book;
import com.spingboot.library_management_system.exception.BookExceptions.BookNotFoundException;
import com.spingboot.library_management_system.repository.AuthorRepository;
import com.spingboot.library_management_system.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private BookRepository bookRepository;
    private AuthorRepository authorRepository;
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Book saveBook(BookRequestDTO bookRequest) {
        Author author =  authorRepository.findById(bookRequest.getAuthorId()).get();

        Book book = new Book();
        book.setAuthor(author);
        book.setBookName(bookRequest.getTitle());
        return bookRepository.save(book);
    }

    @Transactional(readOnly = true)
    public BookResponseDTO getBookByIdWithoutUsingJoinFetch(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(()->new BookNotFoundException("Book " + id + " not found"));
        BookResponseDTO bookResponseDTO = new BookResponseDTO();
        Author author = book.getAuthor();
        bookResponseDTO.setBookName(book.getBookName());
        bookResponseDTO.setBookId(book.getId());
        bookResponseDTO.setBookAuthor(author!=null?author.getName():"");
        return bookResponseDTO;
    }

    @Transactional(readOnly = true)
    public BookResponseDTO getBookByIdWithUsingJoinFetch(Long id) {
        Book book = bookRepository.findByBookIdWithAuthor(id).orElseThrow(()->new BookNotFoundException("Book " + id + " not found"));
        BookResponseDTO bookResponseDTO = new BookResponseDTO();
        bookResponseDTO.setBookName(book.getBookName());
        bookResponseDTO.setBookId(book.getId());
        bookResponseDTO.setBookAuthor(book.getAuthor().getName());
        return bookResponseDTO;
    }

    @Transactional(readOnly = true)
    public Page<BookResponseDTO> getBooksByAuthorId(Long id, Pageable pageable) {
        Page<Book> bookPage = bookRepository.findByAuthorId(id,pageable);
        return bookPage.map((book )->{
            return convertToDTO(book, false);
        });
    }

    private BookResponseDTO convertToDTO(Book book, Boolean isAuthorRequired) {
        BookResponseDTO bookResponseDTO = new BookResponseDTO();
        bookResponseDTO.setBookName(book.getBookName());
        bookResponseDTO.setBookId(book.getId());
        if(isAuthorRequired){
            bookResponseDTO.setBookAuthor(book.getAuthor().getName());
        }
        return bookResponseDTO;
    }
}
