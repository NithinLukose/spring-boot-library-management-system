package com.spingboot.library_management_system.repository;

import com.spingboot.library_management_system.entity.BookInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookInventoryRepository extends JpaRepository<BookInventory, Long> {

    Optional<BookInventory> findByBookId(Long bookId);
}
