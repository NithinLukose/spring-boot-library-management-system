package com.spingboot.library_management_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookInventoryResponseDTO {

    private Long bookId;
    private Long totalStock;
    private Long availableStock;
}
