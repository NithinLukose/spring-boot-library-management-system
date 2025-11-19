package com.spingboot.library_management_system.controller;

import com.spingboot.library_management_system.dto.response.LoanResponseDTO;
import com.spingboot.library_management_system.entity.Loan;
import com.spingboot.library_management_system.service.LoanService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
@AllArgsConstructor
public class LoanController {

    private LoanService loanService;

    @PostMapping("/checkout")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<LoanResponseDTO> checkOutBook(@RequestParam Long bookId, @RequestParam Long memberId){
        LoanResponseDTO loan = loanService.checkoutBook(bookId, memberId);
        return ResponseEntity.ok().body(loan);
    }

    @PostMapping("/return")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<String> returnBook(@RequestParam Long loanId) {
        loanService.returnBook(loanId);
        return ResponseEntity.ok().body("success");
    }
}
