package org.example.librarymanagementsystem.controller;

import org.apache.coyote.Response;
import org.example.librarymanagementsystem.dto.LoanRequestDto;
import org.example.librarymanagementsystem.dto.LoanResponseDto;
import org.example.librarymanagementsystem.service.LoanService;
import org.example.librarymanagementsystem.service.impl.LoanServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/loans")
public class LoanController {

    @Autowired
    LoanService loanService;
    @Autowired
    private LoanServiceImpl loanServiceImpl;

    @PostMapping
    public ResponseEntity<LoanResponseDto> creatLoan(@RequestBody LoanRequestDto loanRequestDto) {
        LoanResponseDto loanResponseDto=loanService.createLoan(loanRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(loanResponseDto);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<String> returnLoan(@PathVariable Long id) {
        loanServiceImpl.returnBook(id);
        return ResponseEntity.ok("Book successfully returned");
    }
}
