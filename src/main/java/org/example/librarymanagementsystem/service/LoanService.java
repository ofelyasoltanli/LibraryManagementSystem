package org.example.librarymanagementsystem.service;
import org.example.librarymanagementsystem.dto.LoanRequestDto;
import org.example.librarymanagementsystem.dto.LoanResponseDto;
import org.springframework.transaction.annotation.Transactional;


public interface LoanService {


    LoanResponseDto createLoan(LoanRequestDto requestDto);

    @Transactional
    LoanResponseDto returnBook(Long loanId);
}
