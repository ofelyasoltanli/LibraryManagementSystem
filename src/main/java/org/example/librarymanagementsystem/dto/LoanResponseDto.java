package org.example.librarymanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanResponseDto {
    private Long loanId;
    private String username;
    private String bookTitle;
    private String loanDate;
}
