package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.dto.response.LoanResponseDTO;
import com.spingboot.library_management_system.entity.Book;
import com.spingboot.library_management_system.entity.BookInventory;
import com.spingboot.library_management_system.entity.Loan;
import com.spingboot.library_management_system.exception.BookExceptions.BookNotFoundException;
import com.spingboot.library_management_system.exception.LoanException.BookAlreadyReturnedException;
import com.spingboot.library_management_system.exception.LoanException.LoanNotFoundException;
import com.spingboot.library_management_system.exception.MemberException.MemberNotFoundException;
import com.spingboot.library_management_system.exception.bookInventoryException.BookOutOfStockException;
import com.spingboot.library_management_system.exception.bookInventoryException.NoBookInInventoryException;
import com.spingboot.library_management_system.repository.BookInventoryRepository;
import com.spingboot.library_management_system.repository.BookRepository;
import com.spingboot.library_management_system.repository.LoanRepository;
import com.spingboot.library_management_system.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class LoanService {

    private BookInventoryRepository bookInventoryRepository;
    private LoanRepository  loanRepository;
    private BookRepository bookRepository;
    private MemberRepository memberRepository;

    public LoanService(BookInventoryRepository bookInventoryRepository, LoanRepository loanRepository, BookRepository bookRepository, MemberRepository memberRepository) {
        this.bookInventoryRepository = bookInventoryRepository;
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public LoanResponseDTO checkoutBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId).orElseThrow(()-> new BookNotFoundException("Book " + bookId + " not found"));
        BookInventory bookInventory = bookInventoryRepository.findByBookId(bookId).orElseThrow(()-> new NoBookInInventoryException("Book " + bookId + " not found in Inventory"));

        if(!memberRepository.existsById(memberId)) {
            throw new MemberNotFoundException("Member " + memberId + " not found");
        }

        if(bookInventory.getAvailableStock()<=0){
            throw new BookOutOfStockException("Book " + bookId + " is out of stock");
        }

        bookInventory.setAvailableStock(bookInventory.getAvailableStock()-1);
        bookInventoryRepository.save(bookInventory);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(memberRepository.getReferenceById(memberId));
        loan.setCheckoutDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusWeeks(2));

        loanRepository.save(loan);
        return convertDTO(loan);
    }

    @Transactional
    public void returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(()->new LoanNotFoundException("Loan not found"));
        if(loan.getReturnDate()!= null){
            throw new BookAlreadyReturnedException("Book Already Returned");
        }
        loan.setReturnDate(LocalDate.now());
        loanRepository.save(loan);

        BookInventory inventory = bookInventoryRepository.findByBookId(loan.getBook().getId()).orElseThrow(()->new NoBookInInventoryException("Book Not In Inventory"));
        inventory.setAvailableStock(inventory.getAvailableStock()+1);
        bookInventoryRepository.save(inventory);
    }

    public LoanResponseDTO convertDTO(Loan loan) {
        LoanResponseDTO loanResponseDTO = new LoanResponseDTO();
        loanResponseDTO.setBookId(loan.getBook().getId());
        loanResponseDTO.setMemberId(loan.getMember().getId());
        loanResponseDTO.setLoanId(loan.getId());
        loanResponseDTO.setCheckoutDate(loan.getCheckoutDate());
        loanResponseDTO.setDueDate(loan.getDueDate());
        return loanResponseDTO;
    }

}
