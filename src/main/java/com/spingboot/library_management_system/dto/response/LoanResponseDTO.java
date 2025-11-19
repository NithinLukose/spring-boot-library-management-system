package com.spingboot.library_management_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanResponseDTO {
    String message;
    Long loanId;
    LocalDate checkoutDate;
    Long bookId;
    Long memberId;
    LocalDate dueDate;
}
