package org.example.librarymanagementsystem.service.impl;

import jakarta.transaction.Transactional;
import org.example.librarymanagementsystem.dto.BookResponseDto;
import org.example.librarymanagementsystem.dto.CreateBookDto;
import org.example.librarymanagementsystem.entity.Book;
import org.example.librarymanagementsystem.exception.BookNotFoundException;
import org.example.librarymanagementsystem.repository.BookRepository;
import org.example.librarymanagementsystem.service.BookService;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    public BookServiceImpl(BookRepository bookRepository, ModelMapper modelMapper) {
        this.bookRepository = bookRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public BookResponseDto addBook(CreateBookDto createBookDto) {
        Optional<Book> existingBookOptional = bookRepository.findByTitleIgnoreCase(createBookDto.getTitle());
        if (existingBookOptional.isPresent()) {
            Book existingBook = existingBookOptional.get();
            if (existingBook.getAuthor().equalsIgnoreCase(createBookDto.getAuthor())
                    && existingBook.getIsbn().equals(createBookDto.getIsbn()) &&
                    existingBook.getPublisher().equalsIgnoreCase(createBookDto.getPublisher()) &&
                    existingBook.getPages() == createBookDto.getPages() &&
                    existingBook.getGenre().equalsIgnoreCase(createBookDto.getGenre())) {

                existingBook.setQuantity(existingBook.getQuantity() + createBookDto.getQuantity());
                bookRepository.save(existingBook);
                return modelMapper.map(existingBook, BookResponseDto.class);
            } else {
                throw new IllegalArgumentException("Invalid book title");
            }

        }

        Book newBook = modelMapper.map(createBookDto, Book.class);
        newBook.setDeleted(false);
        bookRepository.save(newBook);
        return modelMapper.map(newBook, BookResponseDto.class);
    }

    @Override
    public BookResponseDto getBookById(long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
        BookResponseDto bookResponseDto = modelMapper.map(book, BookResponseDto.class);
        return bookResponseDto;
    }

    @Override
    //burada pagable istifade olunub
    //hem de deleted statusu 0 olan yeni silinmeyen kitablar gosterilir
    public Page<BookResponseDto> getAllBooks(Pageable pageable) {
        Page<Book> booksPage = bookRepository.findAllByDeletedFalse(pageable); // Yalnız deleted = false olanlar
        List<BookResponseDto> bookDtos = modelMapper.map(booksPage.getContent(),
                new TypeToken<List<BookResponseDto>>() {
        }.getType());
        return new PageImpl<>(bookDtos, (org.springframework.data.domain.Pageable) pageable, booksPage.getTotalElements());
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
        book.setDeleted(true);
        bookRepository.save(book);

    }

    @Override
    public BookResponseDto updateBook(Long id, CreateBookDto createBookDto) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id : " + id));
        modelMapper.map(createBookDto, existingBook);
        Book updatedBook = bookRepository.save(existingBook);
        return modelMapper.map(updatedBook, BookResponseDto.class);
    }
}
