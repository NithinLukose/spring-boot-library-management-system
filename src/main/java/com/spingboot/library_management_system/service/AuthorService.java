package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.entity.Author;
import com.spingboot.library_management_system.exception.AuthorExceptions.AuthorNotFoundException;
import com.spingboot.library_management_system.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {

    private AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    @Transactional(readOnly = true)
    public Author getAuthorById(Long authorId) {
        return authorRepository.findById(authorId).orElseThrow(()-> new AuthorNotFoundException("Author " + authorId + " not found"));
    }
}
