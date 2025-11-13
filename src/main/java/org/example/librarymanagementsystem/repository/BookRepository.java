package org.example.librarymanagementsystem.repository;

import org.example.librarymanagementsystem.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {


    Optional<Object> findByTitle(String bookTitle);

    Optional<Book> findByTitleIgnoreCase(String title);

    Page<Book> findAllByDeletedFalse(Pageable pageable);
}