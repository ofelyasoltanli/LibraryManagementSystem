package org.example.librarymanagementsystem.service.impl;

import org.example.librarymanagementsystem.dto.LoanRequestDto;
import org.example.librarymanagementsystem.dto.LoanResponseDto;
import org.example.librarymanagementsystem.entity.Book;
import org.example.librarymanagementsystem.entity.Loan;
import org.example.librarymanagementsystem.entity.User;
import org.example.librarymanagementsystem.exception.BookNotFoundException;
import org.example.librarymanagementsystem.exception.LoanNotFoundException;
import org.example.librarymanagementsystem.exception.UserNotFoundException;
import org.example.librarymanagementsystem.repository.BookRepository;
import org.example.librarymanagementsystem.repository.LoanRepository;
import org.example.librarymanagementsystem.repository.UserRepository;
import org.example.librarymanagementsystem.service.LoanService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;

@Service
public class LoanServiceImpl implements LoanService {
    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    ModelMapper modelMapper;

    @Transactional
    @Override
    public LoanResponseDto returnBook(Long loanId) {

        Loan loan = (Loan) loanRepository.findById(loanId)
                .orElseThrow(() -> new LoanNotFoundException("Loan not found"));

        Book book=loan.getBooks().get(0);
        loan.setReturnDate(LocalDate.now());
        loanRepository.save(loan);

        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);

        LoanResponseDto loanResponseDto = new LoanResponseDto();
        loanResponseDto.setLoanId(loan.getId());
        loanResponseDto.setUsername(loan.getUser().getUsername());
        loanResponseDto.setBookTitle(book.getTitle());
        loanResponseDto.setLoanDate(loan.getReturnDate().toString());
        loanResponseDto.setLoanDate(loan.getLoanDate().toString());
        return loanResponseDto;

    }

    @Transactional
    @Override
    public LoanResponseDto createLoan(LoanRequestDto requestDto) {

        User user=userRepository.findByUsername(requestDto.getUsername())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Book book=(Book) bookRepository.findByTitle(requestDto.getBookTitle())
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        if(loanRepository.existsByUserAndBooksContains(user,book)){
            throw new RuntimeException("User has already borrowed this book");
        }

        long loanedBookCount = loanRepository.countByBooksContains(book);
        if (loanedBookCount > book.getQuantity()) {
            throw new RuntimeException("No more copies available for loan");
        }

        Loan loan = new Loan();
        loan.setLoanDate(LocalDate.now());
        loan.setReturnDate(LocalDate.now().plusDays(14));
        loan.setUser(user);
        loan.setBooks(Collections.singletonList(book));

        Loan savedLoan = loanRepository.save(loan);

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        LoanResponseDto responseDto = new LoanResponseDto();
        responseDto.setLoanId(savedLoan.getId());
        responseDto.setUsername(user.getUsername());
        responseDto.setBookTitle(book.getTitle());
        responseDto.setLoanDate(savedLoan.getLoanDate().toString());

        return responseDto;

    }
}
