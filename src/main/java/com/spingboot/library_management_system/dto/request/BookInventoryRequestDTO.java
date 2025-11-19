package com.spingboot.library_management_system.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookInventoryRequestDTO {
    private Long bookId;
    private Long totalStock;
    private Long availableStock;
}
