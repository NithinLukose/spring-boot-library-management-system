package com.spingboot.library_management_system.controller;

import com.spingboot.library_management_system.dto.request.BookInventoryRequestDTO;
import com.spingboot.library_management_system.dto.response.BookInventoryResponseDTO;
import com.spingboot.library_management_system.service.BookInventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookInventory")
public class BookInventoryController {

    private BookInventoryService bookInventoryService;

    public BookInventoryController(BookInventoryService bookInventoryService) {
        this.bookInventoryService = bookInventoryService;
    }

    @PostMapping
    public ResponseEntity<BookInventoryResponseDTO> saveBookStockInInventory(@RequestBody BookInventoryRequestDTO bookInventoryRequestDTO){
        BookInventoryResponseDTO bookInventoryResponseDTO = bookInventoryService.saveBookStockInInventory(bookInventoryRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookInventoryResponseDTO);
    }
}
