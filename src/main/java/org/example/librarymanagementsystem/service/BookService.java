package org.example.librarymanagementsystem.service;

import org.example.librarymanagementsystem.dto.BookResponseDto;
import org.example.librarymanagementsystem.dto.CreateBookDto;
import org.springframework.data.domain.Page;

import java.awt.print.Pageable;

public interface BookService {
    BookResponseDto addBook(CreateBookDto createBookDto);

    BookResponseDto getBookById(long id);

    Page<BookResponseDto> getAllBooks(Pageable pageable);

    BookResponseDto updateBook(Long id, CreateBookDto bookRequestDto);


    void deleteBook(Long id);
}
