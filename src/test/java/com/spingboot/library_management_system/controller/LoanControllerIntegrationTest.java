package com.spingboot.library_management_system.controller;


import com.spingboot.library_management_system.entity.Book;
import com.spingboot.library_management_system.entity.BookInventory;
import com.spingboot.library_management_system.entity.Member;
import com.spingboot.library_management_system.repository.BookInventoryRepository;
import com.spingboot.library_management_system.repository.BookRepository;
import com.spingboot.library_management_system.repository.LoanRepository;
import com.spingboot.library_management_system.repository.MemberRepository;
import com.spingboot.library_management_system.service.LoanService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class LoanControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private BookInventoryRepository bookInventoryRepository;
    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private LoanService loanService;


    @BeforeEach
    void cleanupDatabase(){
        loanRepository.deleteAll();
        bookInventoryRepository.deleteAll();
        memberRepository.deleteAll();
        bookRepository.deleteAll();
    }

    @Test
    void testCheckoutBook_WhenStockIsAvailable_ShouldSucceed() throws Exception {

        // setup data

        Member member = createAndSaveMember("John","john@test1");

        Book book = createAndSaveBook("Book 1");

        BookInventory bookInventory = createAndSaveBookInventory(book,1L,1L);


        mockMvc.perform(post("/api/loans/checkout").param("bookId",book.getId().toString()).param("memberId",member.getId().toString())).andExpect(status().isOk());

        System.out.println("Loan repository count "+loanRepository.count());
        assertThat(loanRepository.count()).isEqualTo(1);

        BookInventory updatedInventory = bookInventoryRepository.findByBookId(book.getId()).get();
        assertThat(updatedInventory.getAvailableStock()).isEqualTo(0);
    }

    @Test
    void testCheckoutBook_WhenStockIsNotAvailable_ShouldFail() throws Exception {

        Member member = createAndSaveMember("John","john@test1");

        Book book = createAndSaveBook("Book 1");

        BookInventory bookInventory = createAndSaveBookInventory(book,1L,0L);


        mockMvc.perform(post("/api/loans/checkout").param("bookId",book.getId().toString()).param("memberId",member.getId().toString())).andExpect(status().isBadRequest());

        assertThat(loanRepository.count()).isEqualTo(0);

        BookInventory updatedInventory = bookInventoryRepository.findByBookId(book.getId()).get();
        assertThat(updatedInventory.getAvailableStock()).isEqualTo(0);
    }

    @Test
    void testCheckoutBook_WhenConcurrentRequest_ShouldFailOne() throws Exception {
        // setup data

        Member member = createAndSaveMember("John","john@test1");

        Book book = createAndSaveBook("Book 1");

        BookInventory bookInventory = createAndSaveBookInventory(book,1L,1L);


        final Long bookId = book.getId();
        final Long memberId = member.getId();

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        CountDownLatch countDownLatch = new CountDownLatch(2);

        AtomicInteger failureCount = new AtomicInteger(0);

        executorService.submit(()->{
            try{
                loanService.checkoutBook(bookId, memberId);
            }
            catch (Exception e){
                failureCount.incrementAndGet();
            }
            finally{
                countDownLatch.countDown();
            }
        });

        executorService.submit(()->{
            try{
                loanService.checkoutBook(bookId, memberId);
            }
            catch (Exception e){
                failureCount.incrementAndGet();
            }
            finally{
                countDownLatch.countDown();
            }
        });

        countDownLatch.await(5, TimeUnit.SECONDS);
        executorService.shutdown();

        System.out.println("failure count assertion");
        assertThat(failureCount.get()).isEqualTo(1);

        System.out.println("loan repository count");
        assertThat(loanRepository.count()).isEqualTo(1);

        System.out.println("book inventory stock count");
        BookInventory updatedInventory = bookInventoryRepository.findByBookId(book.getId()).get();
        assertThat(updatedInventory.getAvailableStock()).isEqualTo(0);

    }

    private Member createAndSaveMember(String name, String email) {
        Member member = new Member();
        member.setName(name);
        member.setEmail(email);
        return memberRepository.save(member);
    }

    private Book createAndSaveBook(String name) {
        Book book = new Book();
        book.setBookName(name);
        return bookRepository.save(book);
    }

    private BookInventory createAndSaveBookInventory(Book book, Long totalStock, long availableStock) {
        BookInventory bookInventory = new BookInventory();
        bookInventory.setBook(book);
        bookInventory.setTotalStock(totalStock);
        bookInventory.setAvailableStock(availableStock);
        return bookInventoryRepository.save(bookInventory);
    }
}
