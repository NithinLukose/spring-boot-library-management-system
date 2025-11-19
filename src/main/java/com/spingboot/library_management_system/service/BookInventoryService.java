package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.dto.request.BookInventoryRequestDTO;
import com.spingboot.library_management_system.dto.response.BookInventoryResponseDTO;
import com.spingboot.library_management_system.entity.BookInventory;
import com.spingboot.library_management_system.exception.BookExceptions.BookNotFoundException;
import com.spingboot.library_management_system.repository.BookInventoryRepository;
import com.spingboot.library_management_system.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookInventoryService {

    private BookInventoryRepository bookInventoryRepository;
    private BookRepository bookRepository;

    public BookInventoryService(BookInventoryRepository bookInventoryRepository,  BookRepository bookRepository) {
        this.bookInventoryRepository = bookInventoryRepository;
        this.bookRepository =  bookRepository;
    }

    @Transactional
    public BookInventoryResponseDTO saveBookStockInInventory(BookInventoryRequestDTO  bookInventoryRequestDTO) {
        if(!bookRepository.existsById(bookInventoryRequestDTO.getBookId())){
            throw new BookNotFoundException("Book " +  bookInventoryRequestDTO.getBookId() + " not found");
        }
        BookInventory bookInventory = new BookInventory();
        bookInventory.setBook(bookRepository.getReferenceById(bookInventoryRequestDTO.getBookId()));
        bookInventory.setTotalStock(bookInventoryRequestDTO.getTotalStock());
        bookInventory.setAvailableStock(bookInventoryRequestDTO.getAvailableStock());
        bookInventoryRepository.save(bookInventory);
        return convertToDTO(bookInventory);
    }

    public BookInventoryResponseDTO convertToDTO(BookInventory bookInventory) {
        BookInventoryResponseDTO bookInventoryResponseDTO = new BookInventoryResponseDTO();
        bookInventoryResponseDTO.setBookId(bookInventory.getBook().getId());
        bookInventoryResponseDTO.setTotalStock(bookInventory.getTotalStock());
        bookInventoryResponseDTO.setAvailableStock(bookInventory.getAvailableStock());
        return bookInventoryResponseDTO;
    }

}
